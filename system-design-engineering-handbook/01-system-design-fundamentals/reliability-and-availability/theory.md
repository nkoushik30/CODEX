# Reliability, availability and recovery

**Prerequisites** include [requirements](../requirements-engineering/theory.md) and [performance](../performance/theory.md). **Outcome** is to define a user-visible SLI, compute a bounded budget, identify shared dependencies, and judge a restore against both time and data objectives. Use integer ticks or exact fractions for the modeled examples. Production signals also need clear windows, usable instrumentation, enough traffic and procedures for censored observations.

## State the property and failure model

| Property | Operational question | Checkout example |
|---|---|---|
| Reliability | Does the system keep operating correctly over the required interval under specified conditions? | An accepted order produces exactly one charge and remains trackable throughout the workflow. |
| Availability | Can an eligible user obtain an acceptable result when needed? | Confirm a valid checkout within two seconds, measured at the agreed boundary. |
| Durability | Does committed state survive the specified failures over its retention period? | An acknowledged order survives a specified zone loss and remains recoverable. |
| Maintainability | Can operators safely diagnose, repair and change the system within a practical time? | Identify a bad rollout and rehearse rollback with clear ownership. |
| Fault tolerance | Can the service continue within its contract during a specified fault? | Route to healthy instances in another zone if they have sufficient headroom. |
| Resilience | Can the service adapt, contain harm and recover from a disturbance? | Admit less optional work during overload, then restore normal service deliberately. |
| Redundancy | Which resources participate in a replacement or parallel path? | Keep a second zone with replicas, routable capacity and independently reachable credentials. |
| Recoverability | Can operators reconstruct usable service and state within tested limits? | Restore a backup and logs, verify receipts, and reconcile ambiguous payments before reopening. |

A fast 200 response may confirm the wrong basket, so it can count as a bad outcome under a correctness-aware SLI. A durable store can be inaccessible during a partition, while a reachable endpoint may have lost acknowledged updates during failover. Define permitted degraded behavior, such as continuing product browsing while checkout is closed. Track each consequential journey with its own target and distinguish optional loss from failed confirmation.

## From indicator to budget

A **service level indicator** (SLI) is a measured result with units, a source of truth, a time window and eligibility rules. The checkout request SLI can be `good eligible confirmations / all eligible checkout attempts` within a rolling 30 days. Count each attempt at the boundary once under a documented identity rule. Treat eligible server errors, deadline misses and incorrect confirmations as bad. Document how client cancellation, retransmission, test traffic, and missing evidence affect both numerator and denominator. For a distinct user-observed SLI, capture timeout and DNS failures outside the service, which might never reach server logs. Avoid reclassifying measured failures by editing the eligibility definition mid-incident.

A **service level objective** (SLO) is a target for an SLI within a window. For this case use at least 99.9% good checkouts over a rolling 30 days. The **service level agreement** (SLA) is an agreement with specified scope, measurement rules and consequences such as service credits. It may use a calendar month, another definition of outage or different exclusions. Internal and contractual results must be computed using their own definitions. A point observation or demo result does not establish either commitment.

A request-count error budget allows `floor(eligible × (1−SLO))` bad requests in the observed window. With 10,000 eligible and 20 bad, availability is 99.8%, the allowance is 10, the remaining budget is −10, and relative burn is `0.002 / 0.001 = 2`. Multiply or compare ratios in common units. A 2× burn over a short window describes that observed rate, not a forecast unless traffic and failure distribution persist. Select alert windows and thresholds based on how quickly the budget can be depleted and how quickly the team can respond. Pair fast and slow windows to distinguish acute harm from persistent erosion. With no eligible requests the observed ratio is undefined. Mark it accordingly and investigate missing telemetry or lack of traffic. A target of 100% has zero allowance and an undefined relative burn denominator, although compliance can still be evaluated when there are requests. Document whether exhausting the budget pauses risky launches and identify the recovery work and exceptions.

## Time availability and repair

Time availability is `usable observed duration / total observed duration`. Define the probe, cadence and usability test. Compute outage duration from the union of intervals and clip to the window. In the lab, overlapping outages [50,75) and [60,85) have length 35 over 1,000 ticks, so availability is 96.5%. An interval under heavy traffic can cost many more eligible outcomes than an equal-duration overnight interval. Request and time SLOs answer distinct questions.

| Time objective | Unusable allowance in a 30-day window |
|---|---:|
| 99% | 432 minutes |
| 99.9% | 43.2 minutes |
| 99.99% | 4.32 minutes |
| 99.999% | 0.432 minutes, about 26 seconds |

For a simple repairable system with alternating uptime and recovery periods, long-run availability under stable finite mean cycle lengths is `mean uptime / (mean uptime + mean recovery)`. If the mean uptime is 999 hours and mean recovery is one hour, the modeled time availability is 99.9%. The phrase **mean time between failures** (MTBF) sometimes means mean operational time to the next failure and sometimes includes repair as elapsed time between failure starts. Label the numerator explicitly and avoid adding repair twice. **Mean time to recovery** (MTTR) in this chapter runs from impact onset to restored usable service. Record detect, mitigate and restore timestamps separately, and choose percentiles or episode details when a mean hides long downtimes. Improving detection and rollback can improve observed availability even when incidents still occur. This approximation assumes repeatable operating conditions and does not directly predict a request-weighted percentile or incident correlations.

## Dependency paths and high availability

A single point of failure is a component or dependency whose loss takes the critical path down. A failure domain is a fault boundary, such as an instance, zone, region, shared deployment or identity provider. Drawing a second app server only addresses some failures. Check routing, write quorum, identity, discovery, key access, operational access and change rollout as shared paths. High availability combines measured recovery or continued service, spare capacity, reliable routing and isolated fault domains. Verify traffic can reach survivors and they can take over without forcing unacceptable overload. Include failures during failover and maintenance.

```mermaid
flowchart LR
    C[Checkout client] --> E[Edge and routing]
    E --> A[App replica in zone A]
    E --> B[App replica in zone B]
    A --> D[Shared write and identity path]
    B --> D
    D --> L[Recoverable checkout records]
```

Under the lab's assumption that each app has conditional availability 0.99 and their failures are independent given the shared path is up, app-layer probability of at least one available is `1−0.01² = 0.9999`. With shared path availability 0.98 and the shared path required, the end-to-end modeled availability is `0.98 × 0.9999 = 97.9902%`. It is bounded by 98%. Do not multiply marginal probabilities if the factors are correlated. Two replicas in separate zones can still share a bad rollout, a regional datastore or upstream throttling. Estimate conditional outcomes or use observed failure data when possible. Isolate changes, rehearse dependency failure, and measure observation at checkout. If reads and writes have different success paths, measure them separately.

A Kubernetes PodDisruptionBudget limits selected voluntary disruptions through the eviction mechanism. Involuntary disruptions can consume an allowance but are not prevented by a budget. Deploying across zones requires placement and capacity evidence in addition to eviction policy. In a PostgreSQL standby design, asynchronous completion can leave acknowledged writes absent after failover. Synchronous settings can reduce the acknowledged loss window within their promised failure model, while failures on the required replication path can delay or block commits. Verify configured commit and acknowledgement semantics, quorum placement, fencing and fallback consequences. [Kubernetes disruptions](https://github.com/kubernetes/website/blob/release-1.34/content/en/docs/concepts/workloads/pods/disruptions.md) · [PostgreSQL high availability](https://github.com/postgres/postgres/blob/REL_17_STABLE/doc/src/sgml/high-availability.sgml)

## Recovery test and design decision

A **recovery time objective** (RTO) sets the maximum elapsed time from the defined start of impact to usable service. A **recovery point objective** (RPO) sets the maximum age of restored data at the impact point. In the lab an incident begins at tick 30, service is usable at 45, and the restored checkpoint is tick 24. The elapsed recovery is 15 ticks and passes RTO 15. The state gap is six ticks and fails RPO 5. State validation after the restore should confirm the operation log, restore point, consistent state across dependencies and expected acknowledgement guarantees. Include time spent verifying, fencing a stale writer and warming critical capacity before declaring the service usable. Estimate affected records from actual write evidence where available. Replica failover and recovery from corruption have different failure models. Independent versioned backups and tested restore procedures protect states that replication might overwrite.

For the modeled checkout case, the first design change should address the 98% shared critical path if the fault study confirms it dominates. Evaluate separate recovery or independent paths, preserve transactional acknowledgement semantics, and exercise a synthetic recovery with proofs for time, data and capacity. Use request budget evidence to prioritize the user-visible impact. These calculations support design reasoning and do not establish real availability or backup durability.

From `lab`, run `python reliability_lab.py` and `python -m unittest discover -s tests -v`. Recompute each result using [the model](lab/reliability_lab.py), then perform [the tasks](practical-tasks.md) before looking at the solutions.

## Sources

Checked 2026-12-08 against primary project documentation and the deterministic lab. Direct Google SRE workbook pages were inaccessible in the execution environment. [OpenSLO SLI and objective examples](https://github.com/OpenSLO/OpenSLO/blob/main/README.md) · [Kubernetes disruption behavior](https://github.com/kubernetes/website/blob/release-1.34/content/en/docs/concepts/workloads/pods/disruptions.md) · [PostgreSQL replication and high availability](https://github.com/postgres/postgres/blob/REL_17_STABLE/doc/src/sgml/high-availability.sgml)
