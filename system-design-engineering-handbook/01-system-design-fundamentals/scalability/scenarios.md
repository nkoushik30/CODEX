# Five scalability scenarios

Use the [scale model](lab/scale_lab.py) as a scratch tool and the [reference solutions](solutions/scenarios.md) after solving. Nothing here requires AWS provisioning or public load tests.

1. **Enrollment surge.** Campus enrollment traffic triples in 2 seconds, but replicas take 40 seconds to become ready. Design prescaling, backlog or reject policy, readiness and a customer status. Estimate worst-case new queued items for a fixed arrival level before additional capacity arrives.
2. **Replica lag during a sale.** Operations moves purchase availability checks from primary to asynchronous read replica. Stale counts contribute to incorrect confirmation. Separate display from commitment and build a failure test for delayed replication and node restart.
3. **Storage shuffle.** Object metadata is sharded by tenant, with one tenant accounting for 60% of traffic. The storage team adds two uniform buckets. Model why that may not move the hot-tenant bound. Compare partitioning by stable record ID, tenant quotas and planning for rebalancing traffic.
4. **Queue scale-out incident.** Scaling from 3 to 9 consumers in a three-partition group fails to improve oldest pending age. State evidence for assignment, per-key load, consumer cost and shared DB saturation. Propose one safe change and how to retreat from it.
5. **Diminishing cost return.** A team wants 32 versus 8 workers on a fixed job with serial fraction 0.25 and a tight budget. Compute ideal runtime, speedup, worker costs, and one measured signal that would change the decision.
