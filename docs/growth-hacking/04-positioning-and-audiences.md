# 04 — Positioning and audiences

The one-page strategy for the repository, the audiences it serves, and the claims it can and cannot make.
Written in the format of the growth-strategy skill, with the "not doing" list included.

Part of the [growth plan](README.md). Feeds [05](05-north-star-and-metrics.md),
[07](07-content-and-seo.md) and [08](08-community-and-channels.md).

---

## 1. The one-page strategy

```markdown
# Growth strategy — ride-saga, next 90 days

Where we play:  Kotlin and Spring Boot engineers, and architects and teachers who work with Kafka and
                event-driven systems. Not: teams looking for a production framework; not: Kafka beginners
                without JVM experience.

How we win:     The runnable reference that shows the failure modes of a choreographed saga, not only the
                happy path, and states its own gaps in writing.

Positioning:    For JVM engineers who have read about event-driven architecture and want to see it work,
                ride-saga is a runnable choreographed saga on Kafka with the retries, compensations and
                idempotency demonstrated, unlike tutorials that show the happy path only.

North star:     Independent saga runs that reach a terminal state (see 05). Provisional.
Constraint:     Discovery (acquisition), with activation (time to first CONFIRMED) unmeasured. See 06.

Bets (3 at most):
  1. Honest reference: fix the publish-ordering gap and say what the repo does not do. Metric: zero open
     "docs say X, code does Y" issues after the fix. Window: 8 weeks.
  2. Failure-mode content: one reproduced failure (a payment race) with a walkthrough. Metric: unique
     visitors and clone uniques in 14 days after publication. Window: 6 weeks.
  3. Shorter path to CONFIRMED: measured by volunteer runs, then a lighter option. Metric: median minutes
     to CONFIRMED in reported runs. Window: 4 weeks for the measurement.

Not doing:
  - No paid advertising. The repo has no budget and no conversion event to optimise.
  - No purchased or automated stars, forks, followers or engagement (GitHub policy, see 11).
  - No "production-grade" claim while the known gaps stand.
  - No orchestrator variant in the 90 days (structural bet, rejected for now, see 09).
  - No client-side analytics on any page we control (see 10 and 11).
  - No chasing every channel. Three probes, not nineteen.
```

---

## 2. Positioning

### 2.1 Positioning statement

> For **JVM engineers and architects** who have read about event-driven systems and want to see them run,
> **ride-saga** is a **runnable choreographed saga on Kafka** that demonstrates retries, compensation,
> idempotency and tracing, and states its own gaps. Unlike tutorials that show the happy path, it lets you
> make the failures happen.

The statement passes the five-second test only if the README's first screen says it. The current first
line says "production-grade reference implementation". That phrase conflicts with ADR-005 and with the
code (see [03](03-demo-improvement-backlog.md) F11), so the proposed first line is:

> A runnable reference for choreographed sagas on Apache Kafka: four Kotlin and Spring Boot services, one
> ride, the failures demonstrated, the trade-offs written down.

### 2.2 What the repo can claim (verified in the repo)

| Claim | Evidence | Confidence |
|---|---|---|
| Four services coordinate a ride through a choreographed saga | `services/*`, README sequence diagram, `ADR-001` | High |
| Each failure mode has a make target | `Makefile`: `demo-payment-failure`, `demo-poison`, `demo-duplicate`, `e2e` | High |
| Schemas are gated for backward compatibility in CI | `SchemaCompatibilityTest`, `previous-schemas/`, `ADR-002` | High |
| Event catalogue matches listeners | checked in [03](03-demo-improvement-backlog.md) §1 | High |
| Tracing across Kafka hops | ADR-006, Grafana dashboard in `docker/grafana` | High (not re-run in this review) |
| "One command to see it" | `make up` then `make demo`: **two** commands | High (wording matters) |

### 2.3 What the repo must not claim yet

| Claim to avoid | Why | Replace with |
|---|---|---|
| "Production-grade" | ADR-005 and F1–F9 say otherwise | "Runnable reference with documented production gaps" |
| "Exactly-once" or "no lost events" | Not the design (ADR-003); publish ordering open (F1, F2) | "At-least-once with idempotent consumers" |
| "Push notifications" as real | The notification is a log line (F10) | "A notification stub that logs the outcome" |
| "Payment" as real | Decline is a threshold rule | "A simulated payment with a decline rule" |
| "Best-known" | Not measurable from here | "Built to be the reference you can run and read" plus the external-reference metric in [05](05-north-star-and-metrics.md) |
| Any time-to-demo number | Not measured | Measure first (E04), then publish the median with n |

---

## 3. Audiences

Each audience has a job (what they are trying to get done), the pain that stops them, and the evidence
that would show the repo is right for them. Segment sizes are **not measured**; the repo has no data on who
arrives. The traffic data in [05](05-north-star-and-metrics.md) is the only evidence.

| ID | Audience | Job to be done | Pain today | What would make them choose it | Priority |
|---|---|---|---|---|---|
| A1 | **Developers learning EDA** (JVM, 2–5 years' experience) | "Understand what a saga does when something goes wrong" | Tutorials show the happy path; the failure handling is abstract | A failure they can reproduce in ten minutes | Primary |
| A2 | **Architects evaluating patterns** | "Judge the trade-offs: choreography vs orchestration, outbox vs dual write, schema governance" | Trade-offs are in talks and books, not in running code | ADRs with consequences; known gaps stated; the code matches the ADRs | Primary |
| A3 | **Teams adopting Kafka** in Spring or Kotlin shops | "Find a starting pattern we can copy, and know what not to copy" | Copying a demo copies its gaps | A "copy this, not that" list (the known-gaps page) | Secondary |
| A4 | **Educators and speakers** | "Show failure handling live, reliably, in fifteen minutes" | Demos break on stage; slides go stale | A demo that works on a clean machine; diagrams that can be reused with attribution | Secondary |
| A5 | **Contributors** who know Kafka | "Make one meaningful change to a real event system" | No good starting issues; unclear rules for schema changes | Scoped issues; the CONTRIBUTING schema rules | Tertiary, but the most valuable per person |

**Not for:** teams that need a production framework or a managed service; people who want a Kafka tutorial
without JVM code (the repo is Kotlin); and anyone who expects a real payment provider.

### 3.1 Customer research plan (from the customer-research skill)

The skill asks for 8 to 12 conversations per segment, past behaviour rather than predictions, and no pitching.
Plan for A1 and A2 only (the primary segments), 8 conversations each, over four weeks:

- **Recruit** from people who asked Kafka or saga questions in public (community question threads, with
  permission to contact) and from the maintainer's own network. No purchased lists. No cold outreach beyond
  a single, honest message that says it is research, not a sales call.
- **Ask about the last time** they had to make a saga or a retry work: what they tried, what broke, where
  they looked. Do not ask "would you use this".
- **Switching timeline** for recent adopters: what triggered the search, what they compared (the alternative
  they named, including "nothing" and "a blog post"), what almost stopped them.
- **Output:** a verbatim list of phrases used to describe the problem. Those phrases become headings in
  [07](07-content-and-seo.md).

Hypotheses to test with these interviews (not yet validated):

| Hypothesis | Would be disproved by |
|---|---|
| A1 learners judge a saga tutorial by whether it shows a failure | Most interviewees say failure handling is "covered enough" by reading |
| A2 architects want the trade-offs in running code, not in prose | Architects in the sample ask only for diagrams |
| The reason learners stop is the setup time, not the content | Setup is not mentioned as a blocker by most interviewees |

---

## 4. Competitive and alternative landscape

I did not survey competing sample repositories or vendor demos in this review, so I have no evidence on
their features, popularity or licences. The interview plan in §3.1 is where that evidence should come from.
The alternatives the audience is likely to compare against, all **assumptions**, are:

| Alternative (assumption) | What it does well (assumption) | Where ride-saga differs (to verify) |
|---|---|---|
| Vendor quick-start demos | Fast to run; polished | Shows the failure modes; open Apache-2.0 code |
| Framework sample projects for event-driven frameworks | Shows one framework's API | Framework-neutral Kafka and Spring; an explicit failure catalogue |
| Articles and talks on sagas | Conceptual clarity | Runnable and reproducible |
| "Build it yourself" | Tailored to the team | Shortens the first working saga |

A competitive scan (method from the growth-strategy skill: public sources only, no scraping, no
misrepresentation) is a task for the [12](12-roadmap-90-days.md) plan, week 2.

---

## 5. Differentiation, stated plainly

The defensible differences are the ones a reader can check in ten minutes, not claims about popularity:

1. **Failure modes you can trigger** (`demo-poison`, `demo-duplicate`, `demo-payment-failure`, and the planned
   `demo-race` in P5).
2. **Decisions with their consequences written down** (six ADRs with a "Consequences" section each).
3. **A contract gate you can break on purpose** ("change a field type and the build goes red", CONTRIBUTING).
4. **A known-gaps list** (planned, P3), which few sample repositories publish.

Things that are **not** differentiators and should not be used as headlines: the choice of Kotlin, the use
of Testcontainers, the existence of a Grafana dashboard. Many repositories have these.

---

## 6. Topics and discoverability

The repository has 10 GitHub topics (verified with the API on 2026-12-06): `avro`,
`event-driven-architecture`, `kafka`, `kotlin`, `microservices`, `opentelemetry`, `reference-implementation`,
`saga-pattern`, `schema-registry`, `spring-boot`. GitHub allows up to 20 topics, each 50 characters or fewer
(S26).

Proposed additional topics, only where the repo actually does the thing:

| Topic | Why it is true | Priority |
|---|---|---|
| `choreography` | ADR-001 | High |
| `idempotent-consumer` | ADR-003, `PaymentService` | High |
| `dead-letter-queue` | ADR-004, `RideRequestedListener` | High |
| `retry-topics` | ADR-004 | High |
| `testcontainers` | four services | Medium |
| `spring-kafka` | listeners | Medium |
| `distributed-tracing` | ADR-006 | Medium |
| `kotlin-spring` | Kotlin on Spring Boot | Low |

Do not add topics that describe aspirations (`production-ready`, `best-practices`).

---

## 7. Owned language and phrases for content

To be filled from the customer-research interviews (§3.1). Until then, the candidate phrases are assumptions:

- "what happens when the payment fails after the driver is assigned"
- "the message got retried and charged twice"
- "the ride is stuck in REQUESTED"
- "which service decides the ride is cancelled?"

Each phrase must be replaced by the verbatim wording from interviews before it is used in a headline.
