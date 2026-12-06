# 12 — 90-day roadmap

The plan in order: measurement first, one quick win, then the constraint (discovery and activation), with three
gates that decide whether to continue, change or pause. Instrumentation comes before any promotion.

Part of the [growth plan](README.md). Experiments are defined in [09](09-experiments-backlog.md); risks and
kill rules in [13](13-risks-and-kill-criteria.md).

**Assumptions to confirm before day 1:**

- ⚠️ Maintainer time: **5 hours per week** (assumption; the real figure changes every gate).
- ⚠️ The first 90 days start **Monday 2026-12-07** and span the year-end holiday period. Gate A is set after the
  holiday on purpose, so that the baseline is not judged on holiday weeks.
- ⚠️ No budget. No paid tools. Only free GitHub features and the maintainer's own time.

---

## 1. Timeline

```mermaid
gantt
    title ride-saga growth plan, 90 days (assumed start 2026-12-07)
    dateFormat  YYYY-MM-DD
    axisFormat  %b %d
    section Measure
    E02 weekly snapshot and report template   :a1, 2026-12-07, 28d
    section Quick win
    E03 honest first screen and known gaps    :q1, 2026-12-07, 7d
    E10 Discussions and E12 topics            :q2, 2026-12-08, 5d
    section Fix
    E01 publish after commit and tests        :f1, 2026-12-14, 21d
    section Activation
    E04 round 1 volunteer runs                :b1, 2026-12-21, 14d
    E04 round 2 and E05 decision              :b2, 2027-01-18, 14d
    section Content and contributors
    E07 payment race reproduction and article :c1, 2027-01-04, 21d
    E09 scoped issues and contributor path    :c2, 2027-01-04, 14d
    E06 AsyncAPI generated in CI              :c3, 2027-01-11, 21d
    section Discovery probes
    Venue and waterhole checks                :d1, 2026-12-14, 14d
    Customer interviews (8 per segment)       :d2, 2026-12-21, 28d
    E08 Show HN (gated)                       :d3, 2027-02-01, 3d
    E11 one talk proposal                     :d4, 2027-02-01, 14d
    section Gates
    Gate A                                    :milestone, g1, 2027-01-04, 0d
    Gate B                                    :milestone, g2, 2027-01-25, 0d
    Gate C                                    :milestone, g3, 2027-03-01, 0d
```

The Gantt chart shows windows, not commitments. Where a window and a gate conflict, the gate wins.

---

## 2. Week by week

| Week | Dates (2026–27) | Work | Output | Experiments |
|---|---|---|---|---|
| 1 | Dec 7–13 | Write the decision log. Start the weekly snapshot (E02). Publish the honest first screen and the known-gaps page. Enable Discussions. Add the topics the repo demonstrates. | Snapshot 1; README changes; Discussions live | E02, E03 (quick win), E10, E12 (topics only) |
| 2 | Dec 14–20 | Start the F1 and F2 fix with the failing tests first (P2). Check venues and lists (rules read and recorded). Competitive scan from public sources. | Failing tests committed; venue notes; scan notes | E01 start; venue checks |
| 3 | Dec 21–27 | Keep E01 going (small steps). Begin the first customer interviews. Round 1 of E04: recruit volunteers, send the runbook. Holiday: keep the daily habit at 15 minutes. | Interview notes; volunteer list | E04 round 1 starts; interviews |
| 4 | Dec 28–Jan 3 | Light week. Snapshot 4. Collect the round 1 reports as they arrive. Do not start new work. | Snapshot 4 complete | E02 complete |
| 5 | Jan 4–10 | **Gate A** on Monday. Then: E01 merged if the tests prove it. Start E07 reproduction (needs E01). Start E09 scoped issues. | Gate A decision; E01 merged | E07 start; E09 start |
| 6 | Jan 11–17 | Write the payment-race walkthrough. Start E06 (AsyncAPI in CI). Interviews continue. | Draft article with reproduction log | E07 draft; E06 start |
| 7 | Jan 18–24 | Round 2 of E04 (with the preflight check). Decide E05 from the round 1 and round 2 numbers. Publish E07 if the reproduction log is clean. | Round 2 numbers; E05 decision; article live | E04 round 2; E07 publish |
| 8 | Jan 25–31 | **Gate B** on Monday. Check the E08 gates. Continue E06 and E09. | Gate B decision | E06 continues; E09 review |
| 9 | Feb 1–7 | If gates pass: one Show HN post (E08) on a weekday, with the observation window set. Submit the talk proposal (E11). | E08 posted; E11 submitted | E08; E11 |
| 10 | Feb 8–14 | Observe E08 for 72 hours; answer questions honestly. Follow up on E07 referrals. | E08 readout | E08 readout |
| 11 | Feb 15–21 | Write the second walkthrough (retries and DLT in code, with the existing `demo-poison`). Review the scoped issues and the review turnaround. | Draft article 2 | E09 readout |
| 12 | Feb 22–28 | Prepare the Gate C review. Re-score the channel table ([08](08-community-and-channels.md) §1) and the backlog. | Gate C pack | All readouts |
| Gate C | Mon Mar 1, 2027 (start of week 13) | Decide: continue, change, or pause ([13](13-risks-and-kill-criteria.md) §3) | Decision log updated | — |

Day 1 is Monday 7 December 2026. Day 90 is Saturday 6 March 2027, so Gate C sits on the first working day after
the window closes. Friday 5 March is the last working day for any new work.

---

## 3. The three gates

| Gate | When | Passes if | If it fails |
|---|---|---|---|
| **A — measurement** | Start of week 5 (decided Monday Jan 4, on the data of weeks 1 to 4) | Four snapshots exist; E01's tests are written and show the bug; the round 1 median and success rate are known, or the reason they are not is recorded | Fix the process, not the promotion. Do not start E07 or E08 |
| **B — credibility** | Start of week 8 (decided Monday Jan 25, on the data of weeks 1 to 7) | E01 merged with green e2e; first screen passed the five-second test (E03); round 2 of E04 recorded; E05 decided | Hold E08 and E11. Continue only the fixes and the content that does not depend on the fixes |
| **C — direction** | Start of week 13 (decided Monday Mar 1, on the data of weeks 1 to 12) | Targets in [05](05-north-star-and-metrics.md) §4 reviewed against actuals; channel table re-scored; known risks reviewed | Pause the promotion channels, keep the maintenance and the contributor path, and reopen the plan in a quarter |

Gate E08 (Show HN) has its own three conditions, from [09](09-experiments-backlog.md) E08: E01 done, E03 done,
and the median time to CONFIRMED under 20 minutes. All three must hold at Gate B. If the median is over 20
minutes, E08 waits for E05 to show improvement.

---

## 4. Daily and weekly rhythm

Following the starting-and-momentum skill: small, scheduled, survivable.

| Rhythm | What | Length |
|---|---|---|
| **Daily** | One content or repository step (for example one paragraph of an article, one test) | 15 to 20 minutes |
| **Daily** | One "just until" goal per coding session: "just until the failing test runs" | — |
| **Coding sessions** | The 60-minute pact: full effort for an hour, then stop without guilt; the stop is honoured | 60 minutes |
| **Weekly, Monday** | Snapshot (E02), reading of new reports, decision log entry | 45 to 60 minutes |
| **Weekly, Friday** | Write the one-line learning for the week, even if nothing shipped | 10 minutes |
| **Each experiment** | The write-up is booked when the experiment starts, not when the result arrives | Calendar entry on day 1 |

**Head start.** Before week 1 starts (Sunday Dec 6 or the first half hour of Monday Dec 7), do one easy
task: copy the proposed first screen into a draft file. The formal start then begins with a step already taken.

**Weak first version.** Article 1 starts as a bullet list of the steps and outputs, not as a finished
draft. The first version is allowed to be ugly; the second version is where the quality work happens.

**Action plan example (weeks 1 and 2, times to be set by the maintainer):**

| Date | Time | Task | Done |
|---|---|---|---|
| Mon Dec 7 | 09:00–09:30 | Write the decision log (five decisions from [README](README.md)) | |
| Mon Dec 7 | 09:30–10:00 | Copy the first-screen draft into a file | |
| Mon Dec 7 | 17:00–18:00 | Post the first-screen change and the known-gaps page (E03) | |
| Tue Dec 8 | 17:00–17:20 | Enable Discussions; write the welcome post (E10) | |
| Wed Dec 9 | 17:00–18:00 | Choose and apply the topics (E12, step 1) | |
| Mon Dec 14 | 09:00–10:00 | Write the failing tests for publish ordering (E01) | |

Two-thirds of the plan is booked; one-third is left for interruptions, as the skill recommends. These times
are placeholders; the maintainer sets them.

---

## 5. Decisions the maintainer must take before day 1

| # | Decision | Default in this plan | Why it matters |
|---|---|---|---|
| D-1 | Is the north star acceptable (demo reports reaching a terminal state)? | Yes | It defines what gets measured |
| D-2 | Is the honest first-line wording acceptable (removing "production-grade")? | Yes | It changes the README's headline |
| D-3 | Are E01 and E02 approved as the first two items? | Yes | They block everything else |
| D-4 | Is a public demo-report template acceptable (readers' handles are public)? | Yes, with a warning | Without it there is no activation data |
| D-5 | Is one Show HN post acceptable, gated? | Yes, gated | It is the one hack in the plan |
| D-6 | Hours per week: 5 hours assumed | Confirm | Every date moves with this figure |
| D-7 | Which of the venues in [08](08-community-and-channels.md) is the maintainer willing to join? | None chosen | Checks must be done per venue |

---

## 6. What the 90 days will not do

- No orchestrator variant (structural bet, deferred).
- No new services, no new event types, no schema changes except the fixes in F1 and F2 (which do not change
  schemas).
- No paid anything.
- No hosted demo environment unless E05 passes its cost check.
- No email list.
- No claim about rank, popularity or "best-known" status.

## 7. Output at day 90

At Gate C the maintainer has: the measurement table for 13 weeks; the fixed publishing path; two or three
articles with reproduction logs; a contributor path with scoped issues; a measured time to CONFIRMED with
n; a decision log; and an updated plan. None of those requires traffic to exist. They are what make traffic
useful when it arrives.
