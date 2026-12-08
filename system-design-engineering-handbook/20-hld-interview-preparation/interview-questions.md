# High-Level Design Interview Preparation interview questions and answers

1. **Question:** What is HLD round?
   **Answer:** Interview evaluating system-level architecture, scale, trade-offs and operation.

2. **Question:** How start an HLD?
   **Answer:** Clarify scope/users and functional/nonfunctional requirements.

3. **Question:** What is capacity estimate?
   **Answer:** Back-of-envelope computation of traffic/storage/compute from assumptions.

4. **Question:** Why simplify first?
   **Answer:** Establish understandable baseline before justified complexity.

5. **Question:** What is deep dive?
   **Answer:** Detailed analysis of one critical subsystem/path.

6. **Question:** How choose deep dive?
   **Answer:** Pick largest risk/bottleneck or interviewer priority.

7. **Question:** What is cache trade-off?
   **Answer:** Lower repeated read latency/load at cost of freshness/invalidation/complexity.

8. **Question:** What is queue trade-off?
   **Answer:** Decouple bursts/processing at cost of asynchronous state/retries/lag.

9. **Question:** Why state consistency?
   **Answer:** It determines read visibility and architecture choices.

10. **Question:** What is a hot key?
   **Answer:** Key receiving disproportionate load.

11. **Question:** How discuss reliability?
   **Answer:** Name SLI, fault domains, failure behavior and recovery.

12. **Question:** What is data ownership?
   **Answer:** Component authoritative for modifying/serving a data domain.

13. **Question:** What is end-to-end request path?
   **Answer:** Sequence from client through components to response.

14. **Question:** Why annotate sync/async?
   **Answer:** Shows latency and consistency boundary.

15. **Question:** What is interviewer collaboration?
   **Answer:** Use feedback and clarify priorities as design evolves.

16. **Question:** What is alternatives analysis?
   **Answer:** Compare viable choices against stated constraints.

17. **Question:** How handle changed scale?
   **Answer:** Recompute and identify architecture pressure points.

18. **Question:** What is acceptance criteria?
   **Answer:** Observable condition showing requirement is satisfied.

19. **Question:** What is a failure domain?
   **Answer:** Scope of components that can fail together.

20. **Question:** What is cost estimate?
   **Answer:** Approximate resource spend based on stated workload/pricing assumptions.

21. **Question:** What if you cannot finish?
   **Answer:** Prioritize core architecture, summarize and name remaining risk.

22. **Question:** What is whiteboard diagram?
   **Answer:** Visual map of components and flows used to communicate design.

23. **Question:** How present estimate uncertainty?
   **Answer:** Give range and sensitivity to assumptions.

24. **Question:** What is high-level API?
   **Answer:** Key request/event contract connecting major components.

25. **Question:** How end HLD interview?
   **Answer:** Summarize decisions, tradeoff, failure risks and validation.
