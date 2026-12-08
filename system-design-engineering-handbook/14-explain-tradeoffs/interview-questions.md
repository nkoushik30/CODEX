# Explain Trade-offs interview questions and answers

1. **Question:** What is a design trade-off?
   **Answer:** A benefit in one property with cost or risk in another.

2. **Question:** What makes a comparison fair?
   **Answer:** Same workload, assumptions, metrics and failure model across alternatives.

3. **Question:** Why distinguish availability and durability?
   **Answer:** Serving requests and preserving acknowledged data are different guarantees.

4. **Question:** How compare p95 latency?
   **Answer:** Measure representative end-to-end workload and report distribution with throughput and errors.

5. **Question:** What is an ADR?
   **Answer:** A concise record of architecture context, decision, alternatives and consequences.

6. **Question:** Why record assumptions?
   **Answer:** They shape conclusions and provide triggers when reality changes.

7. **Question:** How discuss uncertainty?
   **Answer:** Give ranges, confidence and a plan to test the most sensitive assumption.

8. **Question:** When prefer async processing?
   **Answer:** When work is long-running or decoupling helps and callers can accept pending state.

9. **Question:** What costs accompany microservices?
   **Answer:** Network failures, deployment, observability, data consistency and on-call/platform work.

10. **Question:** What is consistency trade-off?
   **Answer:** Freshness/coordination guarantees weighed against latency, availability and complexity.

11. **Question:** What is an availability target?
   **Answer:** Expected service-success proportion over a defined window and scope.

12. **Question:** What is RTO?
   **Answer:** Target time to restore service after disruption.

13. **Question:** What is RPO?
   **Answer:** Maximum targeted data loss measured in time.

14. **Question:** Why include rejected options?
   **Answer:** Clarifies alternatives and avoids repeating settled debates.

15. **Question:** What is a sensitivity analysis?
   **Answer:** Test how decision changes as uncertain inputs vary.

16. **Question:** What is cost per operation?
   **Answer:** Resource spend divided by useful completed workload, under stated accounting.

17. **Question:** What is cache invalidation risk?
   **Answer:** Stale or inconsistent values after source state changes.

18. **Question:** How compare SQL and key-value?
   **Answer:** Map required transactions and query patterns before comparing scale and latency.

19. **Question:** What does benchmark prove?
   **Answer:** Performance for its measured workload/environment only.

20. **Question:** How handle incompatible requirements?
   **Answer:** Make conflict explicit and ask decision owners to choose scoped priorities.

21. **Question:** What is a revisit trigger?
   **Answer:** Measurable condition that justifies reconsidering the recorded decision.

22. **Question:** Why use p99?
   **Answer:** It reveals tail latency affecting slow requests, hidden by averages.

23. **Question:** What belongs in consequences?
   **Answer:** Operational, security, data, cost and migration impacts of the choice.

24. **Question:** What is a reversible decision?
   **Answer:** A choice that can be changed with bounded cost and risk.

25. **Question:** How validate a trade-off?
   **Answer:** Run a controlled experiment with representative workload and explicit thresholds.
