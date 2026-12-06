# 01 — Standards and architecture review (as of 2026-12-06)

Compares the current state of the standards and practices relevant to event-driven Kafka systems with
what this repository does. Source IDs (`S01`…) point to [sources.md](sources.md), where every URL and
access date is listed. Confidence tags follow the research: **VERIFIED** (primary page read),
**SNIPPET-ONLY** (search result only), **UNVERIFIED** (not checked).

Part of the [growth plan](README.md). Code evidence is in [03](03-demo-improvement-backlog.md).

---

## 1. Summary

| # | Area | Repo today | Current standard or practice | Gap | Action |
|---|---|---|---|---|---|
| 1 | Event contract description | Avro schemas plus a hand-written catalogue (`docs/events.md`) | AsyncAPI 3.x; Kafka binding 0.5.0 (S01, S02, SNIPPET-ONLY for 3.1.0) | No machine-readable event document | P4 in [03](03-demo-improvement-backlog.md) |
| 2 | Event envelope | Custom Avro fields (`eventId`, `occurredAt`) and custom headers (`x-correlation-id`, `x-causation-id`) | CloudEvents 1.0.2, CNCF graduated 2024-01-25; Kafka binding in binary or structured mode (S03–S05) | No mapping to CloudEvents attributes | Document the mapping (low cost); adopt CE headers only if a consumer needs it |
| 3 | Schema compatibility | BACKWARD via `SchemaCompatibilityTest` and the registry | Registry default is BACKWARD (non-transitive); BACKWARD_TRANSITIVE when new consumers must read all history (S06, VERIFIED) | ⚠️ Registry compatibility level is not set in code I read; if default, it is non-transitive | Set the level explicitly per subject and document it |
| 4 | Schema registry licence | Confluent Schema Registry, ADR-002 notes CCL | Schema Registry is under the Confluent Community License, which is source-available and not OSI-approved; Apicurio Registry is Apache-2.0 and a CNCF Sandbox project (accepted 2026-03-12) (S07, S08, S09) | Licence note exists; no tested alternative | Keep the note; optional proof run with Apicurio as a comparison |
| 5 | Dual write and outbox | No outbox (ADR-005) | Outbox is the standard remedy for dual writes; relay via log tailing or polling; consumers must be idempotent (S10, S11) | ADR text does not match code (F1) | Keep the decision, fix the ordering, correct the ADR |
| 6 | Saga style | Choreography (ADR-001) | Choreography and orchestration are both standard; choreography has no automatic rollback and no isolation, so countermeasures are needed (S12) | Isolation anomalies are not documented | Add an "intermediate states" section (see §4) |
| 7 | Delivery semantics | At-least-once, idempotent producer, idempotent consumers (ADR-003) | Kafka at-least-once is the default; exactly-once is achievable inside Kafka and not across external systems (S15) | None in principle | Keep; state the boundary (ADR-003 already does) |
| 8 | Kafka version | Image `apache/kafka:4.1.0` | Downloads page lists 4.4.0 as the newest line, 4.3.2 and 4.2.2 as patch lines (S13, VERIFIED) | Behind the current line | Upgrade in a dedicated PR with the e2e run |
| 9 | Retries and DLT | `@RetryableTopic` on one listener; default error handler elsewhere | Non-blocking retries with `@RetryableTopic` are documented in Spring for Apache Kafka; the current line is 4.2.0 (S16) | Inconsistent across listeners (F9) | Standardise in `common` |
| 10 | Kafka tests | Testcontainers `org.testcontainers.kafka.KafkaContainer` with `apache/kafka:4.1.0` | The old `containers.KafkaContainer` is deprecated; `kafka.KafkaContainer` and `ConfluentKafkaContainer` are current (S18, VERIFIED) | Compliant | None |
| 11 | Messaging telemetry | Micrometer Tracing with OTel bridge (ADR-006) | OpenTelemetry messaging conventions are still in **Development** status; header propagation is not specified in the messaging spans page (S19) | Attribute names may change | Say so in the docs; do not promise stable attribute names |
| 12 | Architecture documentation | ADRs (Status, Context, Decision, Consequences), README Mermaid diagrams | MADR 4.0.0 is the current ADR template (S25); C4 is a common diagram set (S23); arc42 for full documentation (S24); ISO/IEC/IEEE 42010:2022 defines architecture description (S22) | No formal template; no C4 context and container views in `docs/` | Adopt MADR headers; add C4 context and container views |
| 13 | Runtime versions | Spring Boot 4.1.0; Gradle 8.14.5 (kept at 8.x, per CONTRIBUTING) | Spring Boot 4.2.0 is listed as current on the project page (S17, version only; GA and Java baseline UNVERIFIED) | One minor version behind | Dependency update PR; keep Gradle at 8.x as documented |
| 14 | OSS hygiene | Apache-2.0 LICENSE, CONTRIBUTING, CODE_OF_CONDUCT, SECURITY, CODEOWNERS, issue and PR templates, Dependabot | GitHub Topics limits are 20 topics, 50 characters each (S26); the repo has 10 topics | Good | Use the remaining topic slots (see [04](04-positioning-and-audiences.md)) |

---

## 2. Detail by area

### 2.1 Event contracts

- **What is current.** AsyncAPI 3.1.0 is the newest spec release in the sources I found (S01,
  SNIPPET-ONLY, released 2026-01-31 per the search snippet). The Kafka binding page lists `bindingVersion`
  0.5.0 and says the field defaults to `latest` when omitted (S02, VERIFIED).
- **What the repo does.** Avro schemas in `contracts/src/main/avro/` are the source of truth, and
  `docs/events.md` is a hand-written catalogue. The catalogue matches the listeners (checked, see
  [03](03-demo-improvement-backlog.md) §1). ADR text "AsyncAPI ... skipped for now: a second source of
  truth is not worth it" is a defensible position for a 7-event system.
- **Where the standard changes the answer.** For a reference repo, the audience is partly tool users:
  AsyncAPI lets a reader generate documentation and code without running Kafka. The second source of
  truth can be avoided by generating the AsyncAPI document from the Avro schemas in CI, so the cost is a
  build step, not a manual copy.

### 2.2 Envelope and headers

- **What is current.** CloudEvents core is v1.0.2 (S03; the release date is shown in the snippet as
  2022-02-05, SNIPPET-ONLY). Its Kafka binding defines binary mode (event data in the value, attributes
  in `ce_`-prefixed headers) and structured mode (JSON envelope with `content-type:
  application/cloudevents+json`) (S04, VERIFIED). CloudEvents graduated in CNCF on 2024-01-25 (S05).
- **What the repo does.** The envelope is custom: `eventId` and `occurredAt` inside each Avro record,
  plus `x-correlation-id` and `x-causation-id` headers set in `EventPublisher`. The W3C `traceparent`
  header comes from Micrometer.
- **Recommendation.** Keep the Avro envelope, because the Confluent wire format and the compatibility
  gate depend on it. Document the mapping in `docs/events.md`: `id` = `eventId`, `time` = `occurredAt`,
  `subject` = `rideId`, `type` = the topic-based event name, `source` = the producing service. This is a
  convention change with no code cost and makes the catalogue legible to people who know CloudEvents.

### 2.3 Schema compatibility

- **What is current.** The Confluent docs list seven compatibility types. BACKWARD is the default and is
  non-transitive. BACKWARD_TRANSITIVE checks against every earlier version, which is what you want when
  new consumers may replay old data (S06, VERIFIED, page updated 2026-11-09 per footer).
- **What the repo does.** `SchemaCompatibilityTest` checks each schema against frozen copies in
  `previous-schemas/`. The registry enforces BACKWARD at runtime. I did not find a per-subject
  compatibility setting in the code I read.
- **Action.** ⚠️ Verify the subject-level compatibility setting in the registry (`GET /config/<subject>`
  against the compose stack). If it is the default, switch the subjects to BACKWARD_TRANSITIVE and say why
  in ADR-002. The repo's own rule ("an optional field with a default") is only fully safe under the
  transitive check across all history.

### 2.4 Licences

- **What is current.** Confluent's FAQ states that Schema Registry and several other components are under
  the Confluent Community License, which is source-available. The restricted use is an "Excluded Purpose",
  offering a hosted service that competes with Confluent's products. Internal use, embedding and
  modification are not restricted (S07, VERIFIED). This is a summary of a licence and is not legal advice.
- **Alternative.** Apicurio Registry is Apache-2.0 (S08, VERIFIED) and was accepted as a CNCF Sandbox
  project on 2026-03-12 (S09, VERIFIED). ADR-002 already names it as the alternative.
- **Action.** Keep the licence note in ADR-002 and the README footer. A proof run against Apicurio's
  Confluent-compatible API would turn the note into a tested alternative. Cost: one day.

### 2.5 Outbox and dual writes

- **What is current.** The outbox pattern writes the event to an outbox table in the same transaction as
  the state change. A relay (log tailing or polling) publishes it. Duplicates are possible, so consumers
  must be idempotent (S10, VERIFIED). Debezium's outbox event router is the common log-tailing
  implementation; its default key is `aggregateid`, which keeps per-aggregate ordering (S11, VERIFIED,
  Debezium 3.7 stable docs).
- **What the repo does.** ADR-005 accepts the dual-write window and says state is committed before the
  event is published. The code publishes inside the transaction (F1). That makes the window larger and
  different from the one ADR-005 describes: the event can leave for a state that is later rolled back.
- **Recommendation.** Two steps, in this order. (1) Publish after commit. This removes the rollback case
  without any new component. The crash-between-commit-and-send case remains, and ADR-005 keeps accepting it.
  (2) Keep the outbox as a documented comparison, not a default. For money paths (payment) the outbox is
  the honest recommendation, and the README should say so.

### 2.6 Saga style and isolation

- **What is current.** Choreography means each step publishes events that trigger the next. Orchestration
  means a central coordinator issues commands. Sagas have no automatic rollback, so compensating
  transactions must be designed, and no isolation, so countermeasures are needed (S12, VERIFIED).
- **What the repo does.** ADR-001 chooses choreography and names its trade-offs (implicit flow, need for
  observability). The isolation side is not documented: a rider's `GET /api/rides/{id}` can show
  `DRIVER_ASSIGNED` while payment is still in progress. That is a normal saga anomaly, and a learner will
  ask about it.
- **Action.** Add a short section to ADR-001 or to `docs/`: "What a rider can observe in each state".
  It is a teaching asset, and it is cheap.

### 2.7 Delivery semantics

- **What is current.** Kafka documents at-most-once, at-least-once and exactly-once. The default is
  at-least-once. The idempotent producer deduplicates retries within a partition using a producer ID and
  sequence numbers (S15, VERIFIED on the Kafka 4.4 design page). Exactly-once is achievable inside Kafka
  (Kafka Streams, transactional producer with read-committed consumers) and needs external cooperation
  for anything outside it.
- **What the repo does.** ADR-003 uses at-least-once, `acks=all`, `enable.idempotence=true` and
  idempotent consumers keyed on `eventId`. The `application.yml` files confirm the producer settings.
- **Assessment.** Consistent with the docs. The only issue is the publish ordering (F1), which
  idempotence does not fix.

### 2.8 Versions and operations

| Component | Repo pin | Current line per sources | Note |
|---|---|---|---|
| Kafka image | `apache/kafka:4.1.0` | 4.4.0 newest, per the downloads page (S13, VERIFIED) | Upgrade PR with e2e |
| Schema Registry image | `confluentinc/cp-schema-registry:8.0.0` | not checked | Check with the Kafka upgrade |
| Spring Boot | 4.1.0 | 4.2.0 listed on the project page (S17, version only) | Dependency PR |
| Spring for Apache Kafka | via Boot | 4.2.0 is the current stable line (S16) | Follows Boot |
| Gradle | 8.14.5 (wrapper) | CONTRIBUTING says keep 8.x because of the Avro plugin | Keep |
| Testcontainers | via `libs.versions.toml` | `kafka.KafkaContainer` is current (S18) | Compliant |
| Grafana, Prometheus, Tempo, OTel Collector, kafka-ui | 11.4.0, 3.1.0, 2.6.1, 0.135.0, 1.3.0 | not checked in this review | Dependency PR, low priority |

Kafka 4.x is KRaft-only; ZooKeeper support was removed in 4.0 (S14, SNIPPET-ONLY). The compose stack is
on KRaft already, so no migration is needed. Any reference text that mentions ZooKeeper is out of date.

### 2.9 Observability

- **What is current.** OpenTelemetry's messaging span conventions are still in **Development** status. The
  messaging system name `kafka` is listed. The page does not specify how creation context is attached to
  messages, and it defers to W3C Trace Context for AMQP and MQTT (S19, VERIFIED). Kafka header propagation
  is therefore a convention that Micrometer and Spring Kafka implement; I did not verify their exact
  behaviour.
- **What the repo does.** Micrometer Tracing with the OTel bridge, OTLP to a collector, Tempo, Prometheus,
  Grafana. ADR-006 explains the choice. The correlation id is the repo's own and does not depend on the
  tracing vendor.
- **Action.** Document that attribute names follow a Development convention. Add the stuck-ride gauge (P7)
  and link the trace search in the walkthrough.

### 2.10 Architecture documentation

- **What is current.** MADR 4.0.0 (released 2024-09-17) is the current ADR template (S25, VERIFIED). C4
  defines four levels: context, container, component, code (S23, VERIFIED, no version stated).
  arc42 is a documentation template under CC BY-SA 4.0 (S24, VERIFIED for licence). ISO/IEC/IEEE
  42010:2022 defines architecture descriptions through viewpoints and model kinds, and prescribes no
  notation (S22, SNIPPET-ONLY).
- **What the repo does.** Six ADRs in a consistent Status / Context / Decision / Consequences form,
  which is close to MADR without its front matter. The README has a container-style Mermaid diagram and
  a sequence diagram of the saga. There are no C4 context or component views.
- **Action.** Convert the ADR headers to MADR (a mechanical change). Add a C4 context view and a C4
  container view in `docs/architecture.md` (Mermaid is enough). Do not add a component view for every
  service; it would not be read.

### 2.11 Engineering practice in the repo

| Practice | Present | Evidence |
|---|---|---|
| Static analysis | Yes | detekt and ktlint in `./gradlew build` (CONTRIBUTING, CI) |
| Unit and integration tests | Yes | 33 `@Test` functions; Testcontainers in four services |
| Contract gate | Yes | `SchemaCompatibilityTest` |
| Container build check | Yes | CI `docker` job, `push: false` |
| End-to-end on pull requests | No | `e2e` job only on `main` (F15) |
| Commit convention and changelog | Yes | Conventional Commits, git-cliff (CONTRIBUTING, `cliff.toml`) |
| Release provenance and SBOM | Not checked | ⚠️ `release.yml` was not read in this review |
| Dependency updates | Yes | Dependabot grouped into one PR (recent commits) |

---

## 3. What the standards do not settle

- **Whether to use an outbox in a reference repo.** The standards describe the outbox as the remedy for
  dual writes. They do not decide whether a teaching repo should include one. That is a judgement about
  the repo's purpose, and the plan recommends keeping the no-outbox default while stating its failure
  window correctly.
- **Whether CloudEvents is worth adopting.** It is a standard for interoperability. The repo's consumers
  are all in the same codebase, so the benefit is documentary, not technical, unless an external consumer
  appears.
- **Benchmarks.** None of the sources gives performance numbers that apply to this repo. The plan does not
  use any.

---

## 4. Proposed standards-driven changes (ranked)

1. **Fix publish ordering and document it correctly** (F1, F2). Standards basis: S10, S12. Effort: 1–2 days.
2. **Document isolation anomalies in the saga** (§2.6). Standards basis: S12. Effort: half a day.
3. **Set and document subject-level compatibility** (§2.3). Standards basis: S06. Effort: hours.
4. **Generate an AsyncAPI document from the Avro schemas in CI** (P4). Standards basis: S01, S02. Effort: 2–3 days.
5. **Document the CloudEvents attribute mapping** (§2.2). Standards basis: S03, S04. Effort: hours.
6. **Upgrade Kafka and Spring Boot pins** (§2.8). Standards basis: S13, S17. Effort: one PR each.
7. **Adopt MADR headers and add C4 context and container views** (§2.10). Standards basis: S23, S25. Effort: half a day.

---

## 5. Claims I could not verify

- The Spring Boot Java 21/25 baseline for Spring Boot 4.2.0 (S17).
- The exact default retry count of the spring-kafka default error handler (used in F4).
- The OpenTelemetry Kafka-specific attributes such as `messaging.kafka.message.key` (S19).
- Whether a newer AsyncAPI release exists after 3.1.0 (S01 is a snippet).
- The CloudEvents core release date (snippet only).
- Whether the registry's subject-level compatibility is set in the compose stack (§2.3).
- The Apicurio release number (third-party tracker only).
