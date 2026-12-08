# Distributed Systems Interview Preparation assessment answer key

1. **Expected answer:** Operations appear to take effect atomically in a real-time-consistent total order.
2. **Expected answer:** Operations appear in one total order preserving each process order, not necessarily wall-clock.
3. **Expected answer:** Causally related operations are observed in causal order.
4. **Expected answer:** Replicas converge if updates stop and propagation succeeds.
5. **Expected answer:** Minimum replica acknowledgments for an operation.
6. **Expected answer:** Read/write sets overlap so a read can observe acknowledged update under assumptions.
7. **Expected answer:** Monotonic term distinguishing leadership generations.
8. **Expected answer:** Monotonic token preventing stale owner writes.
9. **Expected answer:** Multiple nodes independently act as authoritative leader.
10. **Expected answer:** Replica reconciliation process.
11. **Expected answer:** Temporary storage/forwarding of writes for unavailable replica.
12. **Expected answer:** Reconcile stale replica during read.
13. **Expected answer:** Causal version metadata identifying concurrent updates.
14. **Expected answer:** Repeated delivery does not duplicate logical side effect.
15. **Expected answer:** Messages may repeat but are retried until acknowledged under assumptions.
16. **Expected answer:** Effectively one logical outcome through transactional/idempotent design, not simple broker guarantee.
17. **Expected answer:** Coordinator protocol asking participants to prepare then commit/abort.
18. **Expected answer:** Sequence of local transactions with compensating actions.
19. **Expected answer:** Persist business state and event in one local transaction then publish.
20. **Expected answer:** Field assigning records to shard/partition.
21. **Expected answer:** Partition disproportionately loaded.
22. **Expected answer:** During network partition, distributed data service cannot guarantee both consistency and availability in the classic model.
23. **Expected answer:** Partition trade-off plus latency/consistency trade-off otherwise.
24. **Expected answer:** Bound distributed work and prevent expired requests consuming capacity.
25. **Expected answer:** Mechanism suspecting node failure based on incomplete network evidence.
26. **Expected answer:** Define linearizable, sequential, causal and eventual guarantees with a concrete read/write sequence and client expectations.
27. **Expected answer:** Calculate replica/read/write quorum intersection and discuss partitions, stale reads, availability and repair.
28. **Expected answer:** Balance data/load locality with hot-key risk, ordering invariant and rebalancing cost.
29. **Expected answer:** State term/epoch, quorum, fencing, lease/clock assumptions and stale leader behavior.
30. **Expected answer:** Use stable event ID, idempotent consumer/inbox, durable effect and offset/ack ordering.
