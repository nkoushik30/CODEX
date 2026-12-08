# System concurrency assessment key

1. Outcome depends on uncontrolled operation ordering.
2. Indivisible for relevant observers for a defined state transition.
3. Two readers fetch same balance, each adds one and writes identical incremented value.
4. Lock before operation versus update by version and detect conflict.
5. Duplicate attempt has same intended business effect.
6. Prevent crash window where one exists without the other.
7. Server may have applied operation despite no response.
8. Time-bounded ownership; expired holder may resume unless downstream rejects it.
9. Stale owners' writes after a newer lease token is issued.
10. L=λW in stable conditions using average rates/time/work.
11. Queue delay and tail latency grow as arrival approaches capacity.
12. Regulate/reject intake based on capacity.
13. Bound memory, queue delay and dependency load.
14. Remote slowness/failure can hold locks and amplify contention.
15. Apply update only if stored version matches value read.
16. Immediate repeats collide and generate more work/traffic.
17. Equivalent outcome to a serial ordering, subject to DB semantics and possible aborts.
18. Replicas converge under quiescence/assumptions; reads may be stale.
19. Clock skew/uncertainty and concurrent events break strict total order.
20. Coordinate workers with barriers/latches and assert invariants.
21. Crash between writes, response, publish/ack, restart/replay and reconciliation.
22. Disproportionately popular key causes serialization/contention.
23. Lock wait, conflict/retry rates, queue age and latency by key.
24. One process's threads while that process runs.
25. It disappears; no durable recovery.
26. Specify accept/reject/authority/conflict policy and recovery semantics.
27. Protect healthy components from overload collapse.
28. In-process serialized increments, duplicate suppression and concurrent total.
29. Threads and one live process only; no process crash, durable store or network partition.
30. Passing unit checks plus database durability, multi-process races, failure injection, load/latency and recovery evidence. The local mutex is not distributed evidence.
