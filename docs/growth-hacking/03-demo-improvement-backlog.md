# 03 — Demo and code improvement backlog

Grounded in the code as it is on branch `docs/growth-hacking-plan`. Every finding names the file and
function it comes from. Items marked **Proposal** are not in the code and are suggestions only.

Part of the [growth plan](README.md). Feeds [09 — experiments backlog](09-experiments-backlog.md) and
[12 — 90-day roadmap](12-roadmap-90-days.md).

---

## 1. What already works (keep it)

| Strength | Evidence in the repo |
|---|---|
| Event catalogue matches the code | I cross-checked every topic and consumer in [`docs/events.md`](../events.md) against all `@KafkaListener` declarations. All seven topics and their consumers match. Few reference repos can claim this. |
| Explicit ride state machine with idempotent transitions | `Ride.kt`: transitions return `Boolean`, invalid source states log and no-op; `confirm()` only succeeds once both driver and payment facts exist. |
| Ordering across topics is named and handled | `Ride.kt` KDoc and `docs/events.md` ("Ordering across topics is NOT guaranteed"). |
| Idempotent consumer with a visible counter | `PaymentService.chargeForRide` checks `processed_events` and increments `events.duplicate`. |
| Retry topics plus DLT with a DLT handler | `RideRequestedListener` (`@RetryableTopic`, `@DltHandler`, `dlq.messages`). |
| Schema gate in CI | `contracts/src/test/.../SchemaCompatibilityTest.kt` and `previous-schemas/`. |
| Testcontainers in four services | `build.gradle.kts` of all four services reference testcontainers. |
| Runnable demos with a single command each | `Makefile` targets `demo`, `demo-payment-failure`, `demo-poison`, `demo-duplicate`, `e2e`; scripts in `scripts/`. |
| Decision records with trade-offs and consequences | `docs/adr/001`–`006`, each with "Consequences". |
| Correlation and tracing | `EventPublisher` sets `x-correlation-id` and `x-causation-id`; Micrometer Tracing (ADR-006). |
| Pinned images; multi-arch release pipeline (as the README describes it) | `docker-compose.yml` pins image versions. The README describes the release pipeline (`amd64` and `arm64` images); `release.yml` itself was not read in this review. |

---

## 2. Findings from the code

Severity uses the plan's scale (Critical / High / Medium / Low). "Not reproduced" means I read the code
path but did not run it.

| ID | Severity | Area | Finding | Evidence | Fix |
|---|---|---|---|---|---|
| F1 | High | Correctness and docs | **The code publishes before the database commit, which contradicts ADR-005.** ADR-005 says "state is committed first, then the event is published". In the code, `events.publish(...)` runs inside `@Transactional` methods, so the Kafka send starts before Spring commits. | `RideService.requestRide`, `RideService.confirmIfComplete`, `RideService.cancelRide`; `PaymentService.chargeForRide`. No `TransactionSynchronization` or `@TransactionalEventListener` is used. | Move publication to after commit (`@TransactionalEventListener(phase = AFTER_COMMIT)` or `TransactionSynchronization.afterCommit`). This does **not** create an outbox and keeps ADR-005's choice; the ADR text must also be corrected. See P1. |
| F2 | High | Correctness | **Send results are discarded.** `EventPublisher.publish` returns a `CompletableFuture`, and no caller reads it, waits on it, or logs its failure. A failed send is silent. | `common/.../EventPublisher.kt`; no `.get()`, `join()` or `whenComplete` in any service `main` source (grep verified). | Await or attach a callback; log and count failures (`events.publish.failed`); fail the HTTP request or the listener when the send fails and let the framework retry. |
| F3 | High | Correctness | **Silent drops when the ride row is missing.** `driverAssigned`, `paymentCompleted` and `paymentFailed` do `findById(...) ?: return` with no log. A message for a ride that is not yet visible is discarded. Combined with F1 (the event can leave before the row commits), this is a plausible way for a ride to stay `REQUESTED` forever. | `RideService.kt` (`driverAssigned`, `paymentCompleted`, `cancelRide`). | Log at WARN with the ride id; throw so the listener retries; test the case explicitly. Status: **not reproduced**. |
| F4 | High | Correctness and failure mode | **A charge trigger can be dropped by a cross-service race.** `PaymentService.chargeForRide` throws when `RideRequested` has not yet been processed by payment's own consumer (a different consumer group). Non-driver listeners use spring-kafka's default error handler, which has no DLT and retries a small fixed number of times before skipping the record. Under load the charge can be skipped, and the ride then stays in `DRIVER_ASSIGNED`. | `PaymentService.chargeForRide` ("retriggering redelivery"); `PaymentSagaListener` (no error handler); ADR-004 Consequences ("other listeners rely on the default in-memory error handler"). ⚠️ Confirm the default retry count for the spring-kafka version in use. Status: **not reproduced**. | Reproduce with a Testcontainers test that delays payment's `RideRequested` consumer (see P5). Then add a retry with backoff plus a DLT for `PaymentSagaListener`, or make the charge wait-and-retry explicitly. |
| F5 | Medium | Operations | **Stuck rides have no detection and no re-drive.** No `@Scheduled` job or timeout exists in any service. ADR-005 says a stuck ride "can be re-driven manually", but no tooling exists, and `docs/events.md` lists re-drive as future work. | Grep for `@Scheduled` and `timeout` in `services/` and `common/`: only one test-side match. | Add a `rides.stuck` gauge by status and age (P7) and a documented manual re-drive procedure. |
| F6 | Medium | API hygiene | **The ride request is not validated.** `CreateRideRequest` has no constraints and `RideController.requestRide` has no `@Valid`. A blank `riderId`, a zero or negative `fareAmount`, or a currency longer than three characters is accepted and fails later, or not at all. | `RideController.kt`; grep for `@Valid`, `@NotBlank`, `@Positive` and `require(` in booking `main` returned nothing. | Add Jakarta Validation annotations and a test for each rule, returning `400` with problem details. |
| F7 | Medium | API design | **No idempotency key on `POST /api/rides`.** A client that retries after a timeout creates a second ride and a second saga. | `RideController.requestRide`; no idempotency handling anywhere (grep verified). | Accept an `Idempotency-Key` header, store it with the ride, and return the existing ride on replay. This is a teaching point about the same problem ADR-003 solves for consumers. |
| F8 | Medium | Scaling assumption | **Driver pool state is in-process.** `DriverPool` holds an in-memory deque and map. Running two driver-matching replicas gives two independent pools, so the same driver can be assigned twice. The repo does not state that the service must run as one instance. | `DriverPool.kt` (`available`, `assignments`); `docker-compose.yml` runs one replica. | Document the single-instance assumption in an ADR. Proposal: move the pool to Postgres with a conditional update, or to a Kafka-compacted state topic. |
| F9 | Medium | Failure modes | **Only one listener has a DLT.** `RideRequestedListener` has `@DltHandler`. No other consumer has a dead-letter path, so their poison messages are skipped after the default retries. | `@DltHandler` appears once (grep). ADR-004 acknowledges this. | Standardise the error handler in `common` (a shared `DefaultErrorHandler` with a DLT recoverer) and add a test per listener. |
| F10 | Medium | Honesty of the demo | **The "push notification" is a log line.** `RideOutcomeListener` logs `📱 push notification → rider`. The README diagram and saga diagram show a push notification, with no note that it is simulated. Payment is also simulated: "card declined" is a threshold rule. | `RideOutcomeListener.kt`; `PaymentService.kt` (`DECLINE_THRESHOLD`); README sequence diagram. | Label both as simulated in the README and in the demo output. Honest labelling costs nothing and avoids a credibility hit when someone reads the code. |
| F11 | Medium | Claim calibration | **"Production-grade" appears in the README while ADR-005 warns against copying the design.** | README first paragraph; ADR-005 Consequences. | Replace with a precise claim, for example "reference implementation with documented production gaps", and link a "known gaps" list (P3). |
| F12 | Low | Domain language | **Naming drifts across the same concept.** The service is `driver-matching-service`, the package is `dispatch`, the topics are `dispatch.*`, and the pool is `DriverPool`. | Paths in `services/driver-matching-service`; `Topics.kt`. | Pick one term for the context and rename, or record the choice in the context map (see [02](02-ddd-review.md)). |
| F13 | Low | Domain modelling | **Cancellation reason is stringly typed in the aggregate.** `Ride.cancel(reason: String)` stores `"PAYMENT_FAILED: card declined ..."`, while the event uses the `CancellationReason` enum. | `Ride.kt` (`cancellationReason`); `RideService.cancelRide` builds `"$reason: $detail"`. | Store the enum and a separate detail field. |
| F14 | Low | Tests | **Tests are not all at the same level.** There are 33 `@Test` functions across `services`, `common` and `contracts`. The unit tests for the state machine are good; a test for the publish-after-commit ordering (F1) and for the silent drop (F3) does not exist. | `grep -c @Test` across modules. | Add the failure-mode tests in P2 before changing the publishing code, so the fix is provably correct. |
| F15 | Low | CI | **The compose end-to-end test runs only on `main`.** Pull requests get unit, integration and Dockerfile checks, but no full saga run. | `.github/workflows/ci.yml` (`e2e` job has `if: github.ref == 'refs/heads/main'`). | Run the saga smoke test on pull requests as well, or on a nightly schedule. This matters more once outside contributors open pull requests. |

---

## 3. Proposals (not in the code)

Each proposal names the question it answers, the cost, and how the answer shows up in the metrics.

| ID | Proposal | Question it answers | Cost (estimate) | Growth effect |
|---|---|---|---|---|
| P1 | Publish after commit (fixes F1) and await sends (fixes F2), keeping "no outbox" as the documented choice and correcting ADR-005 | "Does the reference say what the code does?" | 1 to 2 days, including tests | Credibility; the post-mortem-style story "we found our own dual-write bug" is a strong, honest article |
| P2 | Publish-after-commit test harness: a Testcontainers test that kills the process between commit and send, and one that fails the commit after send | "Is the ordering provably right?" | 1 day | Teaching asset: the test is the demo |
| P3 | A `KNOWN-GAPS.md` (or a section in the README) listing F4, F5, F7, F8, F9 with the ADR that accepts each one | "What should I not copy?" | 2 hours | Trust; reduces "this is not production ready" objections |
| P4 | An AsyncAPI 3 document for the seven events, generated or hand-written and checked in CI against the Avro schemas | "Can a tool or a reader consume the contract without Kafka?" | 2 to 3 days | Discovery through AsyncAPI tooling and search; the `docs/events.md` future-work item |
| P5 | Failure-mode demos as `make` targets: `demo-race` (delayed payment consumer, F4), `demo-lost-commit` (F1), `demo-stuck` (F5 with a timeout sweep) | "Can a learner see the failure, not just read about it?" | 3 to 5 days in total | Each demo is a content hook (see [07](07-content-and-seo.md)) |
| P6 | Lighter onboarding path: a devcontainer or Codespaces configuration, plus a `make demo-lite` that runs one service against Testcontainers without the observability stack | "How long before a newcomer sees CONFIRMED?" | 2 to 4 days; needs a maintainer decision on which stack is "the" demo | Activation (see [05](05-north-star-and-metrics.md)) |
| P7 | A `rides.stuck` gauge (status and age) on the existing Grafana dashboard, with a note in the README | "Would I notice a broken saga?" | Half a day | Makes F5 visible and gives a dashboard screenshot for content |
| P8 | Walkthrough scripts that print the correlation id and a Tempo search link at each saga step | "Can I follow one ride end to end in five minutes?" | 1 day | Improves the walkthrough series in [07](07-content-and-seo.md) |
| P9 | Architecture decision on single-instance driver matching (F8), either accepted with a note or changed | "Can the reference scale past one replica?" | 1 day for the ADR; more for a change | Credible answer for architects evaluating the repo |

---

## 4. Recommended order

1. **F1 and F2 first, with P2 tests written before the change.** They are the largest gap between the
   documentation and the behaviour, and the fix is small. Correct ADR-005 in the same pull request.
2. **P3 (known gaps) and F10 (label the simulations).** Cheap, and they reduce the risk of the repo being
   read as more than it is.
3. **F3 and F4 reproduction (P5 `demo-race`).** Reproduce before fixing. A reproduced race is the best
   teaching artefact the repo could have.
4. **P4 (AsyncAPI) and P6 (lighter path)**, which are the two largest contributors to discovery and
   activation. See [04](04-positioning-and-audiences.md) and [06](06-funnel-and-growth-loops.md).

Items F6 and F7 are API hygiene. They matter for learners who copy the code, so they go into the first
quarter, but they do not block the growth work.

---

## 5. What not to change

- **Keep choreography** (ADR-001). It is the repo's identity. Do not add an orchestrator to fix F4; fix the
  listener.
- **Keep Avro and the registry** (ADR-002). The compatibility gate is one of the strongest things in the
  repo.
- **Keep "no outbox" as a documented decision**, but state its failure window accurately. If the team
  later wants a second branch that shows an outbox (Debezium or a polling relay), that is a strong
  comparison asset, but it is a second project: decide with [13](13-risks-and-kill-criteria.md) in mind.
- **Keep the demo honest about being a demo.** Do not turn the simulated payment or notification into
  something that looks real.
