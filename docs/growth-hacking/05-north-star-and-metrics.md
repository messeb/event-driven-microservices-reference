# 05 — North star, KPI tree and AARRR

The measurement system for the repository: one north star, the tree that explains it, the funnel stages,
the baseline that exists today, and the targets. Every target is a **hypothesis** and is marked as such.

Part of the [growth plan](README.md). Measurement method is in [10](10-measurement-and-analytics.md).

---

## 1. Baseline (measured 2026-12-06)

These numbers come from the GitHub REST API for the public repository, queried on 2026-12-06. GitHub's
traffic endpoints cover the last 14 days. Nothing here is modelled.

| Measure | Value | Source |
|---|---|---|
| Repository created | 2026-07-05 | `repos/{owner}/{repo}` |
| Last push | 2026-12-06 | same |
| Stars | **0** | same |
| Forks | **0** | same |
| Watchers | **0** | same |
| GitHub Discussions | **disabled** | same (`hasDiscussionsEnabled: false`) |
| Issues | enabled; the issues list returned 27 items including pull requests (not split) | `issues?state=all` |
| Releases | 1 (`v0.1.0`, 2026-07-05) | `releases` |
| Commits on the default branch | 37 | `git log` |
| Repository topics | 10 | `repos/{owner}/{repo}` |
| Page views, last 14 days | **8 total, 2 unique** | `traffic/views` |
| Clones, last 14 days | **21 total, 15 unique** | `traffic/clones` |
| Referrers, last 14 days | `github.com`: 1 total, 1 unique | `traffic/popular/referrers` |
| Popular pages, last 14 days | the repository overview and several files and folders, one unique view each (the response was truncated in review, so the full list is not recorded here) | `traffic/popular/paths` |
| Container image pulls | not checked (⚠️ see [10](10-measurement-and-analytics.md)) | — |
| Demo reports | none (no mechanism exists) | — |

### 1.1 Reading the baseline honestly

- **Two unique page visitors in 14 days is a very small number.** At this volume a single person's
  return visit moves the rate by 50 percent. No experiment on page views can reach significance (see
  the low-traffic rules in [09](09-experiments-backlog.md)).
- **Clones (15 unique) are far more than page visitors (2 unique).** Clone counts are not people. They are
  probably dominated by automated checkouts (CI runs, mirrors, crawlers). ⚠️ Whether GitHub counts
  Actions checkouts as clones is **not verified**. Treat clone counts as an upper bound on interest, not
  as a measure of learners.
- **Zero stars, forks and discussions** means nobody has yet taken a public action that would indicate
  the repo is useful to them. That is consistent with the low traffic. It is not evidence of a bad product,
  because the repo is six months old and has one release.
- **There is no retention data.** GitHub's traffic endpoints give unique counts per window, not returning
  individuals. Retention in the sense of the growth skills cannot be measured here at all. The plan treats
  "establish a retention proxy" as work to do, not as a number.

---

## 2. North star

### 2.1 Proposed north star

> **Independent runs of the saga that reach a terminal state** (CONFIRMED or CANCELLED), per week.

"Independent" means run by someone other than the maintainer and CI.

Why this, and not the alternatives:

| Candidate | Reflects value? | Hard to game? | Verdict |
|---|---|---|---|
| Stars | Weak: a star is a bookmark | **No**: purchasable, and against GitHub policy (S27) | Reject as north star; track as a lagging signal |
| Page views | Weak: curiosity | Medium: bots | Track as awareness |
| Clones | Weak: includes automated checkouts | Medium | Track as an upper bound |
| Container pulls | Medium: an intent to run | Medium: CI pulls inflate it | Counter-metric and proxy |
| Demo reports (opt-in, reaches terminal state) | **Strong**: the saga ran | Medium: small n, self-reported | **Use** |
| External references (talks, posts, forks with changes, issues from outsiders) | Strong: the repo is used as a reference | Hard: needs judgement | Track as the "reference" measure |

**Gaming test (from north-star-and-metrics).** Ask: "how would you triple this number without helping a single
learner?" For demo reports: the answer is "ask CI to post reports", which is why reports are only accepted
from the opt-in template and CI runs are excluded. For stars: the answer is "buy them", which is a policy
violation, so the metric is not used as the north star at all.

### 2.2 How it is measured

- **Demo reports:** an issue template (`demo-report`, a proposal) asking for: OS and Docker version, the
  saga outcome (CONFIRMED, CANCELLED, or stuck), minutes from `make up` to the outcome, and an optional
  free-text blocker. No personal data required. Public, opt-in.
- **Counter-metric:** unique report authors in the window (must be at least 60 percent of reports).
- **Proxy:** container pulls per week, once checked (⚠️).

Full method and limits: [10](10-measurement-and-analytics.md).

---

## 3. KPI tree

```mermaid
flowchart TD
    NS["North star<br/>independent runs reaching a terminal state / week"]
    NS --> A["Awareness<br/>unique page visitors / 14 d<br/>referrers"]
    NS --> T["Trial<br/>unique clones / 14 d<br/>container pulls (proxy)"]
    NS --> AC["Activation<br/>share of runs reaching CONFIRMED or CANCELLED<br/>minutes from make up to outcome"]
    NS --> R["Return<br/>repeat reporters<br/>clones per release"]
    NS --> RF["Reference<br/>external links, forks with changes,<br/>talks, outside issues and PRs"]
    A --> A1["Owner: content lead<br/>(maintainer)"]
    T --> T1["Owner: README and topics"]
    AC --> AC1["Owner: demo and setup<br/>(the largest gap)"]
    R --> R1["Owner: release notes"]
    RF --> RF1["Owner: contributor path"]
```

Each leaf needs an owner (the maintainer, for now) and a definition. Keep it to two or three levels, as the
skill recommends. Owners become separate people only if the project gets contributors.

---

## 4. AARRR

| Stage | Question | Metric (definition) | Source | Baseline | Target (hypothesis, day 90) |
|---|---|---|---|---|---|
| **Acquisition** | How do people find it? | Unique page visitors per 14 days; referrer domains | GitHub traffic API | 2 unique; 1 referrer (`github.com`) | ≥ 40 unique per 14 days ⚠️ assumption, to recalibrate after 4 weeks of baseline |
| **Activation** | Do they reach a running saga? | Demo reports reaching a terminal state ÷ demo reports; median minutes to outcome | Opt-in demo reports | Not measured | ≥ 80 percent of reports reach a terminal state ⚠️; median ≤ 20 minutes ⚠️; both need n ≥ 10 to mean anything |
| **Retention** | Do they come back? | Repeat report authors; clones per release (proxy) | Reports; GitHub clones; releases | Not measured | At least 2 repeat authors ⚠️ (indicates use across a second run or version) |
| **Referral** | Do they bring others? | Forks with changes; external references (talks, posts, links); outside issues and discussions | GitHub; search; the maintainer's own log | 0 forks; no discussions enabled | 5 forks; 5 outside issues or discussions ⚠️ |
| **Revenue** | Is value captured? | **Not applicable.** No monetisation is planned, and the plan does not add one | — | — | — |

The revenue row is marked not applicable on purpose. The skills' growth loops assume a business. This
project has no revenue model, and the plan does not invent one to fill the row. If the maintainer later
wants sponsorship or consulting, that is a separate decision with its own disclosure rules (see
[11](11-legal-and-ethics.md)).

---

## 5. Leading and lagging indicators

| Lagging (outcome) | Leading (moves first) | Validation status |
|---|---|---|
| Stars | Page visitors and referrers in the same week | Not validated; plan to check the correlation after 90 days (too few stars to test now) |
| Demo reports reaching a terminal state | Share of `make up` runs that reach "all services up" in the setup log | Not measured; needs a reporter-provided field |
| External references | Discussions or issues asked by outsiders | Not validated; low volume |

The skill is explicit: an unvalidated leading indicator will be optimised because it is on the dashboard.
None of the leading indicators above should be used as a target until they are checked.

---

## 6. Benchmarks

No benchmark applies here with any confidence. Public numbers for repository stars or traffic depend on
the audience, the category and the age of the project, and I did not find a source for this category that
I would stand behind. The baseline in §1 is the benchmark: the plan compares the repository with itself.

---

## 7. Dashboard discipline

- **One decision dashboard**: a markdown table in the repository owner's notes, updated weekly from the
  API, with the north star, the four AARRR rows, and the guardrails from [09](09-experiments-backlog.md).
  No tool is needed.
- **Definitions written once**, in this file. "Terminal state" means CONFIRMED or CANCELLED as reported by
  the demo script's own output, and nothing else.
- **Show the window** with every number. A 14-day number with no date is misleading.
- **Guardrails** on the same page: e2e pass rate on `main`; open issues labelled `docs-mismatch`; time spent
  by the maintainer per week (a guardrail on the owner, not on the repo).

---

## 8. What this file does not measure

- Who the readers are, beyond what they choose to tell us. The plan does not profile readers.
- Learning outcomes. A reader who runs the saga and leaves is a success on this measure; whether they
  learned something is a question for interviews (see [04](04-positioning-and-audiences.md) §3.1).
- Anything that would require tracking code on a page or in the demo. That is excluded by design (see
  [10](10-measurement-and-analytics.md) and [11](11-legal-and-ethics.md)).
