# 07 — Content and SEO

A content engine for the repository: one walkthrough series built on the demo's failure modes, comparison
pages for decisions readers already face, and a publishing rhythm that a single maintainer can sustain.

Part of the [growth plan](README.md). Feeds [06](06-funnel-and-growth-loops.md) (Loop A) and
[08](08-community-and-channels.md) (distribution). Technical SEO (metadata, structured data, crawl
control, Core Web Vitals) belongs to the `seo` plugin and is **not** applied here; this file covers what to
write and where to publish it.

**Search demand has not been measured.** No keyword or volume data was pulled for this plan. Every keyword
below is a theme to check with a keyword tool before a page is written. Nothing here is a volume estimate.

---

## 1. Principles

1. **Every article runs.** Each piece points to a `make` target and states the commit it was tested on.
   A failure-mode article without a runnable demo is not published.
2. **Say what the code does, including the gaps.** When an article finds a gap (F1, F4 in
   [03](03-demo-improvement-backlog.md)), it says so, and links the fix or the ADR.
3. **Quotable facts.** Each article has at least three short, specific, checkable statements a reader or an
   AI assistant could cite (for example: "the demo's payment charge is skipped when the fare is 500 or more").
4. **No search-led pages without a reader.** A page exists only if it answers a question a reader asked in
   their own words (see the interview phrases in [04](04-positioning-and-audiences.md) §7).
5. **Distribution is half the work** (content-and-seo-growth skill). Each article gets a planned share
   (§6), not only a publish date.

---

## 2. Pillar series: "Watching a ride saga fail"

Eight parts. Each part is one failure mode, reproducible with a `make` target, and each one teaches one
pattern. The order follows the reader's path from a working saga to a hard problem.

| # | Working title (to test with readers) | Demo | Pattern taught | Repo status today | Needed before publishing |
|---|---|---|---|---|---|
| 1 | Run a choreographed saga in fifteen minutes | `make up`, `make demo` | Choreography (ADR-001) | Works; setup time unmeasured | E04 timing data |
| 2 | Why the driver is released when the ride is cancelled | `make demo-payment-failure` | Compensation by observation | Works | None |
| 3 | A poison message does not block the other rides | `make demo-poison` | Retry topics and DLT (ADR-004) | Works; DLT handler on one listener only (F9) | None |
| 4 | Charging twice when the broker redelivers | `make demo-duplicate` | Idempotent consumer (ADR-003) | Works | None |
| 5 | A payment that arrives before the driver | `demo-race` (P5, not built) | Cross-topic ordering (D1, F4) | **Not built**; reproduction needed | Reproduce, then fix or document |
| 6 | The ride that is stuck in REQUESTED | `demo-stuck` (P5, not built) | Saga anomalies and timeouts (F3, F5) | **Not built** | Timeout sweep or documented manual re-drive |
| 7 | Dual writes and the outbox you did not write | `demo-lost-commit` (P5, not built) | Dual write (ADR-005, F1) | **Not built** | Publish-after-commit fix (E01) |
| 8 | Schema changes that break the build, on purpose | `contracts` test | Compatibility gate (ADR-002) | Works | Break-and-fix recording |

**Order of production:** 1, 4, 8 (they work today; articles 1 and 4 need only the timing data and the
existing demo), then 5 (the first reproduced failure; it is the content hook for the whole series), then 7
after the F1 fix, then 6.

**Evidence rule for each part:** the article quotes the demo's real output (captured in a dated log file
kept with the article's draft), not an imagined output.

---

## 3. Comparison pages

Searchers in a decision look for comparisons. The repo can answer some of them with its own code, which is
the strongest kind of comparison because it is checkable.

| Page (working title) | Question the reader has | What the repo can show | What it cannot show |
|---|---|---|---|
| Choreography or orchestration for a ride saga | "Which saga style should we pick?" | ADR-001 and the saga as built; where the flow is implicit | An orchestrated version (structural bet; not in 90 days, see [09](09-experiments-backlog.md)) |
| Outbox or dual write for event publishing | "Do we need an outbox?" | ADR-005, the failure window, the publish-order fix | Production incident data; the repo has none |
| Kafka at-least-once with idempotent consumers, or exactly-once | "Is exactly-once worth it?" | ADR-003, `processed_events`, `make demo-duplicate` | Exactly-once inside Kafka Streams (not in the repo) |
| Avro or JSON Schema or Protobuf for event contracts | "Which format for governed evolution?" | ADR-002, the compatibility test | Protobuf or JSON Schema implementations (not in the repo) |
| Retry topics or a blocking retry | "How should failed messages be retried?" | ADR-004 and the retry topics in kafka-ui | A benchmark (none exists) |

Each comparison page states what the repo does not cover, in its first paragraph. That is both the honest
position and the reason a reader trusts the rest.

---

## 4. Other formats

| Format | Purpose | Owner | Cadence |
|---|---|---|---|
| **Decision note** (one ADR explained in 600 words, linked from the ADR) | Reads the ADR's consequences aloud for a reader | Maintainer | One per ADR that changes |
| **Reproduction log** (what ran, on what machine, with the output) | The evidence behind each article | Maintainer | Each article |
| **Known-gaps page** (P3) | The honest index of what the repo does not do | Maintainer | Updated with each fix |
| **Talk outline** (see [08](08-community-and-channels.md)) | Reuses parts 5 and 7 | Maintainer | One per talk |
| **Event storming recording** (DD2) | Shows how the context map was built | Maintainer, with participants | Once; updated on change |

---

## 5. Topic selection (business value × winnability)

The content-and-seo-growth skill ranks topics by business value times winnability, not by volume. For
this repo the "business value" is a reader who runs the demo and then talks about it. The ranking below is
a judgement, not a measured score.

| Topic cluster | Business value (judgement) | Winnability (judgement) | Priority |
|---|---|---|---|
| Failure modes of a choreographed saga | High: the repo is unusually good at this | Medium: few runnable examples | **1** |
| Kafka retries and dead letters, in code | High | Medium: many articles, few runnable ones | **2** |
| Dual writes and the outbox, with honest trade-offs | High | Medium: crowded, but the repo has a real gap to show | **3** |
| Schema evolution gates in CI | Medium | High: the repo has a working gate | **4** |
| Tracing across Kafka hops (Micrometer and OTel) | Medium | Medium: the attribute conventions are still in development (S19), which makes the article perishable | **5, with a dated note** |
| Generic "microservices with Kafka" tutorial | Low | Low | **Do not write** |

---

## 6. Distribution plan per article

Each published piece gets the same four distribution steps, none of which is paid.

| Step | Where | Rule |
|---|---|---|
| 1 | Repository: link from the README "Documentation" section and from the relevant ADR | Always |
| 2 | Owned copy: a long version with the reproduction log, as a repository file under `docs/` | Always, so the article survives platform changes |
| 3 | Community answer: one reply in a thread where the question was asked, linking the article only if it answers it | Only when relevant; never a drop |
| 4 | Talk or meetup slot, when the article is the basis of one | Optional |

Platforms (blog hosts, newsletters, social networks) are chosen in [08](08-community-and-channels.md), with
their rules checked first.

---

## 7. Measurement

Measured with the method in [10](10-measurement-and-analytics.md). In short:

- Per article: GitHub-level signals (repository views in the two weeks after publication; clones; referrers
  naming the article's host). Article-level visits are measured only if the host provides them without
  tracking users (check before publishing).
- Per series: repository visitors and demo reports in the 30 days after each part.
- Decision horizon: judge each article at 6 and 12 months, not at 6 weeks (content-and-seo-growth skill).
  The first 6 weeks will show almost nothing.

---

## 8. Quality checks before publishing

- [ ] The article's commands run on a clean clone, and the output matches the saved log
- [ ] Every claim about behaviour cites a file, a test or a log line
- [ ] Known gaps the article touches are named, with a link
- [ ] The simulated parts (payment, notification) are labelled as simulated
- [ ] Versions are stated (Kafka 4.1.0, Spring Boot 4.1.0 as pinned), and the date is on the page
- [ ] No claim that depends on an unverified source (see [sources.md](sources.md))
- [ ] Any AI-assisted drafting was checked line by line against the running code
- [ ] No third-party trackers or embeds on the page (see [11](11-legal-and-ethics.md))

---

## 9. What we will not publish

- Pages generated in bulk from templates, with the saga name swapped in.
- "Top N Kafka tools" lists that the repo cannot back up with running code.
- Benchmarks. None has been run, and none would be meaningful for a reference repo.
- Comparisons with named competitors' products. Their features were not checked in this review.
