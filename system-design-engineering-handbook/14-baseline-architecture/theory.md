# System Design Step 5: Create the Baseline Architecture

A baseline architecture is the simplest coherent design that satisfies clarified requirements and scale assumptions. It creates a reference for later bottleneck/reliability improvements. Add a component only to meet a stated need; each service, cache, queue and replica adds failure and operating cost.

## Constructing the baseline

Map actors and clients to an authenticated ingress/load balancer, application/service boundary, authoritative data store and external dependencies. Identify static/media delivery separately. Draw synchronous versus asynchronous flows, ownership and trust zones. For each use case, specify API call, state transition, transaction boundary, event and response. Mark where authorization occurs and how sensitive data is protected. Choose database based on access/transaction patterns and estimate capacity from prior step. Define one deployment topology appropriate to SLO/team maturity.

## Baseline properties

Specify consistency/freshness, idempotency, timeouts, rate limits, error contract, pagination, caching if needed and background work policy. A single relational database and stateless app tier may be the best initial design; split only when scale/ownership demands. Add a queue only where asynchronous processing or burst smoothing is needed. Caches are optional and need invalidation/freshness. Design backup/restore, health, logs/metrics/traces, rollout and security at baseline rather than bolting them on.

## Validation

Trace normal and failure workflows; check no state path lacks owner, retry path, or authorization. Reconcile estimates with chosen capacity. Identify top risks and validate via prototype/load/fault/security experiment. Record alternatives and why deferred. Keep a diagram plus a component table stating role, state, scaling axis, failure, SLO and owner.

## References

- [C4 model](https://c4model.com/)
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [Google SRE Workbook](https://sre.google/workbook/table-of-contents/)
