# Replication practical task solutions

1. **Expected approach:** Define latency/durability/partition tradeoff and acknowledgment point.
2. **Expected approach:** Pass commit position token and wait for follower apply or route to primary.
3. **Expected approach:** Define maximum accepted data-loss window and verify async lag against it.
4. **Expected approach:** Define recovery target and measure detection, promotion and traffic restoration.
5. **Expected approach:** Use epochs/fencing tokens validated by the storage resource.
6. **Expected approach:** Replicas copy current changes; backups need independent retention and restore path.
7. **Expected approach:** Track lag, apply queues/errors, divergence, failover and resync duration.
8. **Expected approach:** Choose an eligible replica whose applied offset meets the requested freshness bound.
9. **Expected approach:** Detect concurrent versions and define domain merge or explicit resolution.
10. **Expected approach:** Exercise promotion, client routing, stale writes, data-loss window and rollback under controlled conditions.
11. **Expected approach:** Compare acknowledged commit position with durable remote apply and declare semantics.
12. **Expected approach:** It routes on synthetic positions; it is not a database stream or durability proof.
