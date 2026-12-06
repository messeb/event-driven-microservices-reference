# 13 — Risks and kill criteria

The risks to the plan, the early warning for each, and the conditions under which a channel, an experiment or the
whole plan is stopped. Kill criteria are written now, before data arrives, so they are not argued afterwards.

Part of the [growth plan](README.md). Gates and dates are in [12](12-roadmap-90-days.md). Legal lines are in
[11](11-legal-and-ethics.md).

---

## 1. Risk register

Likelihood and impact are my judgement on a 1 to 5 scale (the scale is not calibrated against outcomes).

| ID | Risk | L | I | Early warning | Mitigation | Owner |
|---|---|---|---|---|---|---|
| R1 | **A reader finds a correctness bug before it is fixed**, and posts about it (F1, F2, F3, F4) | 4 | 4 | Issues or posts describing a lost or stuck ride | Fix E01 before any promotion; publish the known-gaps page so the bug is already documented | Maintainer |
| R2 | **The fix changes behaviour** and breaks the demo (E01) | 3 | 4 | e2e red on `main`; `make demo` output changes | Failing tests first (P2); e2e on a clean stack; merge only when green | Maintainer |
| R3 | **The promotion outruns the demo**: readers arrive and the demo fails for them | 3 | 5 | Demo reports with "did not start" or stuck outcomes above 20 percent | Gate B before E08; E04 measurement first | Maintainer |
| R4 | **Overclaiming** in the README or an article | 3 | 4 | A claim without a file or log behind it | Claims checklist in [07](07-content-and-seo.md) §8 and [04](04-positioning-and-audiences.md) §2.3 | Maintainer |
| R5 | **Dependency drift**: the Kafka image, Spring Boot or the Confluent components change behaviour or licence | 3 | 3 | Dependabot PRs red; upstream announcements | Dated upgrade PR with e2e; licence note re-checked at each release | Maintainer |
| R6 | **Licence misunderstanding** (Confluent Community License) | 2 | 3 | Questions in issues about commercial use | Keep ADR-002 note; the summary is not legal advice; link the primary licence text | Maintainer |
| R7 | **Stale content**: OpenTelemetry messaging conventions are in Development (S19), and versions in articles age | 4 | 2 | Attribute names change; version pins moved | Date every article; state the pinned versions; update or retire within the year | Maintainer |
| R8 | **Community rule violation** by a post or submission | 2 | 4 | Moderator message; removal | Venue check before each post ([08](08-community-and-channels.md) §4); remove within one working day | Maintainer |
| R9 | **Negative reception** to Show HN or a talk (criticism of the design, of the demo or of the claims) | 4 | 3 | Comments on the post; issues | Known-gaps page answers most of it; respond with facts; do not argue with tone | Maintainer |
| R10 | **Maintainer capacity**: the 5 hours per week assumption is too high | 4 | 4 | Two consecutive weeks of the daily habit missed; snapshot missed twice | Gate reviews re-set the hours; the plan shrinks to measurement and the fix | Maintainer |
| R11 | **Single-person dependency**: the plan stops when one person is unavailable | 3 | 4 | No activity for three weeks | Decision log so anyone can pick it up; the contributor path (E09) | Maintainer |
| R12 | **Demo reports are biased** (only the enthusiastic report) | 4 | 2 | Reports cluster on one OS or one good outcome | Report bias stated; the five-second and interview data are used as the second source | Maintainer |
| R13 | **Conflict of interest** (an employer or vendor relationship not disclosed) | 2 | 5 | A reader asks | Disclose on the first slide and in the README; if a relationship exists, state it before publication | Maintainer |
| R14 | **A vendor or framework ships a demo** that overlaps with the repo's positioning | 3 | 2 | New sample repository from a vendor | Differentiate on failure modes and known gaps, not on existence | Maintainer |
| R15 | **Measurement becomes surveillance** under pressure to get better numbers | 2 | 5 | A proposal to add a script, a pixel or a cookie | The principles in [10](10-measurement-and-analytics.md) §1 are the rule; any change goes to the red tier in [11](11-legal-and-ethics.md) §5 | Maintainer |
| R16 | **Platform change** (GitHub traffic API, Discussions, topics) | 2 | 3 | Endpoint deprecation notice; missing fields | Snapshot stores the raw figures; the plan survives a missing source | Maintainer |
| R17 | **The constraint is misread**: activation is worse than acquisition and the plan keeps promoting | 3 | 4 | E04 median above 20 minutes with fewer than 80 percent terminal runs | Gate A and Gate B rules in [12](12-roadmap-90-days.md) §3 | Maintainer |

---

## 2. Kill criteria for experiments and channels

Each kill criterion is written as a condition on a number that is already defined. Where a number is too small
to judge, the rule says so, and the default is to keep the cheap work and stop the expensive one.

| Item | Kill when | Kill means | Notes |
|---|---|---|---|
| **E03** first screen | Fails the five-second test twice, after one revision | Keep the known-gaps page; drop the revised screen; keep the old one with the gap list linked | — |
| **E04** time to CONFIRMED | Not run in four weeks because volunteers did not respond | Stop the activation track until recruitment is tried through a different waterhole | Recruitment failure is a finding, not a reason to try harder with spam |
| **E05** devcontainer | Success rate lower than local runs, or the hosted cost cannot be confirmed | Remove the configuration; keep the documentation | Cost check is a hard gate |
| **E06** AsyncAPI in CI | Generation diverges from the Avro source twice in a month | Stop generation; keep a hand-checked document with a stated date | — |
| **E07** payment-race article | No reproduction on a clean run after two attempts | Do not publish a claim; publish the reproduction attempts as a log, labelled inconclusive | Never publish an unreproduced failure as fact |
| **E08** Show HN | Gate conditions not met at Gate B | Do not post in this plan period | Also kill after one post: no second post in 90 days |
| **E09** good-first-issues | No external pull request after 60 days | Change the channel for the issues, not the issues; retest once | Test once more before dropping |
| **E10** Discussions | Zero non-maintainer posts after 30 days and the maintainer cannot keep the response target | Disable Discussions and point to issues | Respond to the stated target or disable: no silent backlog |
| **E11** talk proposal | Rejected once | Turn the outline into the article (E07 format) | — |
| **E12** awesome lists | A list removes the entry or asks for removal | Remove within one working day; do not argue | Any listing that breaks its rules is removed |
| **Any channel** | Any platform or community warns that the activity breaches its rules | Stop that activity at once | Non-negotiable |

### 2.1 Kill rule for the whole promotion track

Stop all promotion (E08, E11, E12, social posts) if **any two** of the following hold at Gate C:

1. The snapshot shows fewer than five unique page visitors per 14-day window in the last four weeks, and no
   referrer outside `github.com`.
2. Demo reports show fewer than 80 percent of runs reaching a terminal state, across at least ten reports.
3. A reader has reported a correctness problem that the known-gaps page does not cover.
4. The maintainer's logged time is under half of the hours planned, for four consecutive weeks.

When promotion stops, the maintenance work, the correctness fixes and the contributor path continue. Promotion
returns only when one of the four conditions reverses.

### 2.2 Kill rule for the whole plan

Pause the plan (do not delete it) if, at Gate C:

- the two prerequisites (E01, E02) are not complete, because the measurement and correctness work are the
  plan's foundation, or
- the maintainer has decided the repository's purpose has changed.

---

## 3. Gate C options (decided on Monday 1 March 2027)

| Option | When to choose it | What it changes |
|---|---|---|
| **Continue** | Demo reports reach terminal states at 80 percent or more; visitors rise from the baseline; at least one external action (fork, PR, discussion, talk) | Keep the content series; scale the contributor path; consider the structural bet (orchestrated variant) |
| **Change** | Measurement shows the constraint has moved (for example, activation fails on most runs) | Re-run the bottom-up check in [06](06-funnel-and-growth-loops.md); reorder the backlog; move E05 up |
| **Pause** | The kill rule in §2.1 holds, or capacity has fallen below the plan's assumption | Keep the snapshot running at low effort; stop the promotion track |
| **Stop** | The purpose has changed, or the maintenance cost exceeds the value to readers | Archive the growth track; keep the repository's licence and the notice that it is no longer actively promoted |

The decision is written in the decision log with the numbers that drove it. A decision without its numbers is
returned for revision.

---

## 4. Signals to watch every week

| Signal | Normal | Warning | Action |
|---|---|---|---|
| CI on `main` | Green | Red for more than one day | Fix before any other work |
| e2e on a clean stack | Passes | Fails once | Investigate the same day |
| Demo reports | Arriving slowly | One report describing a correctness problem | Check the code path; add to known gaps if confirmed |
| Traffic | Noisy | Referrer from an unexpected domain | Check the domain's rules before any reply |
| Maintainer hours | Within plan | Two weeks under half | Re-plan at the next gate, not in the middle of a sprint |
| Dependabot | Merged in batches | Security alert open for more than a week | Prioritise |

---

## 5. What this file deliberately does not include

- A probability that the plan succeeds. The inputs are too weak for a number, and a number would be read as
  more precise than it is.
- A list of competitors' likely moves. Not researched in this review.
- Any risk that depends on a claim I could not verify. Those are listed in [sources.md](sources.md) under
  "not verified", and the plan does not rely on them.
