# Observability

Observability combines metrics, logs and traces to answer operational questions and connect internal state to user impact. Telemetry must be correctly defined, complete, privacy-aware and owned. Dashboards with high volume but no decisions create noise.

## Signals

RED metrics cover request rate, errors and duration. USE covers resource utilization, saturation and errors. Histograms support latency distributions; use p95/p99 rather than averages alone. Logs need structured schema, severity, timestamps, correlation and redaction. Traces show causal spans across synchronous/asynchronous boundaries; propagate context through messages. Sampling should preserve important errors/slow paths and its bias must be understood.

## Cardinality and privacy

Keep metric dimensions bounded; do not label with user/request IDs. Use logs/traces for high-cardinality diagnostics under access and retention rules. Never emit tokens/secrets; minimize personal information and restrict exports. Monitor collector health, scrape gaps, dropped spans, ingestion lag and clock skew so telemetry loss cannot look like service health.

## Operational use

Dashboards answer user impact, scope, dependencies, recent changes and next action. Alerts route actionable SLO symptoms to owners/runbooks and use dedup/escalation. Background jobs include queue age, attempts, duration, DLQ and correlation. Review panels and alerts with responders.

## References

- [OpenTelemetry](https://opentelemetry.io/docs/)
- [Google SRE Monitoring](https://sre.google/sre-book/monitoring-distributed-systems/)
- [Prometheus metric types](https://prometheus.io/docs/concepts/metric_types/)
- [Grafana observability](https://grafana.com/docs/)
