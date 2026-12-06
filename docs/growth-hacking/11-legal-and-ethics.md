# 11 — Legal and ethics

The constraints that apply to every tactic in this plan, and the review step that keeps the plan moving.
The growth-legal-and-ethics skill is the source of the method; the statements about specific rules cite
the primary source they were checked against, and the date. **This is orientation, not legal advice.** For a
material decision, take advice from a qualified lawyer.

Part of the [growth plan](README.md). Measurement consequences are in [10](10-measurement-and-analytics.md).

---

## 1. Non-negotiables

These are not priorities to trade off. They are the lines the plan will not cross.

| # | Line | Why |
|---|---|---|
| N1 | No purchased, automated or coordinated stars, forks, followers, views, votes or comments | GitHub's acceptable use policy prohibits automated starring and inauthentic interactions (S27, VERIFIED). It also breaks the measurement (see [05](05-north-star-and-metrics.md)). |
| N2 | No demo behaviour that is presented as real when it is simulated | The payment and notification are simulated (F10). Presenting them as real would mislead readers and, in the context of a payment, would be a misleading claim. |
| N3 | No tracking of readers without consent, and no tracking code on pages the project controls | TDDDG §25 (S29) and GDPR (see §2). |
| N4 | No personal data in the repository, in issues, in the snapshot or in the demo reports beyond what a reporter chooses to post publicly | GDPR principles, data minimisation. |
| N5 | No unsolicited mass contact: no cold email, no direct messages to lists of people | Consent rules for electronic marketing and B2B contact (see §3). |
| N6 | No posting in communities that forbid promotion, and no bare links | Venue rules; community trust. |
| N7 | No claims the code does not support, including "production-grade", "exactly-once", or any time-to-demo figure not measured | Advertising and claims rules (see §4) and the honesty of the reference itself. |

---

## 2. Data protection (GDPR and TDDDG)

### 2.1 What the plan processes

| Data | Who holds it | Lawful basis (if any) | Notes |
|---|---|---|---|
| GitHub traffic and repository metadata | GitHub (the platform) and the maintainer's view of it | GitHub's terms; the aggregates contain no personal data | The maintainer does not export reader identities. |
| Demo reports (public issues) | The reporter, who chooses to post | The reporter's own act of publishing; the template explains that the handle is public | Warn before posting; allow removal on request. |
| Interview notes (customer research) | The maintainer | Consent from each participant, given before the interview | No names in notes; participants may withdraw. |
| Recruitment for interviews and tests | The maintainer | Only from people who posted publicly about the problem and accepted contact, or from the maintainer's own network | No purchased lists; no scraping; no cold mass contact. |

### 2.2 Analytics on any site the project controls

- **Default:** no analytics, no pixels, no embedded third-party widgets. This needs no consent (nothing is
  stored on the reader's device).
- **If analytics is ever added:** TDDDG §25(1) requires consent before storing or reading information on the
  device, unless an exception in §25(2) applies (S29, VERIFIED, read 2026-12-06). Search results from German
  supervisory authorities say that common analytics tools generally need consent under that rule (SNIPPET-ONLY,
  S31). The DSK guidance (S32) was not read in this review and must be checked before relying on it.
- **Email:** double opt-in and timestamped consent records, if an email list is ever started (the
  growth-legal skill's requirement). The plan does not start one.

### 2.3 Lawful basis wording (GDPR Article 6)

Article 6(1) lists six lawful bases: consent, contract, legal obligation, vital interests, public task, and
legitimate interests (S30, secondary source; EUR-Lex and gesetze-im-internet pages for the GDPR were not
readable in this review). For the plan's processing, consent covers the interviews; the reporter's act of
posting covers the demo reports; nothing else is processed.

---

## 3. Electronic contact and outreach

- **Email to people:** consent is required in Germany, including for business contacts (growth-legal skill,
  §3). The plan sends no email to lists.
- **Direct messages to individuals** (for interviews or testing): one honest message per person, that says
  it is research, not a sales call, and that the person can decline. No follow-ups after a no.
- **Cold LinkedIn or similar messages:** treated as electronic direct marketing under the same logic. Not used.
- **Public posts** in communities are not electronic mail, but the community's own rules apply (see
  [08](08-community-and-channels.md) §4).

---

## 4. Advertising, disclosure and claims

- **Disclosure of any connection.** If an employer, a sponsor, a conference or a vendor is involved with the
  project or with a talk, that is disclosed on the first slide, in the post, and in the README. This is
  stated as good practice here; where the connection is paid, German law requires clear labelling of
  advertising ("Werbung" or "Anzeige") at the start of the content, recognisably and not buried (growth-legal
  skill §4). Both the author and the party commissioning the content can be liable.
- **Sponsorship.** None is sought. If an offer arrives, it goes to the review tier "red" (§5) before any
  decision.
- **Claims.** Every claim about behaviour is backed by code, a test or a log. Claims about speed or
  popularity are not made until measured. The known-gaps page (P3) is the place where the limits are stated.
- **Comparative statements** about other projects are not made without checking those projects' current
  features and licences. None are made in this plan.
- **Testimonials** from readers are used only with their permission, and never edited to say more than they
  said.

---

## 5. Review tiers for this plan

Adapted from the growth-legal skill's three tiers.

| Tier | What it covers here | Review |
|---|---|---|
| **Green** (no review) | README wording, a pull request for a bug fix, an issue, a talk outline, a reproduction log, a topic on the repository | The maintainer's own check against §1 |
| **Amber** (checklist) | A new community post, an awesome-list submission, a new demo-report field, a new article | The checklists in [07](07-content-and-seo.md) §8 and [08](08-community-and-channels.md) §4 |
| **Red** (named reviewer and fast lane) | Any interview with a named individual; any paid item; any sponsorship; any tracking or analytics; any change to the licence or to how the Confluent components are described; any claim about a third party | A second reviewer (for example a colleague with legal background, or an external adviser for paid items) before publication |

Keep the amber checklist to one page. Keep the green tier wide, so that the plan's content and fixes are not
slowed.

---

## 6. Licences of the repository and its stack

| Item | Licence | Note for readers |
|---|---|---|
| The repository | Apache-2.0 (`LICENSE`) | Stated in the README footer |
| Apache Kafka and the `apache/kafka` image | Apache-2.0 (S13, not re-checked) | — |
| Confluent Schema Registry image (`cp-schema-registry`) | Confluent Community License, which is source-available and not OSI-approved (S07, VERIFIED) | Already stated in ADR-002 and the README footer. The licence's restriction concerns offering a competing hosted service. This is a summary, not legal advice. |
| Apicurio Registry (proposed alternative) | Apache-2.0 (S08, VERIFIED) | Not used by the repo; comparison only |
| Images the repo publishes (`ghcr.io`) | The service images built from this repository, under Apache-2.0 | They do not include the Confluent image; check the build before saying so |

---

## 7. Ethics of the reference itself

These are not legal rules, but the plan takes them as limits.

- **Do not teach a pattern that loses money without saying so.** ADR-005 says the outbox is the right choice
  for money paths. The plan keeps that sentence in every article about publishing.
- **Do not hide the simplifications.** The payment and notification are stubs. The README, the articles and
  the talks say so.
- **Do not use a reader's report as a marketing quote** without their permission.
- **Do not make the repository depend on a platform's unannounced behaviour.** Anything the plan relies on
  (traffic windows, topics, Discussions) is documented by GitHub. Anything that is not documented is listed
  as unverified in [sources.md](sources.md).

---

## 8. Kill conditions tied to this file

The risks file ([13](13-risks-and-kill-criteria.md)) lists the conditions under which a channel is stopped.
Three of them come from this file and are non-negotiable:

1. A platform warns that an activity breaches its policy: stop that activity immediately.
2. A reader or community asks for removal of content or a post: remove it within one working day.
3. A claim is found to be unsupported by the code: correct it before any further promotion.
