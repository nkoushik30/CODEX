# Failure Handling practical task solutions

1. **Solution:** Propagate remaining deadline through calls and reserve response time; do not let each layer restart full timeout.
2. **Solution:** Retry only transient/idempotent operation within budget; classify validation/auth/business failures as terminal.
3. **Solution:** Use bounded exponential delay plus random jitter and cap attempts/total time.
4. **Solution:** Use idempotency key and durable result lookup so retries return original outcome.
5. **Solution:** Open after defined failure criteria, probe recovery gradually and ensure fallback is safe.
6. **Solution:** Partition pools/queues by criticality or tenant and set explicit concurrency limits.
7. **Solution:** Return explicit completeness/freshness status and omit only noncritical fields with safe defaults.
8. **Solution:** Use bounded retries, quarantine with diagnostic metadata and operator replay after repair.
9. **Solution:** Trace dependency graph, shed load, propagate deadlines and cap fanout/retry multiplication.
10. **Solution:** Define fencing, replication lag/data loss, promotion authority and client reconnection behavior.
11. **Solution:** State consistency/availability policy and isolate writes/reads safely rather than uncontrolled dual primary.
12. **Solution:** Inject controlled failure, capture expected signals, mitigation and recovery verification with rollback.
