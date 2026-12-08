# Consistency and Availability assessment answer key

1. **Expected answer:** Atomic operations in one order consistent with real-time precedence.
2. **Expected answer:** One order consistent with each process program order, not necessarily wall time.
3. **Expected answer:** Cause-before-effect order.
4. **Expected answer:** Convergence under conditions such as updates stopping and repair proceeding.
5. **Expected answer:** A session sees its own committed changes on later reads.
6. **Expected answer:** Successful eligible requests divided by defined eligible requests.
7. **Expected answer:** 43.2 minutes, using a time-based window.
8. **Expected answer:** A request must finish before a useful deadline to count as success.
9. **Expected answer:** Allowed unreliability implied by the SLO.
10. **Expected answer:** Consistency/availability tradeoffs during network partitions.
11. **Expected answer:** No; it describes behavior during partition and guarantees vary by operation.
12. **Expected answer:** Read quorum plus write quorum greater than replica count, with fixed membership.
13. **Expected answer:** No; protocol, versions, membership and ordering matter.
14. **Expected answer:** Multiply component availabilities if failures are independent.
15. **Expected answer:** Correlated/common-cause failures violate independence.
16. **Expected answer:** A maximum allowed data age or replication lag.
17. **Expected answer:** A policy/workflow for concurrent incompatible updates.
18. **Expected answer:** Operations have different invariants, latency and availability needs.
19. **Expected answer:** It arrives after the user/dependency deadline and is not useful.
20. **Expected answer:** A boundary whose common failure disrupts components together.
21. **Expected answer:** Latency or availability if the authoritative replica is unreachable.
22. **Expected answer:** They alter measured population and customer impact.
23. **Expected answer:** No; correctness and latency need separate measures.
24. **Expected answer:** Whether R+W>N.
25. **Expected answer:** Correlation, protocol correctness, failover, latency and real outages.
26. **Expected answer:** A session does not later observe an older state than it saw before.
27. **Expected answer:** Averages can hide slow requests that harm users.
28. **Expected answer:** Name linearizability/session scope, acknowledgment, partition behavior and replica lag.
29. **Expected answer:** 43.2 minutes in a 30-day time-based month, subject to denominator/window assumptions.
30. **Expected answer:** Series multiplies independent availability; redundancy calculations require independence.
