# Observability, load and service objectives

Metrics summarize distributions and change rates. Logs record selected events and traces show an operation's progression across boundaries. Add correlation through trace context and explicit service identity. Histograms enable percentile estimation and aggregation when compatible bucket schemes are used. Averaging per-instance p99 values can yield a misleading fleet p99. High-cardinality tags such as request IDs belong in traces or logs subject to privacy, while metric labels should be bounded.

Measure the user-facing request path and dependency causes independently. RED captures rate, errors and duration. Resource saturation and elapsed time split queue wait from execution. In load testing, open-loop arrivals expose queuing under a fixed workload, whereas closed-loop clients slow their offered traffic when responses slow. Closed-loop results can hide overload relevant to customers arriving independently. Record workload shape, environment, warmup, success and failure throughput and measured percentiles. Alert on error-budget burn and operational symptoms at useful windows with runbook actions.

## Interview and revision

Explain why p99 cannot be directly replaced by mean latency and how an alert can signal user harm while preserving investigation dimensions.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [OpenTelemetry signal overview](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/overview.md)
- [OpenTelemetry metric data model](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/metrics/data-model.md)
