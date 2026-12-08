# Mandatory Structure for Every HLD Case Study

Use the same complete structure for every high-level design case so reviewers can compare reasoning and identify missing evidence. A diagram alone does not demonstrate requirements, capacity, reliability, security or operations.

## Required sections

1. **Problem and scope:** user stories, functional requirements, nonfunctional targets, constraints and non-goals.
2. **Assumptions and estimates:** read/write QPS, peak factor, storage growth, bandwidth, retention and capacity headroom with formulas.
3. **API and data model:** core endpoints/events, entities/grain, indexes, partition keys, invariants, idempotency and ownership.
4. **High-level architecture:** components, sync/async paths, data stores, trust boundaries and external dependencies.
5. **Critical workflows:** sequence for primary read/write, consistency point, retries/timeouts, partial failure and response.
6. **Scaling and bottlenecks:** traffic growth, hot keys, caches, partitioning, replication, queues and capacity.
7. **Reliability:** SLI/SLO, failure modes, degraded behavior, recovery objectives, backup/failover and validation.
8. **Security/privacy:** identity/authorization, sensitive data, encryption, secrets, abuse, audit and incident response.
9. **Observability/operations:** metrics/logs/traces, alerts/owners, dashboards, runbooks, deployment and rollback.
10. **Cost and trade-offs:** resource cost assumptions, alternatives, consequences, residual risks and revisit triggers.
11. **Validation plan:** highest-risk experiment, acceptance criteria, evidence status, owner and next steps.

## Communication method

Lead with requirements. Draw the simplest architecture satisfying them. Walk a critical request through it, then stress scale and one failure at a time. State where data is authoritative, what can be stale, and what the user sees during degradation. Distinguish estimates from measurements and design from implementation.

## References

- [System Design Primer](https://github.com/donnemartin/system-design-primer)
- [C4 model](https://c4model.com/)
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [Google SRE Book](https://sre.google/sre-book/table-of-contents/)
