# Design Monitoring and Operations

Operations design should make user impact visible, guide safe action and prove recovery. Instrumentation that creates dashboards without ownership or decisions increases noise rather than reliability.

## SLIs, SLOs and alerts

An SLI defines a measurable event and good/total criteria, source, aggregation and scope. An SLO adds a target and window; the implied error budget supports release and incident policy. Burn-rate alerts detect rapid budget consumption over short and longer windows. Page on urgent, actionable symptoms with a clear owner and runbook; use tickets for nonurgent trends. Rate, errors, duration, saturation, dependency health and synthetic user journeys complement one another.

## Telemetry and response

Metrics support aggregation and trends; avoid unbounded cardinality such as raw user IDs. Logs need structured fields, access control, redaction and retention. Traces connect request work across services; propagate context while excluding secrets and unnecessary sensitive attributes. Dashboards should answer operational questions: user impact, affected scope, recent change, dependency and safe mitigation. Assign ownership and remove stale panels.

Runbooks describe symptoms, impact, safe diagnostics, mitigation, escalation, rollback and verification. Distinguish readiness from liveness so dependencies do not trigger restart storms. Canary health checks compare rollout cohorts with explicit stop/rollback thresholds. Incident records preserve timeline, customer impact, decisions and recovery evidence. Blameless reviews identify systemic contributing conditions and assign tracked corrective work.

## References

- [Google SRE: Monitoring distributed systems](https://sre.google/sre-book/monitoring-distributed-systems/)
- [Google SRE: Alerting on SLOs](https://sre.google/workbook/alerting-on-slos/)
- [OpenTelemetry](https://opentelemetry.io/docs/)
- [AWS Well-Architected Operational Excellence](https://docs.aws.amazon.com/wellarchitected/latest/operational-excellence-pillar/welcome.html)
