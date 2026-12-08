# Requirements engineering from intent to proof

**Prerequisites:** familiarity with architecture boundaries, basic traffic units and a request-response protocol. **Outcome:** write functional and quality requirements for a service, make constraints and assumptions visible, assign priorities, and trace assertions to evidence. This case is a fictional campus library. No production traffic, budget or stakeholder agreement is represented by its figures.

## Discover why the system has to change

A business requirement describes an outcome that justifies funding or change. A user requirement describes what a person or external actor needs in context, including a failure or access situation. Functional requirements specify the system's observable behavior. Quality requirements specify measurable characteristics and constraints on operation. Technical requirements define interfaces and integration obligations needed to serve the design. These levels should trace rather than duplicate one another. A feature can be technically implemented and still fail the user need if its outcome arrives too late or is unusable.

For a campus library, a business goal could be “allow people to collect a verified reserved copy without a wasted visit.” A reader needs to know the reservation status after a network error. Functional rules specify that a successful reservation has consumed one available copy and recorded its outcome, and that a repeat of the same purpose, key and payload recovers the stored result. A technical obligation says the client will send a stable request key. A quality requirement states a measured target for successful responses. A system constraint says operational records stay in an approved region. The design team's first pick of PostgreSQL is an architectural decision unless an existing platform requirement actually mandates it. Document that choice separately so changing technology does not silently waive a user promise.

Interview stakeholders who see different portions of the process: readers, front desk, catalogue operators, privacy, security, and on-call maintainers. Observe normal flow and exceptions. Ask what they do when a confirmation is late, a requester is unauthorized, a copy is withdrawn or a notification provider is unavailable. For each request identify ownership and decision rights. When assumptions conflict, make that disagreement visible with a proposed validation plan. A high-level interview can use tentative assumptions. A production change needs accountable owners, scope and change history.

## Scope, constraints and assumptions

Write the actor, operation, data and deployment scopes before estimating. In scope for the library example are reserve one copy, retry safely, check the result, and prevent another account from reading confirmation data. Search recommendations and reminder delivery are out of scope for this first study contract. Their absence limits the interpretation of success. Define words used by participants. `reserved` means the authority has committed the operation. `pending` means an admitted command is still being handled. `unavailable` means the authoritative check rejected the attempt. `unknown` means a client or service cannot currently prove the outcome. Returning `unavailable` after losing a successful response violates that distinction.

An explicit requirement could be “only the authenticated owner can read a result.” Mesh, resource catalog and logs must respect that boundary. Constraints can be legal, platform imposed or limited by time and budget. Test them using the appropriate evidence. A residency constraint requires checking every storage path, such as replicas, objects, exports, backups and operational logs, not calling one endpoint successfully. An assumption such as “initial demand multiplier is 8” helps calculate a planning envelope but requires instrumentation and a review point. Record source, owner, confidence and replacement criterion. Exchanging assumptions for facts is part of building the system.

| Statement | Kind | Evidence |
|---|---|---|
| Reader views status after interrupted connection. | User requirement | A failed first response and a successful same-key repeat. |
| Confirm at most one request claiming the last remaining copy. | Functional invariant | A concurrency acceptance test with two independent requests. |
| Accept a stable scoped key for retry. | Technical contract | API schema plus server behavior against an ambiguous response. |
| Confirm within the 250 ms indicator target. | Quality requirement | Eligible group measurement with error and timeout handling. |
| Store operational records in an approved region. | Constraint | Region-aware inventory for data, logs, replicas and backup. |
| Peak is eight times the daily mean. | Assumption | Planned estimate and a deadline for measured revision. |

## Stories and acceptance criteria

A story names an actor, action and purpose: “As a reader facing an interrupted request, I want to check the outcome so that I can collect a copy without resubmitting a distinct command.” A story is a conversation starter. Acceptance conditions state externally visible behavior or audit evidence. Use concrete `Given`, `When`, `Then` statements, define stable input, and include boundary and negative cases.

| Scenario | Given | When | Then |
|---|---|---|---|
| Last available copy | One copy and two eligible distinct requests | Both contend in the same interval | One succeeds and one is unavailable. Exactly one stock mutation is observed. |
| Unknown response | Valid request committed and response lost | Same reader and payload use the same key | The stored outcome returns and stock remains as after the initial commit. |
| Changed retry | A key has a stored accepted item | Same reader uses key for another quantity | Reject conflict without affecting inventory or the prior outcome. |
| Authorization | Request belongs to reader A | Reader B asks for it | Return the specified inaccessible outcome and no private fields. |
| Expiry | Replay window passed | Client resends a prior key | Apply the documented expiry contract, which must not silently promise replay of purged state. |

An acceptance check can observe both API output and a visible audit result. Internal unit tests still validate implementation. Distinguish the evidence types. A field exists in OpenAPI does not prove a server respects it. An interface diagram alone cannot show that ledger insertion and mutation are atomic. Record the level of each test, the data seed, failure conditions, and executed results. The companion [traceability fixture](lab/requirements.json) ties requirement IDs to cases without pretending they have all been executed against a production system.

## Quality and performance targets

Quality requirements such as availability, latency, durability, security, operability and recoverability need context. Define trigger, workload and boundary. An SLI measures an observable population. An SLO sets a target and period. A service agreement may establish specific external commitments. Avoid mixing them. In this example an eligible reservation attempt is authenticated, syntactically valid and charged to the service, including its timeouts and server failures. A good attempt is service-successful and completes at or under 250 ms at the client-visible boundary. Define business rejection separately from infrastructure errors: a correct `UNAVAILABLE` can be a service-successful result even though it didn't create a reservation. Do not remove timeouts from the denominator because duration is missing.

For an illustrative 28-day request-based target of 999 good attempts per 1000, 10,000 eligible attempts allow up to 10 bad. With 9,991 good, 5 slow and 4 timeouts, observed quality is 99.91% and uses 9 of 10 bad events. A fixture of 1,000 eligible attempts, 999 successful at exactly 250 ms and one timeout, passes exactly. A service with zero eligible attempts has no observation of this outcome, so do not label the window perfect. Report volumes and high-risk cohorts as well as aggregate results. Avoid flooring a displayed percentage and deciding against that rounded figure. Compare cross-products for discrete whole counts.

Percentiles measure a distribution under a defined population. Mean latency can be low while a minority suffers. Percentiles cannot be added across components as if each slow observation occurred in the same request, and averaging p99 values for instances usually doesn't produce a service p99. Provide budgets for admission, lookup and response as design targets, then measure end to end. Distinguish `read` and `write` indicators if their success conditions differ. Use a histogram schema with usable cut points and clear clocks. Sample tracing can help locate cause, while SLO counts should reflect the data policy and known coverage limits.

## Capacity, failure and security constraints

Estimate before provisioning. At 30,000 active readers/day and 5 attempts each, daily attempts are 150,000. Dividing by 86,400 gives approximately 1.74/s. At a tentative 8× peak factor, estimate about 13.89/s and use 14/s for an integer first load step. A seasonal registration event may exceed that. Separate requests from stored rows and retries. If the system writes 45,000 new outcome rows/day at 400 bytes each, retains them for 30 days and stores 3 copies, estimate 1.62 decimal GB of payloads. Independently estimate indexes, cache, logs, backup and growth. Monitor peak windows and key skew, and run synthetic load through real quotas and dependencies before committing to capacity.

Security requirements should state actor, resource, action and result. For owner-scoped status lookup, derive identity from authenticated context, authorize at the resource boundary, enforce scope in lookup and avoid exposing sensitive details or credentials in telemetry. Log enough to investigate disputed operations under retention rules. Plan lockout policies and explicit behavior for unavailable identity or data dependencies. Assess type, granularity and retention of audit fields. Anonymized test data is usually sufficient for the acceptance cases. Durability requirements must state what can be lost. A design that acknowledges commits then permits losing them at failover changes the product promise. Recovery time and point objectives cover different failure dimensions.

## Prioritization and traceability

Prioritize by safety, business value, dependency and evidence cost. A `must` is required for the current release, a `should` is an important preference with a justified workaround, and `could` is useful but can be deferred. Use explicit decision owners. Always preserving stock and isolating reader data outrank reminder preferences in the example. Do not use a single product score to trade away mandatory constraints. When the business insists on both strict immediate responses and a fixed budget, make infeasibility visible. Offer narrower scope, tighter admission limits or asynchronous pending behavior, and obtain an explicit contract change.

Trace `business outcome → user need → requirement → architecture decision → acceptance case → release evidence`. Have each case reference one or more real requirements and each `must` requirement have evidence. An assumption is permitted to have no acceptance case until validated, but it needs an owner and review plan. When requirements change, update cases, impacted API versions, migration, monitoring and rollback together. Preserve history with versions. In iterative delivery, trace does not need to be a massive requirements document. A short fixture or versioned issue index can keep the chain intact if evidence is discoverable.

```mermaid
flowchart LR
    Business[Business outcome] --> User[User need]
    User --> R[Versioned requirement]
    R --> ADR[Decision and scope]
    R --> Case[Acceptance case]
    ADR --> E[Release evidence]
    Case --> E
    Observe[Service observation] --> E
    E --> Review[Review assumptions and priorities]
    Review --> R
```

## Worked implementation and proof limits

**Beginner:** classify a claim as requirement, constraint or assumption. Write one positive case, one boundary and one expected failure. **Intermediate:** run the [trace checker](lab/verify_requirements.py). Remove the only case for `F-01` and check it reports `F-01: missing acceptance case`. Use a scratch copy so the original stays available. **Advanced:** change a target and rerun the selected-window scorer. Its decisions use `1000 * good >= target * eligible`. It demonstrates strict identity and requirement reference checking, correct timing threshold inclusion, and explicit zero-observation behavior. This code does not collect evidence or select the measurement window. Metrics storage, identity, approved-region policy and actual user-visible latency need their own verification.

```sh
cd lab
python -m unittest discover -s tests -v
python verify_requirements.py requirements.json --demo-slo
```

## KEY NOTES FOR REVISION

- A business outcome, a user need and a component decision express different levels of purpose.
- Classify scope explicitly and keep assumptions owned and revisable.
- Be precise about successful, pending, unavailable and unknown results.
- State eligibility, duration and outcomes before deciding an SLO denominator.
- Throughput, burst shape, storage and traffic units constrain different resources.
- Authorize each record access, and test the denied case and data exposure.
- Trace priorities to concrete cases and record which evidence is actually executed.
- A passed check on an illustrative requirement document is not a deployment readiness claim.

Work through the [practice](practical-tasks.md), [five scenarios](scenarios.md), and [assessment](assessment.md).

## Sources

Verified on 2026-12-08 against [Gherkin's specification of scenarios and observable results](https://github.com/cucumber/docs/blob/main/content/docs/gherkin/reference.md), [OpenSLO's specification overview](https://github.com/OpenSLO/OpenSLO), and [OpenAPI 3.1.1 response and security contract specification](https://github.com/OAI/OpenAPI-Specification/blob/3.1.1/versions/3.1.1.md). Direct NASA Systems Engineering Handbook and Google SRE workbook pages returned HTTP tunnel 403. The chapter's case and thresholds are worked examples informed by the available sources and checked local code.
