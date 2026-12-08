# Requirements, scalability, performance and capacity

## From requests to engineering contracts

Separate business outcomes, user journeys, functional rules, operating objectives and imposed constraints. A reservation service must never confirm stock it cannot allocate. A latency objective must state the population, threshold and window. For example, at least 99% of valid reservation attempts complete within 250 ms over 28 days at projected traffic. Specify whether infrastructure errors count in both the latency and success signals. Excluding every failed request from the latency signal can hide outages. Document assumption owners and the tests that could falsify assumptions.

Classify reliability measures separately. Availability is the fraction of eligible service requests or time that meet the definition of service. Durability describes whether accepted records survive defined failures. Recoverability describes how service and state are restored. For a time based target of 99.9% over 30 days, the budget is `30 × 24 × 60 × 0.001 = 43.2 minutes`. A request based target uses request counts in its denominator. RTO measures recovery time and RPO measures how far recovered state may trail the failure. Neither alone proves accepted stock survived.

## Scale with units and evidence

Sizing starts with daily actions and burst shape. If 180,000 users make 6 requests/day, average load is `1,080,000 / 86,400 = 12.5 requests/s`. A 12× burst gives 150/s. At a mean elapsed time of 80 ms in a stable boundary, Little's Law gives 12 requests on average. It makes no percentile guarantee. If a fixed 20% of work is serial, Amdahl's ideal speedup at 8 workers is `1 / (0.2 + 0.8/8) = 3.33`, even without coordination overhead. Scaling up adds resources to a machine. Scaling out adds parallel owners or replicas and introduces routing and state decisions. Measurements of per-key lock wait, connection queueing and saturation tell you which boundary to change.

## Interview and revision

Explain why a service can have healthy mean response time and poor tail latency. Use a slow minority, queue buildup and a separate p95 or p99 SLI. State your window and sampling policy before interpreting a dashboard.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [OpenTelemetry metric data model](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/metrics/data-model.md)
