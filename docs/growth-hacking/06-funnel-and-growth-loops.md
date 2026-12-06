# 06 — Funnel, constraint and growth loops

Finds the stage that limits growth, using the bottom-up order from the growth audit method (product-market
fit, retention, activation, revenue, acquisition, referral), then describes the loops that could compound.

Part of the [growth plan](README.md). Numbers are from [05](05-north-star-and-metrics.md).

---

## 1. The constraint, stated

> **The constraint is discovery (acquisition): almost nobody arrives, and the stages after arrival cannot yet
> be measured.** The first measurable failure is at the top of the funnel. The stages below it are unknown,
> not passing, and the plan's first work is to measure them, not to push more traffic in.

The number that proves it: **2 unique visitors and 1 referrer in the last 14 days** (GitHub traffic API,
2026-12-06). Zero stars, zero forks, and no discussions.

---

## 2. Bottom-up check

The method stops at the first failing stage, because effort above a failing stage is largely wasted. Here
no stage can be shown to fail below acquisition, because nothing is measured. So the check records what is
known at each stage.

| Order | Stage | What would show failure | What we have | Verdict |
|---|---|---|---|---|
| 1 | **Product-market fit** | Repeat use decays to zero; nobody recommends it | No repeat-use data; no disappointment survey; zero forks | **Unknown.** Cannot test with the current data. |
| 2 | **Retention** | Returning users fall away; churn is concentrated at one stage | GitHub gives unique counts per window, not returning individuals. It reports 15 unique clones in 14 days, but clone counts are not people | **Unknown.** The first measurement is a proxy (demo reports with a repeat-author count). |
| 3 | **Activation** | Few reach the value moment; long time to value | 12 Docker images in `docker-compose.yml` (counted); the setup time is not measured; no demo reports | **Unknown, with a structural risk.** Twelve containers is a heavy first step by design. |
| 4 | **Revenue** | Users active but not converting; unit economics negative | No revenue model; not applicable | **Not applicable.** |
| 5 | **Acquisition** | Everything downstream works; volume is the limit | 2 unique page visitors and 1 referrer in 14 days | **Fails on the numbers we have.** This is the first measurable limit. |
| 6 | **Referral** | No compounding mechanism; no outside contributors | 0 forks, 0 outside discussions, discussions disabled | **Absent**, but meaningless until acquisition exists. |

### 2.1 Why acquisition is the constraint and not activation

Activation is the largest risk once people arrive: a 12-container compose stack, and a `make up` that
builds jars first (`Makefile`: `./gradlew bootJar` then `docker compose up`). Activation is the stage most
likely to fail for the people who do arrive. But the rule is to name the constraint with a number, and the
only number that exists is at acquisition. Activation is therefore ranked second, and the plan measures it
in the first four weeks (E04 in [09](09-experiments-backlog.md)). If the measurement shows that most runs
fail, activation moves to first place and acquisition work pauses.

### 2.2 What this verdict does not say

- It does not say the product fails. There is no evidence either way about fit.
- It does not recommend paid acquisition. There is no conversion event that would pay back spend, and no
  retention number to justify it. The skills are explicit: do not scale acquisition before retention is
  known.
- It does not say the repo needs more features first. The one ordering rule that matters is: fix the
  correctness gaps (F1, F2 in [03](03-demo-improvement-backlog.md)) before promoting it, because promotion
  brings readers who read the code.

---

## 3. Funnel as it is

```mermaid
flowchart LR
    S["Saw a link<br/><i>unknown; 1 referrer</i>"] --> V["Viewed the repo<br/><i>2 unique / 14 d</i>"]
    V --> C["Cloned or pulled<br/><i>15 unique clones / 14 d<br/>(upper bound, not people)</i>"]
    C --> R["Ran make up<br/><i>not measured</i>"]
    R --> O["Reached CONFIRMED or CANCELLED<br/><i>not measured</i>"]
    O --> P["Reported the result or read a second doc<br/><i>0 demo reports</i>"]
    P --> F["Star, fork, discussion, issue or PR<br/><i>0 stars, 0 forks</i>"]
    F -.-> S
```

The dashed edge is the loop the plan wants: a reader who forks or talks about the repo becomes a new source
of arrivals. Right now that edge carries no traffic.

---

## 4. Growth loops

The skills define a loop as an output that becomes the next input. Four candidate loops, with the honest
status of each.

### Loop A — Content loop (primary)

```text
publish a failure-mode walkthrough  →  search or community shares bring readers
  →  some clone and run the demo  →  some write a post, an issue, or a fork
  →  the post links back  →  more readers
```

- **Cycle time (assumption):** 3 to 6 weeks, because a post needs time to be found.
- **Amplification:** unknown. The skill warns that a loop built on one channel is a single point of
  failure, so Loop A is paired with Loop B and the talk channel.
- **Weakest arrow now:** "publish" (none yet) and "readers" (2 per 14 days).

### Loop B — Contributor loop

```text
scoped good-first-issues  →  a contributor opens a PR  →  the PR is merged and credited
  →  the contributor shares it  →  more contributors see the path
```

- **Cycle time (assumption):** 2 to 4 weeks per turn.
- **Requirements:** scoped issues (E09), a CONTRIBUTING path that works, quick review. Review speed is the
  binding constraint, and it is the maintainer's time. Set a review target and keep it.
- **Weakest arrow now:** no scoped issues exist yet (the issues list contains pull requests and dependency
  bot updates; the scoped list must be created).

### Loop C — Talk loop

```text
a talk built on the demo  →  recording and slides  →  people run the repo to follow along
  →  they report results or ask questions  →  the next talk is easier to get
```

- **Cycle time (assumption):** months; one talk per cycle at most.
- **Requirement:** the demo must run on a clean machine in the time the talk allows.
- **Weakest arrow now:** the setup time (unmeasured).

### Loop D — Reference loop (hypothesis, weak)

```text
the README lists "used by" or "built with" examples  →  a team sees a peer using it
  →  it adopts a pattern and links back
```

- **Status:** a hypothesis. It only works once there are users, so it is last in the sequence.
- **Rule:** the list is opt-in and includes only verified uses. Never list an entry the owner has not
  confirmed.

### k-factor

The skills use k (invites per user times conversion of invites) for viral loops. Here the k-factor is
**not estimable**: there are no invites, and the sharing loops are content-based. The skill's rule applies:
do not report a number that is not measured, and do not call any loop "viral".

---

## 5. Levers and hacks

The skills distinguish a hack (short-lived, non-obvious, measurable) from a lever (structural, compounding).

| Item | Type | Why | Decay |
|---|---|---|---|
| Honest first screen and known-gaps page | **Lever** | Changes what every visitor reads, forever | Slow; needs upkeep |
| Shorter path to CONFIRMED (measured, then lighter option) | **Lever** | Improves every arrival's chance of success | Slow |
| A library of reproducible failure modes | **Lever** | Each one is a content asset and a teaching asset | Slow; compounds with each new one |
| Clean contributor path | **Lever** | Creates people who maintain the asset | Medium |
| Show HN launch, once, when ready | **Hack** | One spike; useful only if the demo runs for strangers | Fast decay |
| Awesome-list submissions | **Hack** with a lasting listing | Passive referrals; check each list's rules first | Medium |
| GitHub topics | **Lever** (small) | Discovery in GitHub search | Slow |
| Stars from anyone other than readers | **Prohibited** | GitHub policy (S27) | Not a strategy |

Rule from the fundamentals skill: "hacks buy time; loops build businesses." The plan uses hacks only
where a loop already has something to hold.

---

## 6. Retention, restated for a reference repo

For a reference repo, "retention" means returning learners and returning contributors:

- **Return to a second release:** readers who ran v0.1.0 and come back for a later version. Measured by
  repeat demo-report authors, once reports exist.
- **Return to the content:** readers who come back for the next walkthrough. Measured by the content
  series' return visits, which needs the analytics stance in [10](10-measurement-and-analytics.md) and
  therefore a decision (no client-side tracking means no return-visit data).
- **Contributor return:** a second PR from the same person. Measured from the repository directly.

The honest position: retention cannot be measured precisely without identity. The plan accepts that and
measures contributor return (which GitHub shows) and demo-report repeats (which are opt-in) instead.

---

## 7. What would change this verdict

| If we learn | Then the constraint becomes |
|---|---|
| Most demo reports stop before CONFIRMED | **Activation** (setup), and acquisition work pauses |
| Reports show CONFIRMED but readers never return | **Retention**, and the content plan changes to follow-up material |
| Traffic rises, but forks and discussions stay at zero | **Referral** (no reason to act), and the contributor path moves up |
| Traffic and reports are both healthy | Acquisition stays the constraint at a higher level; scale the content loop |
