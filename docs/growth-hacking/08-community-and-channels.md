# 08 — Community and channels

Which channels to try, how to score them, and how to take part in the places where the audience already
gathers. The plan has **no paid channels** and no budget line. Every channel is an effort probe.

Part of the [growth plan](README.md). Content lives in [07](07-content-and-seo.md); experiments are in
[09](09-experiments-backlog.md).

**Venue names below are assumptions.** The sources do not cover them, and I did not check that each
community, list, conference or subreddit exists, is active, or allows the kind of post described. Each
one must be checked before use (§4).

---

## 1. Channel portfolio (BRASS)

The experiment-prioritization skill scores channels with BRASS: **B**link (gut fit), **R**elevance
(reaches our audience), **A**vailability (cost and access), **S**cale (reachable audience), and **S**core
(cost to test). Scores are 1 to 10, my judgement, not measured. Higher is better; Score is the effort to
test, so a higher Score means cheaper to test.

| Channel (from the 19 traction channels) | Blink | Relevance | Availability | Scale | Score (cheap to test) | Total (average) | Decision |
|---|---|---|---|---|---|---|---|
| Content marketing (walkthroughs) | 8 | 8 | 8 | 5 | 6 | 7.0 | **Probe** (in [07](07-content-and-seo.md)) |
| Speaking engagements (meetups, user groups) | 7 | 8 | 5 | 4 | 4 | 5.6 | **Probe**: one talk proposal |
| Community building: participating in existing communities | 8 | 8 | 7 | 6 | 7 | 7.2 | **Probe**: answer questions where asked |
| Existing platforms: GitHub discovery (topics, Discussions, awesome lists) | 7 | 7 | 9 | 5 | 9 | 7.4 | **Probe**: no cost, do first |
| Engineering as marketing (a lighter demo, a checker tool) | 6 | 7 | 6 | 4 | 5 | 5.6 | Hold: it is a product change, see P6 |
| Social (2 platforms max) | 6 | 6 | 7 | 6 | 7 | 6.4 | Hold until one probe completes (four-probe limit, §1) |
| Hacker News "Show HN" | 6 | 7 | 9 | 7 | 8 | 7.4 | **Probe, once**, after readiness gates |
| Trade shows and offline events | 4 | 5 | 3 | 5 | 2 | 3.8 | Reject for 90 days |
| Paid search and paid social | 3 | 5 | 8 | 6 | 9 | 6.2 | **Reject by rule, not by score**: BRASS does not price spend risk. No conversion event, no payback, no retention data (see [06](06-funnel-and-growth-loops.md)) |
| Affiliate and influencer programmes | 2 | 3 | 4 | 4 | 4 | 3.4 | Reject: disclosure burden and no product margin |
| Sales, outbound email, cold messages | 1 | 2 | 2 | 2 | 3 | 2.0 | **Reject**: consent rules in DE (see [11](11-legal-and-ethics.md)) |

**Probes chosen (four)**: GitHub discovery, participation in communities, one Show HN post (gated), and one
talk proposal, alongside the content series. Each is two to four hours a week at most. The rest of the
channels are rejected for this 90-day period, and the table is re-scored at the Gate C review in
[12](12-roadmap-90-days.md).

The acquisition skill's protocol applies: probe, iterate, validate, scale. Here "scale" means doing more
of the same work, not spending more money. Kill rules are in [13](13-risks-and-kill-criteria.md).

---

## 2. Waterholes (where the audience already gathers)

A waterhole is a place the audience already spends time. The list below is what I would check, not what I
verified.

| Waterhole (to verify) | Who is there (assumption) | How to take part |
|---|---|---|
| Apache Kafka user mailing list and community channels | Kafka operators and developers | Answer questions that the repo answers; link only when it does |
| Stack Overflow, tag `apache-kafka` | Developers with a specific problem | Answer with a minimal example from the repo, with the file path |
| r/apachekafka (Reddit) | Kafka practitioners | **Read the rules first.** The subreddit's self-promotion rules were not checked. |
| Kotlin community chat (for example the official Kotlin Slack) | Kotlin developers | Participate in Spring or event-driven threads; no drive-by links |
| Spring community forums and Spring Boot issue discussions | Spring developers | Answer questions about Kafka listeners and retries |
| Java and Kotlin user groups in the DACH region | Local developers, often speakers | Offer a talk or a workshop; the talk is the channel |
| Event-driven and architecture communities (for example the DDD and EDA groups) | Architects | Share the ADRs and the trade-off discussion; do not sell |
| Kafka and event-streaming conferences, with open call-for-papers | Practitioners and architects | One proposal only in the first 90 days (see §3) |

**How to show up** (from the idea-generation skill): as a participant. Answer the question first, mention
the repo only when it is the best answer, and disclose the connection to the repo in the same message. The
reputational cost of acting as an advertiser in a community that did not invite you outlasts the campaign.

---

## 3. Speaking

One proposal in 90 days. The talk is a probe with a clear success condition.

| Item | Plan |
|---|---|
| Title (working) | "Watching a saga fail on purpose" |
| Length | 25 to 30 minutes, with a live run of `demo-poison` or `demo-race` (once built) |
| Venue | One local user group or one conference call-for-papers; check dates and CFP status before submitting |
| Success | Accepted; recording exists; repository visitors rise in the 48 hours after the talk (measured by GitHub, see [10](10-measurement-and-analytics.md)) |
| Risk | Live demo fails on stage: rehearse on a clean machine, keep a recorded fallback |
| Disclosure | If an employer or sponsor is involved, say so on the first slide |

---

## 4. Checks before any post or submission

Run these for every venue, before posting. The cost is small; the reputational cost of skipping them is not.

- [ ] The venue's current rules on self-promotion, links and affiliation are read and recorded
- [ ] The post is an answer, a question, a result or a talk, never a bare link
- [ ] The repo link is used only when it answers the question, with a file path
- [ ] The connection to the repo is disclosed in the post
- [ ] No vote requests, no "please upvote", no coordinated posting with friends
- [ ] For Hacker News, the Show HN guidelines are checked on the day (S28)
- [ ] No automation (no scripts posting or commenting) is used
- [ ] The post is not reposted to several communities on the same day

---

## 5. Social media

Two platforms at most, at a sustainable frequency, following the social-and-community skill: create natively
for each platform, lead with the value, respond to comments.

| Platform (choice to make) | Why (assumption) | Frequency | Content |
|---|---|---|---|
| One professional network | Architects and team leads read it | One post per week | Architecture decisions and what the demo showed |
| One developer-focused text network | Developers read it | One post per two weeks | A reproduced failure, with output |

Platform rules and algorithms change. Before a platform is used, its current business or creator
documentation is checked, and the account's own results are the evidence, not general advice (the platform rule sources are not
checked in this review; see [sources.md](sources.md), section 7).

No follower purchases, no engagement pods, no automated posting. The social channel's success condition is
**a click to the repository or the article**, not the follower count.

---

## 6. Own community: not yet

The community-building skill says to participate first and build your own only when members have a reason
to talk to each other. For this repo that reason does not exist yet. The Discussions board (E10 in
[09](09-experiments-backlog.md)) is enough to start, because it is cheap and it gives the contributor loop a
place to live. Revisit at Gate C.

---

## 7. Contributors

The contributor path is the one channel the repo can own. The steps are listed in
[06](06-funnel-and-growth-loops.md) (Loop B) and built in E09 (scoped issues). Principles:

- Every good-first-issue names the file, the test to add, and the expected output.
- Review turnaround is stated in the CONTRIBUTING file, and kept.
- Credit contributors in the release notes and the changelog generated by git-cliff.
- A first contribution is acknowledged within two working days, or the issue says it will not be.

---

## 8. Awesome lists and directories

Submitting to curated lists is a low-effort channel with a lasting listing. Each list has its own rules,
which must be read before a submission. Lists were not checked in this review. The shortlist is
**to be verified**: an awesome-list for Kafka, one for event-driven architecture, and one for Kotlin or
Spring. A submission follows the list's contribution guide exactly, and states the repo's known gaps in one
line, because a listing that overclaims gets removed.
