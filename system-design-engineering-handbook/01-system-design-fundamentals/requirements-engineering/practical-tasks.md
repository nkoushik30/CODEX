# Requirements labs and independent design exercises

Each pair produces an inspectable artifact. Use the [trace fixture](lab/requirements.json), the [theory case](theory.md) and a scratch copy for changes. The [separate solutions](solutions/practical-tasks.md) provide reference decisions and numbers.

## Business, user and functional requirements

**SRE-01 Guided.** Convert “the site must be reliable” into a business outcome, a reader story and two observable functional statements for last-copy reservation. Identify who benefits and how success differs from user-visible `PENDING`. Confirm every statement describes one testable effect.

**SRE-02 Independent.** A clinic has unused appointments while patients call to check availability. Write two business outcomes, two reader/patient or staff needs, and three functional rules for appointment holds. Explain which proposed statements are decisions rather than requirements. Include an alternate flow for no availability and accessible support.

## System constraints, technical obligations and boundaries

**SRE-03 Guided.** Classify the approved region, stable request key and PostgreSQL selection from the lesson. Draw the system boundary including notification. State one acceptance check for region and one failure example for a required client key.

**SRE-04 Independent.** The centre must keep regulated data in an approved region and use an existing phone reminder integration. Define in-scope and excluded flows, mark trust boundaries and check email logs, backups and monitoring. Provide a constraint inventory with owners and verification actions.

## Assumptions and capacity

**SRE-05 Guided.** Recompute 30,000 active users × 5 attempts and the 8× peak. Present daily, average, peak and peak interval units. Design a telemetry event that can replace the guessed multiplier without storing private request text. Verify a retry counts in attempt rate but does not count as another stored successful operation.

**SRE-06 Independent.** 18,000 users make 4 requests/day. Peak is 15× average in one minute. One third of attempts records a new 250-byte outcome. Keep 45 days and 2 copies. Compute request rates and payload bytes. Provide minimum and maximum planning sensitivity for peaks of 8× and 30×. List excluded costs and when you would revise the assumptions.

## User stories and acceptance criteria

**SRE-07 Guided.** Express lost response, identical retry and changed-body retry as Given/When/Then tests. Include persistent outcome after process restart as proposed integration test and label local simulation. Add a new trace case for changed payload in your scratch fixture and verify it references `F-02`.

**SRE-08 Independent.** Draft a small executable acceptance matrix for a shared workspace booking. Include a final slot, unsupported duration, owner cancellation and a late retry after key expiry. Mark observable state and choose representations for not authorized versus unavailable.

## Quality and performance

**SRE-09 Guided.** Modify the request-window fixture to run 1,999 good observations and 1 timeout. Test at `999` per thousand and one more timeout. Preserve missing timeout duration in the result. Explain why using only successful attempt durations would overstate reliability.

**SRE-10 Independent.** For 20,000 eligible requests, 35 are slow and 19 time out, with no overlap. Target is 99.75% good. Compute budget, observed share and remaining allowance. Propose a separate signal for business rejection without removing it from service health incorrectly.

## Security requirements

**SRE-11 Guided.** Identify actor, action, resource and expected visible result in the unauthorized-reader scenario. Add a test that keeps simple status code and response-body assertions. Redact raw key and payload from one proposed metric and a log event.

**SRE-12 Independent.** Design a staff support role that can inspect only assigned reservations for ten minutes. Include assignment removal, staff delegation, second-account access and expired roles. Write one release-gate requirement, one operational indicator and failure responses if the identity service is unreachable.

## Prioritization and change trace

**SRE-13 Guided.** Run the checker, remove `T-01`, and verify the untraceable must requirement fails. Restore it, then add an unknown ID to a case and verify failure. Describe a change that uses a versioned requirement and adds an acceptance check without violating callers' contracts.

**SRE-14 Independent.** Four requested capabilities compete for one sprint: prevent oversell, notify on success, display a predicted pickup window and let readers change an accessibility preference. Write priorities, dependencies, ownership and an unresolved question. Explain what changes if the accessibility setting is necessary for users to retrieve the actual booking.
