# Phase 11 — SRE and production engineering

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-11--sre-and-production-engineering) for SLOs, incidents, capacity, resilience, backups and runbooks.

Site Reliability Engineering applies software engineering to service operation and reliability. A service-level indicator (SLI) measures user-relevant behavior; an SLO defines a target over a window; an SLA is an external agreement with consequences. Error budgets make the trade-off between release speed and reliability explicit. Choose indicators that reflect successful user journeys, not only infrastructure uptime.

Incident response needs clear severity, an incident commander, communication channel, timeline, mitigation owner and follow-up. Restore service before pursuing a perfect root cause. Blameless postmortems describe impact, contributing conditions, detection and prevention actions without assigning personal fault. Runbooks should state triggers, evidence, safe steps, rollback and escalation.

Capacity planning considers demand, saturation, headroom and scaling delay. Load tests model expected traffic; stress tests find limits; chaos experiments validate hypotheses in controlled scope. Circuit breakers, timeouts, retries, rate limits and graceful degradation reduce cascading failure when correctly designed.

Disaster recovery defines RPO/RTO and tests backups and restoration. Multi-AZ and multi-region designs improve some failure modes but add cost, replication complexity and operational burden. Fault Injection Service should be used only in isolated, approved experiments with guardrails.

## Practical assessment

Write an SLO, alert/runbook, incident timeline and postmortem for a simulated dependency outage. Restore from a backup in a nonproduction environment and measure actual recovery time.

## References

Google SRE books: <https://sre.google/books/> · AWS Reliability Pillar: <https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html> · AWS Fault Injection Service: <https://docs.aws.amazon.com/fis/latest/userguide/what-is.html>
