# Phase 9 — Monitoring, logging and observability

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-9--monitoring-and-observability) for metrics, logs, traces, SLOs, burn rates and incident examples.

Monitoring checks known signals; observability helps infer internal behavior from outputs. Metrics are numeric time series, logs are event records, and traces connect spans across a request path. Use all three with context, correlation IDs and privacy controls.

The four golden signals are latency, traffic, errors and saturation. RED focuses on rate, errors and duration for services; USE focuses on utilization, saturation and errors for resources. Prometheus scrapes metrics and evaluates PromQL rules; Alertmanager routes/deduplicates notifications; Grafana presents dashboards. CloudWatch provides AWS metrics/logs/alarms and Logs Insights query capability. OpenTelemetry standardizes telemetry generation/export; X-Ray is an AWS tracing service. Fluent Bit and Loki can support log collection/storage.

Good alerts represent user impact or actionable risk, have an owner and runbook, and avoid duplicate pages. Dashboards should answer operational questions, not merely display every metric. Set retention and sampling intentionally; telemetry can expose sensitive data and incur storage/query costs.

## Practical assessment

Instrument one service, define one SLI and an SLO window, create a dashboard and page only on actionable symptoms. Simulate elevated latency and show how logs/metrics/traces narrow the cause.

## References

Prometheus: <https://prometheus.io/docs/> · Grafana: <https://grafana.com/docs/> · OpenTelemetry: <https://opentelemetry.io/docs/> · CloudWatch: <https://docs.aws.amazon.com/AmazonCloudWatch/latest/monitoring/WhatIsCloudWatch.html>
