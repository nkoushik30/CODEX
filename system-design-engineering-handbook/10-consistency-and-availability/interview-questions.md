# Consistency and Availability interview questions and answers

1. **Question:** What is linearizability?
   **Answer:** Atomic operations in one order consistent with real-time precedence.

2. **Question:** What is sequential consistency?
   **Answer:** One order consistent with each process program order, not necessarily wall time.

3. **Question:** What does causal consistency preserve?
   **Answer:** Cause-before-effect order.

4. **Question:** What does eventual consistency promise?
   **Answer:** Convergence under conditions such as updates stopping and repair proceeding.

5. **Question:** What is read-your-writes?
   **Answer:** A session sees its own committed changes on later reads.

6. **Question:** What is an availability SLI?
   **Answer:** Successful eligible requests divided by defined eligible requests.

7. **Question:** How many minutes for 99.9% in 30 days?
   **Answer:** 43.2 minutes, using a time-based window.

8. **Question:** What does latency SLO add?
   **Answer:** A request must finish before a useful deadline to count as success.

9. **Question:** What is an error budget?
   **Answer:** Allowed unreliability implied by the SLO.

10. **Question:** What does CAP address?
   **Answer:** Consistency/availability tradeoffs during network partitions.

11. **Question:** Is CAP a choose-two menu?
   **Answer:** No; it describes behavior during partition and guarantees vary by operation.

12. **Question:** When do quorum sets intersect?
   **Answer:** Read quorum plus write quorum greater than replica count, with fixed membership.

13. **Question:** Does intersection alone guarantee linearizability?
   **Answer:** No; protocol, versions, membership and ordering matter.

14. **Question:** How does series dependency availability combine?
   **Answer:** Multiply component availabilities if failures are independent.

15. **Question:** Why is redundancy assumption-sensitive?
   **Answer:** Correlated/common-cause failures violate independence.

16. **Question:** What is a stale-read bound?
   **Answer:** A maximum allowed data age or replication lag.

17. **Question:** What is conflict resolution?
   **Answer:** A policy/workflow for concurrent incompatible updates.

18. **Question:** Why define guarantees per operation?
   **Answer:** Operations have different invariants, latency and availability needs.

19. **Question:** Why can a slow response count as failure?
   **Answer:** It arrives after the user/dependency deadline and is not useful.

20. **Question:** What is a failure domain?
   **Answer:** A boundary whose common failure disrupts components together.

21. **Question:** What can read-your-writes routing cost?
   **Answer:** Latency or availability if the authoritative replica is unreachable.

22. **Question:** Why document exclusions?
   **Answer:** They alter measured population and customer impact.

23. **Question:** Does uptime guarantee correctness?
   **Answer:** No; correctness and latency need separate measures.

24. **Question:** What does quorum helper calculate?
   **Answer:** Whether R+W>N.

25. **Question:** What does the helper omit?
   **Answer:** Correlation, protocol correctness, failover, latency and real outages.
