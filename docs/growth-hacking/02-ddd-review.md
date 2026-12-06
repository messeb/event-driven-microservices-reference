# 02 — Domain-driven design review

Reviews the bounded contexts, aggregates, language and context relationships in the repository, against
the DDD Crew context-mapping patterns (S20) and Event Storming practice (S21). Code references are to the
files as they are on the branch.

Part of the [growth plan](README.md). Related: [01](01-standards-and-architecture-review.md) (standards),
[03](03-demo-improvement-backlog.md) (code findings).

---

## 1. Summary

The repo already models the four services as separate contexts with clear ownership of their events.
The biggest DDD gaps are naming drift, primitive types standing in for value objects, and the ordering
dependency between two contexts, which is hidden inside the contract rather than stated in it.

| ID | Severity | Topic | Finding | Evidence |
|---|---|---|---|---|
| D1 | Medium | Context relationships | The payment context depends on the **order** of events from two different topics, which the contract does not state. | `PaymentSagaListener` consumes `RideRequested` (for `registerPendingPayment`) and `DriverAssigned` (for `chargeForRide`); `chargeForRide` throws if the first has not been processed (F4 in [03](03-demo-improvement-backlog.md)). |
| D2 | Medium | Language | One concept has several names: `fareAmount` in `RideRequested`, `amount` in `PaymentCompleted` and in `Payment`. | `contracts/.../RideRequested.avsc`, `PaymentCompleted.avsc`; `Payment.kt`. |
| D3 | Medium | Value objects | Money is two loose fields (`amount` and `currency`) in four places. Location is a `String`. Nothing enforces that a currency belongs to an amount. | `Ride.kt` (`fareAmount`, `currency`), `Payment.kt`, `RideRequested.avsc` (`pickupLocation`, `dropoffLocation` are strings). |
| D4 | Low | Language | The driver context has three names: service `driver-matching-service`, package `dispatch`, topic prefix `dispatch.*`, pool `DriverPool`. | Paths under `services/driver-matching-service`; `Topics.kt`. |
| D5 | Low | Domain model | `Ride` stores the cancellation reason as a free string built as `"$reason: $detail"`, although the event carries an enum. | `Ride.cancel(reason: String)`, `RideService.cancelRide`. |
| D6 | Low | Layering | Persistence annotations live in the domain model (`jakarta.persistence` in `Ride.kt`), and `DriverPool` (in-process state plus a Micrometer gauge) sits in the `domain` package. | `Ride.kt` imports; `DriverPool.kt`. This is a pragmatic choice, but it is not recorded as one. |
| D7 | Low | Domain events | Aggregates do not raise domain events. The application service builds the Avro events after the state change. | `RideService.confirmIfComplete` and `cancelRide` build events from aggregate state. |
| D8 | Info | Strength | The state machine is an explicit, tested invariant: transitions are conditional, duplicates are no-ops, and `confirm()` requires both facts. | `Ride.kt`, `RideTest.kt`. |
| D9 | Info | Strength | Idempotency is a named domain concept in payment (`ProcessedEvent` ledger), not an accident of the framework. | `PaymentService.chargeForRide`, `ProcessedEvent.kt`. |

---

## 2. Bounded contexts

| Context | Service | Owns (aggregate or core concept) | Publishes | Consumes | Core invariant |
|---|---|---|---|---|---|
| **Booking** | `booking-service` | `Ride` (state machine, payment fact, driver id) | `RideRequested`, `RideConfirmed`, `RideCancelled` | `DriverAssigned`, `DriverAssignmentFailed`, `PaymentCompleted`, `PaymentFailed` | A ride is confirmed only with a driver **and** a payment fact, in either order. |
| **Dispatch** | `driver-matching-service` | `DriverPool` (available drivers, assignments by ride) | `DriverAssigned`, `DriverAssignmentFailed` | `RideRequested`, `RideCancelled` | A driver is assigned to at most one ride at a time (true within one process only; see F8). |
| **Payment** | `payment-service` | `Payment` (fare, status), `ProcessedEvent` (idempotency ledger) | `PaymentCompleted`, `PaymentFailed` | `RideRequested`, `DriverAssigned` | A ride is charged at most once for a given triggering event. |
| **Notification** | `notification-service` | none (reacts only) | none | `RideConfirmed`, `RideCancelled` | None. Terminal fan-out. |

The contexts are cleanly separated. Each one owns its own database (Postgres for booking and payment;
dispatch is in memory; notification has none), and no context reads another's tables. That is the
strongest DDD property in the repo.

---

## 3. Context map

The relationships below are my interpretation, using the DDD Crew patterns (S20). The map is not in the
repo; a proposed version is in §6.

```mermaid
flowchart LR
    subgraph contracts["contracts: published language (Avro, BACKWARD)"]
        ev[(RideRequested · DriverAssigned · PaymentCompleted · ...)]
    end
    booking[Booking<br/><i>Ride aggregate</i>]
    dispatch[Dispatch<br/><i>DriverPool</i>]
    payment[Payment<br/><i>Payment + ledger</i>]
    notification[Notification<br/><i>fan-out</i>]

    booking -- "publishes RideRequested" --> ev
    ev -- "conformist" --> dispatch
    ev -- "conformist, orders by two topics" --> payment
    ev -- "conformist" --> booking
    dispatch -- "publishes DriverAssigned" --> ev
    payment -- "publishes PaymentCompleted" --> ev
    ev -- "conformist" --> notification
```

| Relationship | Pattern (interpretation) | Comment |
|---|---|---|
| Contracts module ↔ all services | **Published Language** (Avro schemas, namespace `com.messeb.ridesaga.events`) | Strong and well governed by the compatibility gate. |
| Booking → Dispatch, Payment | Booking is upstream and does not know its consumers (ADR-001) | Good. |
| Dispatch → Booking, Payment | Dispatch publishes facts; its consumers conform to the schema | Good. |
| Payment ← (RideRequested, DriverAssigned) | Payment conforms to **two** upstream topics and depends on their relative order (D1) | The weakest link. The contract does not state the dependency. |
| Notification ← (RideConfirmed, RideCancelled) | Conformist, terminal | Good. |
| `common` module | Shared kernel of **infrastructure** only (publisher, topics, correlation) | Acceptable. Should never gain domain types. |

The payment relationship is the one that matters for the demo. ADR-001 says "nobody commands anyone", and
that is true, but payment's charge depends on booking's ride being known to dispatch and payment. The
dependency is real and it is not written down.

---

## 4. Aggregates and invariants

- **`Ride` (booking).** Good aggregate design: one root, explicit state transitions, conditional
  transitions that return `Boolean`, and invariants enforced inside the aggregate (`confirm()` requires
  `paymentReceived`). The `recordPayment()` method ignores payment for terminal rides and logs it.
  Gap: the aggregate does not stop an invalid combination at the event boundary, because the publishing
  happens in the application service (F1, F3 in [03](03-demo-improvement-backlog.md)).
- **`DriverPool` (dispatch).** Not an aggregate in the classic sense. It is a process-wide resource manager.
  Its invariant (one driver, one ride) holds only inside one process (F8). For DDD purposes this is a
  **singleton with state**; the repo should say so.
- **`Payment` (payment).** Small and clear: `complete()` and `fail()` change state. The idempotency ledger
  (`ProcessedEvent`) is the right idea, but it is written in the same transaction as the state change while
  the outgoing event is sent inside that transaction too (F1). The ledger is correct; the event is not.
- **Notification.** No aggregate. Correct for a fan-out context.

---

## 5. Language (ubiquitous language)

The repo does not have a glossary. The terms below are the ones the code uses. The table shows where they
drift.

| Concept | Booking | Dispatch | Payment | Contracts | Drift |
|---|---|---|---|---|---|
| Money for a ride | `fareAmount` | — | `amount` | `fareAmount` (RideRequested), `amount` (PaymentCompleted) | Same concept, two names (D2) |
| Driver for a ride | `driverId` | `DriverPool` assignment | — | `driverId` | Consistent |
| Driver matching | — | service `driver-matching-service`, package `dispatch` | — | topics `dispatch.*` | Three names for one context (D4) |
| Cancellation | `cancel`, `CANCELLED`, free-text reason | `release` | — | `RideCancelled`, enum `CancellationReason` | Two representations of the reason (D5) |
| Confirmed | `CONFIRMED` | — | — | `RideConfirmed` | Consistent |

**Recommendation.** Write a one-page glossary in `docs/glossary.md` with one term per concept, and state
the context in which each term is used. Then rename the two drift points that are cheap to change before
they spread: `fareAmount` and `amount` (a new `v2` schema, or a documented alias in the Avro `doc`), and
the `dispatch` package. Renaming the Avro field is a breaking change; the repo's own rules say it needs a new
topic version. That cost is the reason to decide before the first external consumer exists.

---

## 6. Proposals

Each proposal states its cost and what it would change for a reader.

| ID | Proposal | Why | Cost | Trade-off |
|---|---|---|---|---|
| DD1 | **Context map in `docs/context-map.md`** with the diagram above, plus the contract ownership table | Makes D1 visible; the payment dependency becomes a documented decision | Half a day | None; a document |
| DD2 | **Event Storming workshop, recorded** (Big Picture then Process Level for the booking flow); the output becomes `docs/event-storming.md` and the glossary | Standard practice (S21) and a strong teaching asset: viewers see the storm, then the code | 90 to 120 minutes with two to three people; editing time | Requires people; can be done by the maintainer alone with a sticky-note board, but then it is less convincing |
| DD3 | **Make the ordering dependency explicit in the contract docs** and add a test that delays `RideRequested` processing (P5 `demo-race`) | Turns D1 into a demonstrated failure mode | Two days | None |
| DD4 | **Money and Location value objects** (`Money(amount, currency)`, `Location(text)`) in each context, mapped to the Avro fields | Removes primitive obsession (D3); enforces the currency invariant | One to two days | More mapping code in each service; a learner has to read two extra classes |
| DD5 | **Domain events raised by aggregates** (`Ride.confirm()` returns the fact; the application service only publishes it) | The aggregate owns its facts (D7); the service stops building Avro records inline | Two days, plus tests | More indirection; the repo's simplicity argument weakens. Keep it only if the aggregate stays small |
| DD6 | **Keep persistence annotations in the domain, and say so** in an ADR (D6) | The pragmatic choice is defensible at this size; the ADR makes it a decision rather than an oversight | Two hours | A purist reader will still object; the ADR is the answer |
| DD7 | **Typed cancellation reason on the aggregate** (D5) | Removes stringly typed state | Two hours | None |
| DD8 | **Rename driver-matching terms** (D4) before external consumers exist | Cheapest moment to fix naming | One day if done now; breaking later | Naming churn in a repo that may already be cited; decide in the glossary first |

**Recommended order.** DD1 and DD3 first (they cost little and make the existing design legible). DD2 is
the content asset (see [07](07-content-and-seo.md)). DD4 to DD8 are optional and should be taken only
when they make a learner's reading easier, not to score points on DDD purity.

---

## 7. What DDD says the repo should not do

- **Do not split every service into hexagonal layers** to look like textbook DDD. The services are small,
  and the layers would double the file count without changing what a reader learns about the saga.
- **Do not add a shared domain model to `contracts`.** The contracts are a published language; a shared
  domain model would couple the contexts again.
- **Do not add an orchestrator to make the context map simpler.** That changes ADR-001; the map is
  documentation, not a reason to change the style.
- **Do not present the context map as a verified design artefact.** It is my interpretation of the code,
  and the maintainer should review each relationship label.

---

## 8. Claims and limits

- The relationship labels in §3 are interpretations, using the DDD Crew patterns (S20). They are not in the repo.
- I did not run the services; invariants are read from the code and from `RideTest.kt`.
- The "conformist" label for consumers is a modelling choice; another reader could call the contracts a
  customer-supplier arrangement. The point is that the dependency is stated, not which label is used.
