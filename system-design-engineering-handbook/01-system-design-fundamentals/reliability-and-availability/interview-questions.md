# Reliability and availability interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | Reliability versus availability? | Reliability concerns sustained correct behavior under specified conditions. Availability measures usable opportunities. | Assume a correct retry establishes continuous correctness. | How would you measure each for checkout? |
| 2 | What is data durability? | Preservation of committed data under a defined fault and retention model. | Infer persistence from a working endpoint. | What evidence proves a recovered acknowledgement? |
| 3 | What makes a design maintainable? | Resources, ownership, observability and safe procedures make changes and repairs practical. | Assess maintainability solely by adding replicas. | How can rollback time be measured? |
| 4 | What is fault tolerance? | Meeting the defined service contract during selected faults. | Claim it for unspecified faults. | Name an eligible degraded response. |
| 5 | How does resilience include recovery? | A resilient system contains impact, adapts and returns to acceptable operations. | Equate quick restart with restored user outcomes. | Which state checks are necessary? |
| 6 | What is redundancy for? | Additional independent resources can keep a required path working or replace failed capacity. | Locate every replica in one common fault domain. | What if routing itself fails? |
| 7 | What is a failure domain? | The scope affected together by a fault, such as a zone or deployment. | Count pods as distinct domains without placement evidence. | How can a regional credential dependency span zones? |
| 8 | What is a single point of failure? | Loss of a required component or dependency disables the critical user path. | Inspect compute only. | Trace a shared identity outage. |
| 9 | What makes an SLI actionable? | An unambiguous outcome, eligibility denominator, observation point and time window. | Use HTTP 200 alone for correctness. | How do you handle attempts missing at ingress? |
| 10 | What is an SLO? | The target for a specified indicator in a defined time window. | State 99.9% without a metric or window. | Which deadline defines good checkout? |
| 11 | What is an SLA? | An agreement defining covered obligations, evaluation and consequences. | Copy the internal SLO directly into reporting. | How can windows or exclusions differ? |
| 12 | What is an error budget? | The allowed portion or count of bad outcomes under the objective. | Round a whole-event allowance up. | How do 200 eligible and one failure behave? |
| 13 | What is budget burn rate? | Observed bad fraction divided by allowed bad fraction. | Divide remaining requests by time and call it relative burn. | How interpret twice the target bad rate? |
| 14 | Why use two alert windows? | A short window detects fast consumption while a longer window can confirm sustained impact. | Use thresholds with no action owner. | What creates noisy alerts at low traffic? |
| 15 | How handle no observations? | The observed ratio is undefined, with separate evidence for silence or dropped telemetry. | Compute 100% when denominator is zero. | What signal detects missing coverage? |
| 16 | When do time and request percentages differ? | Request volume is uneven and boundary/eligibility can differ. | Multiply time downtime by average RPS and assume exact failures. | How can peak outages magnify budget impact? |
| 17 | How calculate overlapping outage time? | Clip to the chosen window, then measure the union of intervals. | Sum alert durations with repeated overlap. | What if an outage begins before the window? |
| 18 | What does the repair model assume? | Alternating usable and repair intervals with stable finite means. | Use a failure-start interval and add its included repair again. | Which start and end mark repair? |
| 19 | Can an MTTR average hide harm? | A small number of extreme recoveries can be obscured by a mean. | Replace detailed impact with one average. | What percentiles or incident details matter? |
| 20 | What limits serial path availability? | Every necessary component must be usable. The intersection is bounded by each marginal probability. | Multiply correlated probabilities as though independent. | How do you estimate conditional dependency? |
| 21 | When do parallel replicas improve availability? | A replica can serve alone, placement and routing survive, and their failures are sufficiently independent under stated assumptions. | Ignore surviving capacity or shared dependencies. | What's the availability ceiling with a 98% required shared path? |
| 22 | What can a PodDisruptionBudget limit? | Selected voluntary disruptions through eviction constraints. | Assume it prevents zone failure or controls every rollout. | What additional protections should be tested? |
| 23 | What changes with synchronous replication? | Specified acknowledgement requirements can reduce loss, while unavailable required replicas can reduce write availability. | Assume zero data loss across any disaster. | What configuration and failure model describe the guarantee? |
| 24 | What is RTO? | Maximum acceptable time from defined impact to usable service. | Measure startup completion without verifying outcomes. | Which checks must precede reopening? |
| 25 | What is RPO? | Maximum permissible age or loss gap of restored state at impact. | Use the restore duration as data loss time. | Can a recovery meet one objective and miss the other? |
