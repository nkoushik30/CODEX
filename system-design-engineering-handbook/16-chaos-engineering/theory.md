# Chaos Engineering

Chaos engineering uses controlled experiments to test resilience hypotheses and expose unknown dependencies. It is not random failure for spectacle. Begin with user-facing steady state, explicit fault, small blast radius, observable controls and independent stop mechanism.

## Experiment design

State the hypothesis: under a defined failure, which user SLI should remain within what bound, and what recovery action should occur? Identify preconditions, target, duration, telemetry, communications, owner and abort conditions. Start isolated or with a small cohort. Protect data integrity and authorization as hard constraints. Include an out-of-band kill switch that does not depend on the component under test.

## Faults and controls

Test latency, packet loss, process/zone loss, dependency outage, resource exhaustion, stale replica and backup restore. Validate timeout/deadline, retry, isolation, load shedding, failover, alert and recovery. Watch user outcomes alongside infrastructure telemetry. Stop on safety guardrail breach; restore baseline and verify steady state.

## Learning and governance

Capture actual impact, surprise dependencies, recovery time and whether control worked. Preserve evidence and communicate. Convert findings into owned corrective actions, update runbooks and rerun tests. Production experiments require change controls, scope limits and customer-risk review; staging evidence has environmental limits.

## References

- [Principles of Chaos Engineering](https://principlesofchaos.org/)
- [AWS Fault Injection Service](https://docs.aws.amazon.com/fis/latest/userguide/what-is.html)
- [Gremlin chaos engineering guide](https://www.gremlin.com/community/tutorials/chaos-engineering)
- [Google SRE Workbook: Testing for Reliability](https://sre.google/workbook/testing-reliability/)
