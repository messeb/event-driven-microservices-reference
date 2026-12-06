# ride-saga growth plan

A plan to make this repository the most useful reference for choreographed sagas and event-driven microservices
on Apache Kafka, measured honestly, starting from what the repository and the code actually are on 2026-12-06.

**Start here.** Read this page, then the [top five decisions](#4-the-top-five-decisions) and the
[90-day headline](#5-the-90-day-headline). The other files are the working detail.

---

## 1. Executive summary

- **The repository is a strong teaching asset with a small audience.** Over the last 14 days GitHub recorded
  **2 unique page visitors**, **21 clones (15 unique)**, **1 referrer**, and **0 stars, 0 forks and 0
  discussions** (repository API, 2026-12-06). The repository is about five months old and has one release.
- **The constraint is discovery.** Almost nobody arrives, and the stages after arrival (setup time, whether the
  saga runs, whether anyone returns) are not measured. Nothing in the data shows a downstream stage failing, and
  nothing shows one passing. The first work is measurement and correctness, then discovery probes.
- **The code is more honest than some of its documents, and one document is wrong.** The event catalogue matches
  every listener. But ADR-005 says state is committed before the event is published, and the code publishes inside
  the transaction, before commit. The send futures are never checked. A payment charge can be skipped by a
  cross-service race that the repository does not demonstrate. These are the first things to fix, because a
  promoted repository that a reader can break is a worse outcome than a quiet one.
- **The positioning should be "the runnable reference that shows its failure modes and its gaps".** It should not
  be "production-grade", because the repository's own ADRs say it is not.
- **Growth here means three things, in order:** a demo that a stranger can run in a stated time; a small library of
  reproducible failure modes that each teach one pattern; and a contributor path with scoped issues. Paid
  acquisition, purchased stars and sharing tactics that breach GitHub's policy are excluded.
- **The plan is measurable without tracking readers.** It uses GitHub's own traffic data and an opt-in demo report.
  No cookies, no pixels, no analytics on any page the project controls. That choice follows German and EU rules and
  also makes the data honest about its limits.

---

## 2. Goal and scope

**Goal (as set by the maintainer):** make this the best-known example of event-driven architecture on the web.

**How the plan makes that measurable.** "Best-known" cannot be measured directly, and the plan does not claim it.
The plan tracks an observable proxy: **independent runs of the saga that reach a terminal state**, plus external
references (talks, posts, forks with changes, outside issues). Both are defined in [05](05-north-star-and-metrics.md).

**In scope:** the repository's documentation, its demo and code fixes that affect what a reader sees, its content
(walkthroughs and comparisons), its contributor path, and its measurement.

**Out of scope:** paid media, a monetisation model, a hosted service, new event types or services, an orchestrator
variant (a structural bet, deferred), and any change that would breach a platform's rules or German and EU law.

**Output discipline.** Only the files in this directory were created. No code, configuration or other file in the
repository was changed. Nothing was committed, pushed or published.

---

## 3. How to read the plan

| If you want to... | Read |
|---|---|
| Know what the repository does today, and what is wrong with it | [03 — demo and code backlog](03-demo-improvement-backlog.md) |
| Check the standards claims | [01 — standards and architecture](01-standards-and-architecture-review.md) |
| Check the domain model and bounded contexts | [02 — domain-driven design](02-ddd-review.md) |
| Decide who the repository is for and what to say | [04 — positioning and audiences](04-positioning-and-audiences.md) |
| See the numbers, the north star and the targets | [05 — north star and metrics](05-north-star-and-metrics.md) |
| See where growth is constrained, and the loops | [06 — funnel and growth loops](06-funnel-and-growth-loops.md) |
| Plan articles and walkthroughs | [07 — content and SEO](07-content-and-seo.md) |
| Choose channels and take part in communities | [08 — community and channels](08-community-and-channels.md) |
| See the experiments, in order | [09 — experiments backlog](09-experiments-backlog.md) |
| Know what gets measured and how readers are protected | [10 — measurement and analytics](10-measurement-and-analytics.md) |
| Know the legal and ethical lines | [11 — legal and ethics](11-legal-and-ethics.md) |
| Plan the next 90 days | [12 — 90-day roadmap](12-roadmap-90-days.md) |
| Know the risks and when to stop | [13 — risks and kill criteria](13-risks-and-kill-criteria.md) |
| Check any URL, date or claim | [sources.md](sources.md) |

**Labels used throughout.**

- **VERIFIED, SNIPPET-ONLY, UNVERIFIED** — the status of an external source (see [sources.md](sources.md)).
- **⚠️ Assumption** — a number or claim that is not measured. It has a stated check.
- **F-numbers** (F1 to F15) — findings from the code, in [03](03-demo-improvement-backlog.md).
- **D-numbers** (D1 to D9) — domain findings, in [02](02-ddd-review.md).
- **P-numbers** (P1 to P9) — proposals that are not in the code, in [03](03-demo-improvement-backlog.md).
- **E-numbers** (E01 to E12) — experiments, in [09](09-experiments-backlog.md).

---

## 4. Table of contents

1. [README](README.md) — this page: summary, decisions, headline
2. [01 — Standards and architecture review](01-standards-and-architecture-review.md): AsyncAPI, CloudEvents, schema
   governance and licences, outbox, saga style, delivery semantics, versions, observability, documentation practice
3. [02 — Domain-driven design review](02-ddd-review.md): four bounded contexts, context map, aggregates, language,
   naming drift, value objects, proposals
4. [03 — Demo and code improvement backlog](03-demo-improvement-backlog.md): what works, fifteen findings with
   evidence, nine proposals, recommended order
5. [04 — Positioning and audiences](04-positioning-and-audiences.md): the one-page strategy, the positioning
   statement, five audiences, customer research plan, topics
6. [05 — North star, KPI tree and AARRR](05-north-star-and-metrics.md): baseline numbers, north star, tree, targets
7. [06 — Funnel, constraint and growth loops](06-funnel-and-growth-loops.md): bottom-up check, funnel, four loops,
   levers and hacks
8. [07 — Content and SEO](07-content-and-seo.md): the walkthrough series, comparison pages, distribution, quality checks
9. [08 — Community and channels](08-community-and-channels.md): BRASS scoring of channels, waterholes, speaking,
   checks before posting
10. [09 — Experiments backlog](09-experiments-backlog.md): twelve candidates with ICE scores and experiment cards
11. [10 — Measurement and analytics](10-measurement-and-analytics.md): sources, snapshot, demo-report data dictionary,
    validity limits
12. [11 — Legal and ethics](11-legal-and-ethics.md): non-negotiables, GDPR and TDDDG, claims, review tiers, licences
13. [12 — 90-day roadmap](12-roadmap-90-days.md): timeline, week by week, three gates, rhythm, decisions needed
14. [13 — Risks and kill criteria](13-risks-and-kill-criteria.md): risk register, kill rules, Gate C options
15. [sources.md](sources.md): every URL with access date and verification status, and the list of unverified claims

---

## 5. The 90-day headline

Measure first, fix what a reader can break, then promote what works. Concretely:

| Window | Headline |
|---|---|
| **Weeks 1 to 4** | Start the weekly snapshot. Publish the honest first screen and a known-gaps page (the quick win). Enable Discussions. Begin the publish-after-commit fix with failing tests first. Recruit volunteers to time a run from a clean clone. |
| **Weeks 5 to 8** | **Gate A** (week 5) and **Gate B** (week 8). Merge the fix. Reproduce and write up the payment race. Open five scoped good-first-issues. Generate an AsyncAPI document in CI. Decide the lighter onboarding path from the timing data. |
| **Weeks 9 to 12** | If the gates pass, one Show HN post, observed for 72 hours. One talk proposal. A second walkthrough on retries and dead letters. **Gate C** on 1 March 2027 decides: continue, change, pause or stop. |

Full sequence: [12 — 90-day roadmap](12-roadmap-90-days.md).

---

## 6. The constraint, with its number

> **Discovery is the constraint.** The number is **2 unique page visitors and 1 referrer in 14 days**
> (GitHub traffic API, 2026-12-06). Activation (time to CONFIRMED) is the second risk and is unmeasured. Retention
> and fit cannot be measured with the data that exists, so they are the first measurement, not a finding.

Full bottom-up check: [06 — funnel and growth loops](06-funnel-and-growth-loops.md) §2.

---

## 7. Experiment backlog at a glance

Scored with ICE (Impact, Confidence, Ease, each 1 to 10). Full cards in [09](09-experiments-backlog.md).

| Rank | ID | Candidate | ICE |
|---|---|---|---|
| 1 | E02 | Weekly snapshot and demo-report template (prerequisite) | 7.3 |
| 2 | E01 | Publish after commit, await sends, correct ADR-005 (prerequisite) | 7.0 |
| 3 | E03 | Honest first screen and known-gaps page (quick win) | 6.7 |
| 4 | E04 | Time to CONFIRMED, measured with volunteers | 6.7 |
| 5 | E10 | Enable Discussions | 6.7 |
| 6 | E09 | Scoped good-first-issues and contributor path | 6.3 |
| 7 | E12 | Topics and awesome-list submissions, after checks | 6.3 |
| 8 | E08 | One Show HN post (gated) | 6.0 |
| 9 | E07 | Payment-race walkthrough | 5.7 |
| 10 | E05 | Lighter onboarding path (devcontainer or Codespaces) | 5.3 |
| 11 | E06 | AsyncAPI generated from Avro in CI | 5.3 |
| 12 | E11 | One talk proposal | 4.7 |

---

## 8. The top five decisions

These are the decisions the maintainer must take. Each has a default, and the default is what this plan assumes.
The full list of decisions, with the reasons, is in [12](12-roadmap-90-days.md) §5.

| # | Decision | Recommendation | Why | Detail |
|---|---|---|---|---|
| **1** | **Fix the publish ordering and the discarded send futures before any promotion.** Correct ADR-005 in the same change. | Yes | The repository's own ADR describes a different system from the one that runs. A reader who reads the ADR and then the code will find the mismatch, and the first public post about the repository should not be a bug report. | [03](03-demo-improvement-backlog.md) F1, F2; [01](01-standards-and-architecture-review.md) §2.5 |
| **2** | **Position as "the runnable reference that shows its failure modes and its gaps"**, and replace "production-grade" with a claim the code supports. | Yes | "Production-grade" is contradicted by ADR-005 and by the findings. The failure-mode story is the one thing the repository does better than most sample projects. | [04](04-positioning-and-audiences.md) §2 |
| **3** | **Measure the project, not the readers.** Use GitHub's traffic data, a weekly snapshot, and an opt-in demo report. No cookies, pixels or analytics on any page the project controls. | Yes | Two visitors cannot support analytics anyway, and the German rules (TDDDG §25) make reader tracking a consent question the plan does not need to ask. The opt-in report gives the activation number that matters. | [10](10-measurement-and-analytics.md); [11](11-legal-and-ethics.md) §2 |
| **4** | **Treat activation (time to CONFIRMED) as the first measured gap, and do not promote before it is known.** Time it with volunteers first. Consider a lighter path only after that. | Yes | A 12-container stack is a heavy first step, and promotion would send readers into it before anyone knows how many finish. | [09](09-experiments-backlog.md) E04, E05; [12](12-roadmap-90-days.md) Gate B |
| **5** | **Use one hack, gated, and no paid anything.** One Show HN post after the gates pass; no paid media, no purchased stars, no automation, no list spam. | Yes | GitHub prohibits automated starring and inauthentic activity (S27), and paid media has no conversion event or payback to justify it. A single honest launch is the one hack the plan keeps. | [08](08-community-and-channels.md) §1; [11](11-legal-and-ethics.md) N1 |

**Not in the top five, but needed soon:** the non-tracking analytics stance, the known-gaps page, and the AsyncAPI
document. They are in the 90-day plan.

---

## 9. What the plan does not claim

- It does not claim the repository is popular, widely used or "best-known". It has no data that shows either.
- It does not claim any figure for setup time, reader success rate, retention or search volume. Those are measured
  first (E04, E02) or checked with a tool before use (07).
- It does not claim the competitive landscape. No competitor was researched in this review, and the plan says so
  where it matters ([04](04-positioning-and-audiences.md) §4).
- It does not claim that the standards are settled. The sources were read on 2026-12-06 and will age; each has a date.
- It does not give legal advice. Where a German or EU rule is stated, the primary source and its date are in
  [sources.md](sources.md), and a qualified lawyer should check any material decision.

---

## 10. Open questions for the maintainer

1. How many hours per week are realistic (the plan assumes five)?
2. Is a public, opt-in demo-report template acceptable, given that the reporter's handle becomes public?
3. Which of the community venues in [08](08-community-and-channels.md) would the maintainer be comfortable joining?
4. Is there an employer or sponsor relationship that must be disclosed in talks and posts (R13)?
5. Does the maintainer want the repository to stay a teaching reference only, or to attract contributors? The
   contributor path (E09) changes the work load.

---

*Prepared from the repository on branch `docs/growth-hacking-plan`, and the growth-hacking plugin's skills.
Measured values are dated 2026-12-06. Targets are hypotheses; each is labelled.*
