# Metrics and Monitoring

Metrics are only meaningful with precise event boundaries, units, labels and denominators. Request rate, error rate and latency are often paired with resource saturation and queue behavior. SLO queries should be tested against raw event examples, and dashboards should show sample volume and missing telemetry.

## Types and dimensions

Counters count events; gauges represent current values; histograms record distributions such as latency. Use consistent units and monotonic semantics. Labels should be bounded (route, status class, region), not request/user ID. High detail belongs in protected logs/traces. Track series cardinality, ingestion cost and telemetry completeness.

## SLI/SLO and alerting

Define good/eligible event, denominator, time window and exclusions. A ratio must not hide excluded failures. Show target, error budget and burn rate alongside sample count and cohort. Alert on actionable sustained user impact; define missing-data policy and monitor collector gaps separately. Queue depth/age and service rate reveal backlog risk. Dedupe related alerts and assign owner/runbook.

## Validation

Validate units, label cardinality, counter resets, histogram buckets and time windows. Compare queries to raw events and preserve release/cohort dimensions for rollouts. Review dashboards and alerts based on actual on-call decisions.

## References

- [Prometheus data model](https://prometheus.io/docs/concepts/data_model/)
- [Prometheus metric types](https://prometheus.io/docs/concepts/metric_types/)
- [Google SRE Workbook: Alerting on SLOs](https://sre.google/workbook/alerting-on-slos/)
- [OpenTelemetry metrics](https://opentelemetry.io/docs/concepts/signals/metrics/)
