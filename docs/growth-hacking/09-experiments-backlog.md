# 09 — Experiments backlog

Twelve candidates, each scored with the same model, each written as change, metric, population and duration,
with a pre-registered decision rule. Two of them (E01, E02) are prerequisites rather than growth experiments;
they are scored anyway so the ordering is transparent.

Part of the [growth plan](README.md). Sequenced in [12](12-roadmap-90-days.md). Stop and kill rules are in
[13](13-risks-and-kill-criteria.md).

---

## 1. Scoring model

**One model: ICE.** `Score = (Impact + Confidence + Ease) / 3`, each 1 to 10, using the calibration anchors
from the experiment-prioritization skill.

- **Why not RICE.** RICE multiplies by reach. Reach here is about two unique visitors in 14 days. Any reach
  estimate would be my invention, and the product would be dominated by it. ICE avoids that.
- **Minimum impact threshold.** Ideas with Impact below 4 do not enter the ranking (skill §2).
- **Impact is an expected direction, not a measured size.** With this traffic no lift can be measured,
  so Impact is scored against the anchors as a judgement of how much the change would matter if it worked.
- **Confidence is evidence-based.** Most candidates score 4 to 6, which is honest: the repo has no direct
  evidence for any of them yet.
- **Ease includes review time** and the maintainer's time, not only the build.

| Anchor | Impact meaning here | Confidence meaning here |
|---|---|---|
| 9–10 | Would change the north star by more than 10 percent | We ran this before, and it worked on this repo |
| 7–8 | Would move a primary AARRR metric by more than 5 percent | Strong evidence from our data or from readers |
| 4–6 | Would move a secondary metric measurably | Worked for a comparable project in a comparable setting |
| 1–3 | Local improvement only | Plausible reasoning, no evidence |

---

## 2. Ranking

| Rank | ID | Candidate | Type | I | C | E | ICE | Gate or dependency |
|---|---|---|---|---|---|---|---|---|
| 1 | E02 | Weekly baseline snapshot and a demo-report template | Prerequisite (measurement) | 6 | 8 | 8 | **7.3** | None |
| 2 | E01 | Publish after commit, await sends, correct ADR-005 | Prerequisite (correctness) | 7 | 8 | 6 | **7.0** | Tests written first (P2) |
| 3 | E03 | Honest first screen and a known-gaps page | Quick win | 5 | 6 | 9 | **6.7** | None; the known gaps list is written in the same change |
| 4 | E04 | Time-to-CONFIRMED measurement with volunteers | Activation experiment | 7 | 6 | 7 | **6.7** | E02 (report template) |
| 5 | E10 | Enable Discussions with three categories | Referral and retention | 5 | 6 | 9 | **6.7** | None |
| 6 | E09 | Five scoped good-first-issues and a contributor path | Contributor loop | 5 | 6 | 8 | **6.3** | E03 (CONTRIBUTING update) |
| 7 | E12 | Remaining topics and awesome-list submissions, after checks | Discovery | 4 | 6 | 9 | **6.3** | Venue checks (see [08](08-community-and-channels.md) §4) |
| 8 | E08 | One Show HN post | Discovery (hack, one-shot) | 6 | 4 | 8 | **6.0** | **Gated**: E01 done, E03 done, E04 median under 20 minutes |
| 9 | E07 | Failure-mode walkthrough: payment race (`demo-race`) | Content | 7 | 5 | 5 | **5.7** | E01, and the race reproduced (P5) |
| 10 | E05 | Lighter onboarding path (devcontainer or Codespaces) | Activation | 7 | 4 | 5 | **5.3** | E04 results; cost check (see card) |
| 11 | E06 | AsyncAPI document generated from Avro in CI | Discovery and documentation | 5 | 6 | 5 | **5.3** | None |
| 12 | E11 | One talk proposal | Discovery (speaking) | 6 | 4 | 4 | **4.7** | A talk outline and a rehearsed demo |

Ranking is by score, with two overrides stated openly: E08 is gated, so it waits even though its score is
high; E07 ranks ninth on score but is scheduled early because it needs E01 and produces the content hook
for the rest of the series.

**Structural bet, not ranked.** An orchestrated variant of the saga, for the comparison page in
[07](07-content-and-seo.md) §3. Impact 6, Confidence 3, Ease 2, ICE 3.7. It would consume most of the
90-day capacity. Rejected for this period; reconsider at Gate C.

**Rejected outright.** Paid advertising, purchased stars or followers, engagement pods, fake testimonials,
and any tactic that uses the repo's name in ways it has not been used in practice. These are not in the
scoring; they fail the operating rules before scoring.

---

## 3. Experiment cards

A card for each of the twelve candidates. Each card has a pre-registered decision rule. Not all twelve run in
the 90 days: E08 and E11 are gated or capacity-limited, and [12](12-roadmap-90-days.md) sets the order. None
of them can reach statistical significance at current traffic; each uses the qualitative or directional
method the experiment-design skill recommends for low traffic, and says so.

### E02 — Weekly baseline snapshot and demo-report template (prerequisite)

- **Change:** record the GitHub traffic, stars, forks, discussions and topics every Monday in a dated table
  in `docs/growth-hacking/`, without personal data. Add an issue template `demo-report` (proposal) with the
  fields in [05](05-north-star-and-metrics.md) §2.2.
- **Primary metric:** completeness, weeks with a snapshot out of weeks elapsed (target 4 of 4).
- **Population:** the repository itself.
- **Duration:** four weeks.
- **Decision rule:** if four consecutive snapshots exist, the measurement gate is passed. If not, fix the
  process before any other experiment starts.

### E01 — Publish after commit, await sends (prerequisite)

- **Change:** move `events.publish` to after the transaction commits in the four places listed in F1; await
  or observe the send future and count failures (F2); write the failure-mode tests from P2 first; correct
  ADR-005.
- **Primary metric:** the new tests pass and fail on the old code (test evidence, not a growth metric).
- **Guardrail:** `./gradlew build` green; `make e2e` green on a clean stack; no change in `make demo` output
  except timing.
- **Duration:** one to two weeks.
- **Decision rule:** merge when the tests prove the ordering on the new code and the e2e run is green.

### E03 — Honest first screen and a known-gaps page (quick win)

- **Change:** replace the first line of the README with the proposed one in
  [04](04-positioning-and-audiences.md) §2.1; add three bullets for "what it demonstrates" and three for
  "what it does not do"; add `docs/known-gaps.md` (P3); state the simulated parts (F10).
- **Primary metric:** five-second test. Show the README's first screen to six people from segments A1 or A2
  who have not seen the repo; ask them to say what it is, who it is for, and what it replaces. Pass means
  all three are answered correctly.
- **Baseline:** run the test on the current first screen first, with the same six people or a fresh six.
- **Population:** six people from A1 and A2 (recruited as in [04](04-positioning-and-audiences.md) §3.1).
- **Duration:** one week for the baseline test, one week for the new version.
- **Decision rule:** keep the new screen if at least five of six pass; if it does not pass, revise once and
  test again. The claim is qualitative and is reported as such.

### E04 — Time to CONFIRMED, measured with volunteers (activation)

- **Change:** no product change in the first round. Ask eight to ten people to run `make up` and `make demo`
  on their own machines, from a clean clone, and report the outcome and the minutes using the `demo-report`
  template (E02). The second round adds a preflight check (for example Docker memory, free ports) and a
  table of expected times, after the first round's results are in.
- **Primary metric:** share of runs reaching CONFIRMED or CANCELLED; median minutes from `make up` to the
  outcome.
- **Population:** eight to ten volunteers from A1 and A2, recruited honestly (no purchased or scraped lists).
- **Duration:** two weeks for round one; two weeks for round two.
- **Decision rule:** round one sets the baseline. If the median exceeds 20 minutes or fewer than 80 percent
  of runs reach a terminal state, E05 moves up; otherwise E05 waits.
- **Note:** the volunteers' machines differ widely, so the report is directional. Record the RAM, Docker
  version and OS of each run.

### E10 — Enable Discussions with three categories

- **Change:** enable GitHub Discussions with three categories: Q&A, Show and tell, Ideas. Pin one welcome post
  that states what the discussions are for and how fast the maintainer replies.
- **Primary metric:** non-maintainer posts in the first 30 days (target at least three ⚠️ assumption).
- **Guardrail:** the maintainer replies within two working days to every post (measured manually).
- **Population:** visitors and reporters.
- **Duration:** 30 days.
- **Decision rule:** keep if at least one non-maintainer post exists by day 30; if none, keep the category
  for learners to find and drop the Ideas category to reduce surface.

### E09 — Five scoped good-first-issues and a contributor path

- **Change:** create five issues, each scoped to one file or one test: input validation for `POST /api/rides`
  (F6); an `Idempotency-Key` design note (F7, design first, not code); a second listener's DLT (F9); the
  glossary entry for `fareAmount` and `amount` (D2); an AsyncAPI check stub (E06). Each names the file, the
  test to add, and the expected output. Update CONTRIBUTING with the review turnaround.
- **Primary metric:** external pull requests opened within 60 days (target at least one merged ⚠️ assumption).
- **Guardrail:** review turnaround of two working days, kept.
- **Population:** people who already follow the repo, plus the community channels in
  [08](08-community-and-channels.md).
- **Duration:** 60 days.
- **Decision rule:** keep the scoped-issue practice if one external pull request is opened; if none after 60
  days, change the channel (not the issues) and test again once.

### E12 — Remaining topics and awesome-list submissions, after checks

- **Change:** add up to ten topics (list in [04](04-positioning-and-audiences.md) §6), only the ones the repo
  demonstrates. Submit to two curated lists after reading each list's rules.
- **Primary metric:** referrer hits from list domains, in GitHub's referrer data (baseline zero).
- **Guardrail:** the submission text states the known gaps in one line.
- **Population:** people searching GitHub or browsing lists.
- **Duration:** 60 days.
- **Decision rule:** keep any listing that sends at least one referral; remove any listing whose rules
  are broken, or whose maintainers ask for removal.

### E08 — One Show HN post (gated, one shot)

- **Change:** one "Show HN" post, only after the gates pass: publish-after-commit fixed (E01), the first
  screen revised (E03), and the median time to CONFIRMED under 20 minutes (E04). The post says what runs,
  what does not, and where the known gaps are. It is written in plain language and does not ask anyone to
  upvote.
- **Primary metric:** unique repository visitors in 72 hours (GitHub traffic, window-aligned).
- **Secondary:** stars and issues in 7 days, reported, not targeted.
- **Guardrail:** no vote requests; no posting from other accounts; no repost to other communities the same day.
- **Duration:** 72 hours of observation.
- **Decision rule:** one post only. Do not repeat within 90 days unless the repo changes in a way that
  makes a new post honest.

### E07 — Failure-mode walkthrough: the payment race

- **Change:** reproduce F4 with a Testcontainers test (`demo-race`), write a walkthrough of the reproduction
  and the fix options, publish it in the repo's `docs/` and as one article on a host the maintainer chooses.
- **Primary metric:** repository clones and visitors in the 14 days after publication, plus referrers naming
  the article's host.
- **Guardrail:** every claim in the article is backed by the reproduction log.
- **Population:** A1 learners searching for the failure; the community shares in [08](08-community-and-channels.md).
- **Duration:** 14 days for the first read; judge at 6 weeks.
- **Decision rule:** continue the series if at least one external referral and one reader's reproduction
  report exist within 6 weeks. If neither, change the distribution step, not the topic.

### E05 — Lighter onboarding path (devcontainer or Codespaces)

- **Change:** add a devcontainer configuration (proposal P6) so that a reader can start the stack in a
  prepared environment. Do not change the default demo.
- **Primary metric:** share of runs reaching CONFIRMED in the devcontainer, compared with local runs (E04).
- **Guardrail:** **cost** — confirm who pays for the hosted environment before offering it. Free tiers and
  their limits change; this is unverified and must be checked on the provider's current pricing page.
- **Population:** six to eight volunteers, A1 and A2.
- **Duration:** three weeks.
- **Decision rule:** keep the devcontainer if its success rate is at least as high as local and its median
  time is lower. Otherwise keep it as a documented option with its limits stated.

### E06 — AsyncAPI document generated from Avro in CI

- **Change:** generate an AsyncAPI 3.x document for the seven topics from the Avro schemas in the build
  (P4), with the Kafka binding (S02), and check it in CI. Link it from the README and from the catalogue.
- **Primary metric:** the document validates in CI on every build; a reader can open it in an AsyncAPI tool
  without running the stack (checked by the maintainer once, and once by a volunteer).
- **Guardrail:** no second hand-written source of truth; the generated document is the artefact.
- **Population:** architects and tool users (A2, A3).
- **Duration:** four weeks to build; judged by the validation check, not by traffic.
- **Decision rule:** keep it as a documented asset regardless of traffic; it is a build-correctness check first.

### E11 — One talk proposal

- **Change:** one submission for a talk built around `demo-poison` or `demo-race`, to one local group or one
  conference call-for-papers. Verify dates and CFP status first.
- **Primary metric:** accepted or not.
- **Secondary:** repository visitors in the 48 hours after the talk.
- **Guardrail:** the disclosure of any employer or sponsor on the first slide.
- **Duration:** until the decision, up to 90 days.
- **Decision rule:** one proposal per 90 days. If rejected, the talk outline becomes a blog post (E07's format).

---

## 4. Sequence and dependencies

```mermaid
flowchart LR
    E02[E02 snapshot] --> E04[E04 time to CONFIRMED]
    E01[E01 publish after commit] --> E08[E08 Show HN gate]
    E03[E03 first screen] --> E08
    E04 --> E08
    E04 --> E05[E05 lighter path]
    E01 --> E07[E07 payment race article]
    E03 --> E09[E09 good first issues]
    E10[E10 Discussions] --> E09
    E06[E06 AsyncAPI]
    E11[E11 talk proposal]
```

---

## 5. Low-traffic rules for this backlog

With two unique visitors in 14 days, almost any page-level A/B test would run for years. The experiment-design
skill's options for low traffic are used instead:

- **Qualitative tests** (five-second test, time-to-CONFIRMED runs) with 6 to 10 people.
- **Directional before-and-after** comparisons over fixed windows, labelled as directional in every report.
- **Pre-registration**: each card's decision rule is written before the data arrives and is not changed after.
- **No stopping early** on any number that looks good; the window is fixed.

---

## 6. Guardrails for the whole backlog

| Guardrail | Threshold | Owner |
|---|---|---|
| Build and e2e green on `main` | Always | Maintainer |
| Maintainer time on the project | No more than the hours set in [12](12-roadmap-90-days.md) per week | Maintainer |
| Review turnaround on outside pull requests | Two working days | Maintainer |
| Demo report reaching a terminal state | Watch for a fall below 80 percent once reports exist | Maintainer |
| Any venue or list asking for removal | Remove within one working day | Maintainer |
