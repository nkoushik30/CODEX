# Queue/deque exercises

Learner status: Not Started. State the contract/invariant, normal/boundary traces and costs before coding; compare with independent slower models.

1. **FIFO representations:** implement shifting-array, linked and ring queues. Trace capacity3 offer1/2,poll,offer3/4; verify capacity0/1 and singleton linked reset.
2. **Deques/adapters:** expose both ring ends; implement FIFO using two LIFO stacks and LIFO using one FIFO queue. Explain interleaved transfers and sequence versus individual-operation costs.
3. **Priority/stream/scheduling:** output first unique after every event; implement shortest-available nonpreemptive scheduling with explicit ties/idle jumps. Compare with full rescans and FCFS on tasks(0,0,5),(1,1,3),(2,2,1).
4. **Monotonic windows:** derive max/min for[1,3,−1,−3,5,3,6,7],width3; prove expiry and dominance separately. Include equal values,width1/n and invalid widths.
5. **BFS frontiers:** prove FIFO shortest layers, initialize all sources together, compare with Floyd distances/direct grid scans. Demonstrate why same-end push/pop can fail first-discovery shortest distances.

[Separate worked answers](SOLUTIONS.md) · [Lessons](README.md)
