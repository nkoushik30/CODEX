# Site Reliability Engineering

SRE applies software engineering, measurement and explicit risk decisions to service operations. Reliability work competes with feature work; service level objectives and error budgets make that trade-off visible rather than treating reliability as unlimited or subjective.

## SLOs and error budgets

Define user-relevant SLIs and SLO window/target. The error budget is the allowed unreliability. An agreed policy states how releases change when budget is healthy, burning or exhausted, with decision ownership and exceptions. SLOs must cover correctness/durability where users care, not only availability.

## On-call and toil

Sustainable on-call requires clear service ownership, escalation, handoff, runbooks and healthy rotation. Track repetitive operational toil and automate safe tasks while retaining verification. Reduce recurring toil by fixing root system causes. Monitor operational load to avoid burnout and reliability decline.

## Incidents and learning

Use incident command roles, status cadence and decision log. Postmortems document impact, timeline, detection/response, contributing conditions and owned actions without blame. Track action completion and verify effect. Review near misses, SLO validity and user expectations regularly; reliability investment should target measured risk.

## References

- [Google SRE Book](https://sre.google/sre-book/table-of-contents/)
- [Google SRE Workbook](https://sre.google/workbook/table-of-contents/)
- [DORA metrics](https://dora.dev/guides/dora-metrics/)
- [PagerDuty incident response guide](https://response.pagerduty.com/)
