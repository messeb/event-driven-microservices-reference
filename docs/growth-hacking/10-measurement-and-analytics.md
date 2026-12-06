# 10 — Measurement and analytics

How the repository is measured without tracking the people who read it. The principle is to measure the
**project** (what GitHub already reports, plus what readers choose to tell us) and not to measure the
**readers** (cookies, fingerprints, client-side scripts, identity).

Part of the [growth plan](README.md). Legal basis is in [11](11-legal-and-ethics.md). Metrics definitions are
in [05](05-north-star-and-metrics.md).

---

## 1. Principles

1. **Instrumentation before experiments.** The analytics skill is clear that a test on untrusted numbers
   produces arguments, not decisions. The first experiment (E02) is the snapshot.
2. **No tracking code on any page the project controls.** The repository is on GitHub, which does not allow
   the project to add scripts to repository pages. For any website or blog added later: no third-party
   scripts, no pixels, no embedded video or social widgets that set cookies, until a consent check is done.
   Under German law, storing or reading information on a reader's device needs consent unless one of the
   exceptions in TDDDG §25(2) applies, for example a service the user has expressly requested (S29, read
   2026-12-06). The plan's default is to need no consent at all, so no exception is relied on.
3. **Aggregates only.** Counts, rates and referrer domains. No individual-level logs kept by the project.
4. **Opt-in for everything a reader gives.** The demo report is a public issue the reader chooses to open.
5. **Known gaps next to the numbers.** Every number in [05](05-north-star-and-metrics.md) carries its window
   and its limit.

---

## 2. Sources

| Source | What it gives | Window and retention | Limits | Personal data handled by the project |
|---|---|---|---|---|
| **GitHub traffic: views** | Total and unique page views, per day | Last 14 days (GitHub) | Uniques are per day; not returning people | None; aggregated by GitHub |
| **GitHub traffic: clones** | Total and unique clones, per day | Last 14 days | Includes automated checkouts (not verified whether CI checkouts count); an upper bound | None |
| **GitHub traffic: referrers and popular paths** | Referring domains; most-viewed paths | Last 14 days | Domains only | None |
| **GitHub repository metadata** | Stars, forks, watchers, topics, discussions enabled, releases | Current state | Stars can be purchased; treat as lagging | None; public counts |
| **Container registry pulls** (⚠️ visibility to verify) | Pulls per image and tag | Depends on the registry | CI pulls included; bots included | None |
| **Demo reports** (opt-in issue template, proposal E02) | Outcome of a run; minutes; OS and Docker version; optional blocker | Permanent (public issues) | Self-reported; small n; the reporter chooses what to share | Only what the reporter writes; the template warns against personal data |
| **Interviews and five-second tests** (see [04](04-positioning-and-audiences.md)) | Comprehension, language, reasons | Notes kept per interview; no recordings unless consented | Small n; qualitative | Interview notes kept without names; participants agree first |
| **Maintainer's own notes** | Hours spent, decisions, experiment outcomes | Kept in the maintainer's notes | Not external data | Keep free of personal information |

Sources **not used**: client-side analytics on any repository or site page; session recordings; heatmaps;
fingerprinting; third-party identity or advertising IDs; a tracking pixel in a newsletter (no newsletter
exists); any analytics that requires a cookie banner in a project that has no banner.

---

## 3. Measurement plan (what is collected, how often)

| Item | Frequency | Method | Stored where |
|---|---|---|---|
| Traffic (views, clones, referrers, popular paths) | Weekly, Monday | GitHub REST API (`traffic/*` endpoints) or the repository's Insights page | Dated table in `docs/growth-hacking/` (proposal; E02) |
| Stars, forks, watchers, topics, discussions | Weekly | GitHub REST API (`repos/{owner}/{repo}`) | Same table |
| Demo reports | As they arrive | Issue template `demo-report` (proposal) | Public issues; summarised weekly |
| Container pulls | Weekly, if visible | Registry UI or API | Same table, with a note on what is counted |
| Five-second test and interview notes | Per round | Notes, no names | Kept with the experiment card |

**Snapshot format (proposal).** One row per week with: date, unique views, total views, unique clones, total
clones, referrer domains (top five), stars, forks, watchers, discussions enabled, demo reports received, demo
reports reaching a terminal state. No names, no handles of readers. Keep it in one Markdown table. A script to
fill it is a proposal (`scripts/growth-snapshot.sh`) and is not part of this plan's output; the maintainer
decides whether to add it.

**Why weekly.** GitHub's traffic windows are 14 days. Snapshots taken weekly overlap, so a gap in the
maintainer's habit is visible and no window is lost. Missing a week is a measurement gap to record, not a
number to estimate.

---

## 4. Demo report: data dictionary

The only new data the plan asks readers for. Fields are chosen to answer the questions in
[05](05-north-star-and-metrics.md).

| Field | Type | Required | Why | Warning shown in the template |
|---|---|---|---|---|
| Outcome | One of: CONFIRMED, CANCELLED, stuck, did not start | Yes | North star and activation | — |
| Minutes from `make up` to outcome | Integer | Yes | Time to value | Approximate is fine |
| Operating system | Free text | Yes | Setup variance | — |
| Docker version and memory allocated | Free text | Yes | Setup variance | — |
| Clean clone or existing checkout | Yes or no | Yes | Setup variance | — |
| Where it got stuck, if it did | Free text | No | Diagnosis (F5, F3) | "Please do not paste secrets, tokens or personal data." |
| Would you run it again | Yes or no | No | Return intent | — |
| Your GitHub handle | Automatic (public issue) | — | Public by design | "Your handle will be public because this is a public issue." |

Rules: reports are read by the maintainer; they are not copied to any other system; the maintainer may
summarise them without names; a reporter may ask for their report to be removed, and it is removed.

---

## 5. Validity and limits

| Concern | Effect | How it is handled |
|---|---|---|
| Two unique visitors per 14 days | No statistical test is possible | Qualitative tests and directional windows (see [09](09-experiments-backlog.md) §5) |
| Clones exceed page visitors | Clones are not people | Treated as an upper bound; never used as a conversion denominator |
| Automated traffic | Views and clones inflated | Not filtered (GitHub does not expose the filter); reported as a limit |
| Self-selected demo reports | Reporters are the enthusiastic few | Labelled as self-reported; the time-to-value number is reported with n |
| Stars are purchasable | Can mislead | Not used as the north star; always shown with the policy note |
| Retention cannot be measured without identity | Return visits are invisible | Measured by repeat report authors and repeat contributors only |

---

## 6. Reconciliation

Once a week, the snapshot is checked against the repository's own record:

- The number of releases in the API matches the tags in the repository.
- Demo reports counted in the snapshot match the open and closed issues with the template label.
- Stars and forks are recorded as shown, not estimated.

A mismatch is recorded in the snapshot's notes column. It is not corrected by estimate.

---

## 7. What this plan decides not to measure

- Individual readers, sessions, paths or time on page.
- Reader location beyond what GitHub's referrer domains show.
- Any conversion event on a page the project controls (there are none).
- Anything that would need consent under TDDDG §25 or a cookie banner.

If a future website needs analytics, the decision is taken separately, with a legal check and a written
choice of a tool that does not set cookies or send data outside the EU, following the
growth-legal-and-ethics skill's review tiers ([11](11-legal-and-ethics.md) §4).
