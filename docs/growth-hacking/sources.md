# Sources

Every external URL cited in this plan, with the date it was accessed and how far it was verified. All external
sources were accessed on **2026-12-06**. Internal sources are the repository itself and the measurements taken
from it on the same day.

**Status key**

| Status | Meaning |
|---|---|
| **VERIFIED** | The primary page was read, in the research pass on 2026-12-06 |
| **SNIPPET-ONLY** | Only a search-result snippet was seen; the page was not read |
| **UNVERIFIED** | Named in the plan but not checked |

Pages without a visible date are marked "undated". Where a page shows a "last updated" or copyright year, that
is given.

---

## 1. Standards and technology (external)

| ID | Source | URL | Accessed | Status | Used in |
|---|---|---|---|---|---|
| S01 | AsyncAPI 3.1.0 release notes (released 2026-01-31 per snippet) | https://www.asyncapi.com/blog/release-notes-3.1.0 | 2026-12-06 | SNIPPET-ONLY | [01](01-standards-and-architecture-review.md) §2.1 |
| S02 | AsyncAPI Kafka binding (bindingVersion 0.5.0; defaults to `latest`) | https://www.asyncapi.com/docs/reference/bindings/kafka | 2026-12-06 | VERIFIED (undated) | 01, 09 (E06) |
| S03 | CloudEvents specification repository (core v1.0.2 per snippet) | https://github.com/cloudevents/spec | 2026-12-06 | SNIPPET-ONLY | 01 §2.2 |
| S04 | CloudEvents Kafka protocol binding (binary and structured modes; page titled 1.0.3-wip) | https://raw.githubusercontent.com/cloudevents/spec/main/cloudevents/bindings/kafka-protocol-binding.md | 2026-12-06 | VERIFIED (undated) | 01 §2.2 |
| S05 | CNCF: CloudEvents graduation, announced 2024-01-25 | https://www.cncf.io/announcements/2024/01/25/cloud-native-computing-foundation-announces-the-graduation-of-cloudevents/ | 2026-12-06 | VERIFIED | 01 §2.2 |
| S06 | Confluent: schema evolution and compatibility types (footer "Last updated Nov 09, 2026") | https://docs.confluent.io/platform/current/schema-registry/fundamentals/schema-evolution.html | 2026-12-06 | VERIFIED | 01 §2.3 |
| S07 | Confluent Community License FAQ (copyright 2014–2026) | https://www.confluent.io/confluent-community-license-faq/ | 2026-12-06 | VERIFIED | 01 §2.4, 11 §6 |
| S08 | Apicurio Registry LICENSE (Apache-2.0) | https://raw.githubusercontent.com/Apicurio/apicurio-registry/main/LICENSE | 2026-12-06 | VERIFIED | 01 §2.4 |
| S09 | CNCF: Apicurio Registry project page (Sandbox, accepted 2026-03-12) | https://www.cncf.io/projects/apicurio-registry/ | 2026-12-06 | VERIFIED | 01 §2.4 |
| S10 | microservices.io: Transactional outbox | https://microservices.io/patterns/data/transactional-outbox.html | 2026-12-06 | VERIFIED (copyright 2026) | 01 §2.5 |
| S11 | Debezium: outbox event router (stable docs, 3.7) | https://debezium.io/documentation/reference/stable/transformations/outbox-event-router.html | 2026-12-06 | VERIFIED | 01 §2.5 |
| S12 | microservices.io: Saga | https://microservices.io/patterns/data/saga.html | 2026-12-06 | VERIFIED (copyright 2026) | 01 §2.6 |
| S13 | Apache Kafka downloads page (4.4.0, 4.3.2, 4.2.2 listed) | https://kafka.apache.org/community/downloads/ | 2026-12-06 | VERIFIED (undated; two dates for 4.3.x/4.4.0 not reconciled) | 01 §2.8, 11 §6 |
| S14 | Apache Kafka 4.0.0 release announcement (KRaft-only) | https://kafka.apache.org/blog/2025/03/18/apache-kafka-4.0.0-release-announcement/ | 2026-12-06 | SNIPPET-ONLY | 01 §2.8 |
| S14a | Apache Kafka 4.1 upgrade notes | https://kafka.apache.org/41/getting-started/upgrade/ | 2026-12-06 | SNIPPET-ONLY (not read) | not cited in the body |
| S15 | Apache Kafka 4.4 design: delivery semantics | https://kafka.apache.org/44/design/design/ | 2026-12-06 | VERIFIED | 01 §2.7, 03 |
| S16 | Spring for Apache Kafka: retry topics (current stable 4.2.0 in sidebar) | https://docs.spring.io/spring-kafka/reference/retrytopic.html | 2026-12-06 | VERIFIED (undated) | 01 §2.8, 03 |
| S17 | Spring Boot project page (4.2.0 listed as current) | https://spring.io/projects/spring-boot | 2026-12-06 | VERIFIED for version only; GA and Java baseline UNVERIFIED | 01 §2.8 |
| S18 | Testcontainers: Kafka module (`kafka.KafkaContainer`, `ConfluentKafkaContainer`; deprecated `containers.KafkaContainer`) | https://java.testcontainers.org/modules/kafka/ | 2026-12-06 | VERIFIED (undated) | 01 §2.8 |
| S19 | OpenTelemetry: messaging span semantic conventions (status Development) | https://opentelemetry.io/docs/specs/semconv/messaging/messaging-spans/ | 2026-12-06 | VERIFIED (undated) | 01 §2.9, 07 |

## 2. Domain-driven design and architecture documentation (external)

| ID | Source | URL | Accessed | Status | Used in |
|---|---|---|---|---|---|
| S20 | DDD Crew: context mapping patterns (CC licence line inconsistent in the page) | https://github.com/ddd-crew/context-mapping | 2026-12-06 | VERIFIED (undated) | [02](02-ddd-review.md) |
| S21 | EventStorming (Alberto Brandolini) | https://www.eventstorming.com/ | 2026-12-06 | VERIFIED (undated) | 02 §6 |
| S22 | ISO/IEC/IEEE 42010:2022 (architecture description) | https://www.iso.org/standard/74393.html | 2026-12-06 | SNIPPET-ONLY (page returned no body text) | 01 §2.10 |
| S23 | C4 model (Simon Brown) | https://c4model.com/ | 2026-12-06 | VERIFIED (undated; no version) | 01 §2.10 |
| S24 | arc42 (licence CC BY-SA 4.0; copyright 2003–2026) | https://arc42.org/ | 2026-12-06 | VERIFIED for licence only | 01 §2.10 |
| S25 | MADR: Markdown architectural decision records (4.0.0, released 2024-09-17) | https://adr.github.io/madr/ | 2026-12-06 | VERIFIED | 01 §2.10 |

## 3. Community, discovery and platform rules (external)

| ID | Source | URL | Accessed | Status | Used in |
|---|---|---|---|---|---|
| S26 | GitHub Docs: classifying a repository with topics (20 topics, 50 characters) | https://docs.github.com/en/repositories/managing-your-repositorys-settings-and-features/customizing-your-repository/classifying-your-repository-with-topics | 2026-12-06 | VERIFIED (undated) | [04](04-positioning-and-audiences.md) §6, 01 |
| S27 | GitHub Acceptable Use Policies, section on spam and inauthentic activity (automated starring, inauthentic interactions) | https://docs.github.com/en/site-policy/acceptable-use-policies/github-acceptable-use-policies | 2026-12-06 | VERIFIED | [05](05-north-star-and-metrics.md), [11](11-legal-and-ethics.md) N1 |
| S28 | Hacker News: Show HN guidelines | https://news.ycombinator.com/showhn.html | 2026-12-06 | VERIFIED (undated) | [08](08-community-and-channels.md) §4, [09](09-experiments-backlog.md) E08 |
| S-r | r/apachekafka self-promotion rules | not fetched | — | UNVERIFIED | [08](08-community-and-channels.md) §2 |

## 4. Legal sources (Germany and EU)

| ID | Source | URL | Accessed | Status | Used in |
|---|---|---|---|---|---|
| S29 | TDDDG §25 (formerly TTDSG §25), gesetze-im-internet.de (page still shows the old URL slug; no version shown) | https://www.gesetze-im-internet.de/ttdsg/__25.html | 2026-12-06 | VERIFIED | [10](10-measurement-and-analytics.md) §1, [11](11-legal-and-ethics.md) §2.2 |
| S30 | GDPR Article 6 (secondary text site; EUR-Lex and gesetze-im-internet GDPR pages returned errors) | https://dsgvo-gesetz.de/art-6-dsgvo/ | 2026-12-06 | VERIFIED (secondary) | [11](11-legal-and-ethics.md) §2.3 |
| S31 | Saxony data-protection authority: cookies and third-party integration guidance (PDF, dated 2026-01-30 per filename) | https://www.datenschutz.sachsen.de/download/20260130_Cookies_und_Drittanbieter_in_Websites_und_Apps_datenschutzkonform_einbinden.pdf | 2026-12-06 | SNIPPET-ONLY | [11](11-legal-and-ethics.md) §2.2 |
| S32 | DSK "Orientierungshilfe Digitale Dienste" (PDF) | https://datenschutzkonferenz-online.de/media/oh/OH_Digitale_Dienste.pdf | 2026-12-06 | UNVERIFIED (not read) | [11](11-legal-and-ethics.md) §2.2 — **check before relying on it** |
| S33 | Web tracking guidance summary from a data-protection consultancy (undated) | https://www.dr-datenschutz.de/aufsichtsbehoerden-konkrete-vorgaben-zu-webtracking/ | 2026-12-06 | SNIPPET-ONLY | consulted, not cited in the body |

## 5. Measurement sources (external APIs used)

| ID | Source | Accessed | Status | Used in |
|---|---|---|---|---|
| S34 | GitHub REST API: traffic endpoints (`traffic/views`, `traffic/clones`, `traffic/popular/referrers`, `traffic/popular/paths`) — the endpoints were called successfully; their documentation page was not fetched | 2026-12-06 | UNVERIFIED docs; endpoints observed to work | [05](05-north-star-and-metrics.md) §1, [10](10-measurement-and-analytics.md) |
| S35 | GitHub REST API: repository endpoints (`repos/{owner}/{repo}`, `releases`, `issues`, `pulls`) — called successfully; docs not fetched | 2026-12-06 | UNVERIFIED docs; endpoints observed to work | [05](05-north-star-and-metrics.md) §1 |

---

## 6. Internal sources (the repository and the growth skills)

| ID | Source | Read or measured | Used in |
|---|---|---|---|
| I01 | Repository `README.md` | 2026-12-06 | 03, 04, 05 |
| I02 | `docs/adr/001` to `006` (six decision records) | 2026-12-06 | 01, 02, 03 |
| I03 | `docs/events.md` (event catalogue) | 2026-12-06; cross-checked against all `@KafkaListener` declarations | 02, 03 |
| I04 | Services `src/main` (booking, driver-matching, payment, notification) and `common/` | 2026-12-06 (key files read: `Ride.kt`, `RideService.kt`, `RideController.kt`, `BookingSagaListener.kt`, `PaymentService.kt`, `PaymentSagaListener.kt`, `RideRequestedListener.kt`, `RideCancelledListener.kt`, `DriverPool.kt`, `RideOutcomeListener.kt`, `EventPublisher.kt`, `KafkaCorrelationConfig.kt`) | 02, 03 |
| I05 | `contracts/src/main/avro/*.avsc` and `contracts/src/test/…/SchemaCompatibilityTest.kt` | 2026-12-06 | 01, 02 |
| I06 | `Makefile`, `scripts/demo*.sh`, `scripts/e2e.sh` | 2026-12-06 | 03, 04 |
| I07 | `docker-compose.yml` (12 image entries counted) and `docker/` | 2026-12-06 | 06 |
| I08 | `.github/workflows/ci.yml`, `release.yml`, `dependabot.yml`, issue and PR templates | 2026-12-06 (`ci.yml` read; `release.yml` not read) | 01 §2.11 |
| I09 | `gradle/libs.versions.toml` (Spring Boot 4.1.0), `gradle/wrapper` (Gradle 8.14.5), `CONTRIBUTING.md` | 2026-12-06 | 01 §2.8 |
| I10 | GitHub repository metadata, traffic, clones, referrers and popular paths for the repository | 2026-12-06 | [05](05-north-star-and-metrics.md) §1 |
| I11 | The `growth-hacking` plugin's skills (24 `SKILL.md` files, version 1.2.0), read in full on 2026-12-06 | 2026-12-06 | all files, especially [06](06-funnel-and-growth-loops.md), [09](09-experiments-backlog.md), [11](11-legal-and-ethics.md) |

---

## 7. Claims I could not verify

These are stated in the plan as assumptions, as unverified, or not at all. None is load-bearing for a
decision, and each has a named check.

| Claim | Where it appears | Check before relying on it |
|---|---|---|
| The exact default retry count of spring-kafka's default error handler | [03](03-demo-improvement-backlog.md) F4 | Read the spring-kafka 4.x `DefaultErrorHandler` documentation |
| Whether GitHub counts Actions checkouts as clones | [05](05-north-star-and-metrics.md) §1.1 | Compare a clone count with a known CI run; GitHub documentation |
| Whether container registry pulls are visible for the repository's packages | [05](05-north-star-and-metrics.md), [10](10-measurement-and-analytics.md) | Check the package page for the repository's images |
| Subject-level compatibility setting in the registry | [01](01-standards-and-architecture-review.md) §2.3 | `GET /config/<subject>` on the compose stack |
| Spring Boot 4.2.0 GA status and Java 21/25 baseline | [01](01-standards-and-architecture-review.md) §2.8 | Spring Boot release notes |
| OpenTelemetry Kafka-specific attributes (for example `messaging.kafka.message.key`) | [01](01-standards-and-architecture-review.md) §2.9 | OpenTelemetry Kafka semantic conventions page |
| AsyncAPI release after 3.1.0 | [01](01-standards-and-architecture-review.md) §2.1 | AsyncAPI release page on GitHub |
| CloudEvents core release date (snippet shows 2022-02-05) | [01](01-standards-and-architecture-review.md) §2.2 | CloudEvents release page |
| German supervisory authority guidance on analytics (DSK) | [11](11-legal-and-ethics.md) §2.2 | Read S32 and the DSK site; check the date |
| Subreddit self-promotion rules | [08](08-community-and-channels.md) §2 | Read the subreddit's rules page |
| Existence, activity and rules of named communities, awesome lists, conferences and call-for-papers | [08](08-community-and-channels.md), [09](09-experiments-backlog.md) E11, E12 | Check each one on its own site before use |
| Competitor and alternative sample repositories (features, licences, popularity) | [04](04-positioning-and-audiences.md) §4 | Public-source scan (week 2 of [12](12-roadmap-90-days.md)) |
| Search demand and keyword volumes | [07](07-content-and-seo.md) | Keyword tool, before any page is written |
| Release provenance and SBOM in `release.yml` | [01](01-standards-and-architecture-review.md) §2.11 | Read `release.yml` |
| Grafana, Prometheus, Tempo, OTel Collector and kafka-ui version currency | [01](01-standards-and-architecture-review.md) §2.8 | Each project's release page |
| Event-contract documentation guidance from CNCF or the EDA community | [01](01-standards-and-architecture-review.md) §3 | Not found in the sources checked |
| Free hosted-environment tier limits (for the devcontainer or Codespaces option) | [09](09-experiments-backlog.md) E05 | GitHub Codespaces pricing page, on the day of decision |
| ISO/IEC/IEEE 42010 details beyond the title and year | [01](01-standards-and-architecture-review.md) §2.10 | Read the standard's abstract on the ISO page |
| Event-storming workshop availability and pricing | [02](02-ddd-review.md) DD2 | Event-storming site, on the day |

## 8. Summary of changes since 2024 that the plan depends on

- Kafka 4.x is KRaft-only (S14, SNIPPET-ONLY). The downloads page lists 4.4.0 as the newest line (S13).
- Confluent Schema Registry is under the Confluent Community License, not Apache-2.0 (S07).
- Apicurio Registry is a CNCF Sandbox project, accepted 2026-03-12 (S09).
- AsyncAPI's current spec line is 3.x; the Kafka binding is 0.5.0 (S01 snippet, S02).
- Testcontainers' `containers.KafkaContainer` is deprecated; `kafka.KafkaContainer` is current (S18).
- OpenTelemetry messaging conventions remain in Development status (S19).
- MADR 4.0.0 is the current release (S25).
