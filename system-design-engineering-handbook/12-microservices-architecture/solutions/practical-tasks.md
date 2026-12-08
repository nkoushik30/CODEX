# Microservices Architecture practical task solutions

1. **Solution:** Use domain rules, change ownership, scaling/security need and transaction boundary.
2. **Solution:** Set one authoritative writer and expose APIs/events; prohibit hidden cross-service writes.
3. **Solution:** Choose composition/projection/warehouse from freshness, latency, volume and coupling needs.
4. **Solution:** Propagate deadline, bound retries, bulkhead and define partial/degraded response.
5. **Solution:** Expand schema, tolerate old/new versions, migrate consumers then contract.
6. **Solution:** Ensure independent release and rollback, observability, automation and on-call ownership.
7. **Solution:** Count services, dependencies, dashboards, SLOs, secrets and escalation effort.
8. **Solution:** Authenticate workload, authorize least privilege and rotate secrets/credentials.
9. **Solution:** Use useful saturation signals and avoid autoscaling beyond downstream capacity.
10. **Solution:** Set SLO, alert/runbook and dependency failure behavior per service.
11. **Solution:** Establish source of truth, backfill, dual-read/write policy, reconciliation and cutover.
12. **Solution:** Keep one deployable while enforcing module/data ownership until real independence justifies split.
