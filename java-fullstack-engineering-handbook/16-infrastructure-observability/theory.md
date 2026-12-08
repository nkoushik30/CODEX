# Infrastructure and Observability for Java Services

Infrastructure as code (IaC) declares infrastructure in reviewable, repeatable form. Separate environments/state, restrict state access, pin providers/modules, review plans, detect drift and define import/destroy safeguards. Secret values must not leak into state, plans, logs or outputs. Modules need clear input/output contracts and versioning. Configuration management and IaC have different scopes but should share ownership and audit controls.

## Observability

Metrics are aggregated numeric time series; logs are discrete structured events; traces connect operations across services. Instrument request count, error, duration and saturation with low-cardinality dimensions. Avoid user IDs, order IDs or unbounded path labels in metrics. Logs need timestamp, severity, correlation/trace IDs, structured fields, redaction, access and retention. Traces need context propagation, sampling policy and privacy controls. Cardinality, sampling, ingestion and retention have cost and loss tradeoffs.

## SLI, SLO and alerting

An SLI measures user-relevant service behavior with precise numerator/denominator, eligible population, window and exclusions. An SLO is a target over a period. Error budget is tolerated unreliability; burn rate detects fast or slow budget consumption. Alert on actionable symptoms and user impact, with owner, runbook and paging policy. Avoid paging on every cause-level metric; dashboards support diagnosis. Java service signals include request latency/error, JVM heap/GC/thread pools, DB pools, queues and dependency saturation. Correlate but do not assume a single metric explains root cause.

## Operational lifecycle

Deploy instrumentation alongside code, validate telemetry in staging, establish baseline, check dashboards/alerts and test incident runbooks. Monitor data quality, clock skew, missing series and dropped spans. Define retention and access according to privacy/compliance. Use postmortems to improve system and response, not blame. Observe cost, availability and reliability across deployment changes. IaC rollbacks may not reverse data migrations; plan separately.

## References

- [OpenTelemetry](https://opentelemetry.io/docs/)
- [Google SRE: SLOs](https://sre.google/sre-book/service-level-objectives/)
- [Terraform state](https://developer.hashicorp.com/terraform/language/state)
- [Prometheus instrumentation practices](https://prometheus.io/docs/practices/instrumentation/)
