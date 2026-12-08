# Mandatory Structure for HLD Case Studies interview questions and answers

1. **Question:** What is system design interview?
   **Answer:** Structured reasoning about requirements, architecture, trade-offs and operations.

2. **Question:** Why clarify requirements?
   **Answer:** Prevents solving a different workload and guides architecture choices.

3. **Question:** What are functional requirements?
   **Answer:** User-visible behaviors/capabilities system must provide.

4. **Question:** What are nonfunctional requirements?
   **Answer:** Quality constraints such as latency, reliability, security and scale.

5. **Question:** What is a non-goal?
   **Answer:** Explicitly excluded behavior/scope.

6. **Question:** What is QPS?
   **Answer:** Queries/requests per second.

7. **Question:** How estimate average QPS?
   **Answer:** Total requests over time divided by duration.

8. **Question:** Why peak factor?
   **Answer:** Traffic is uneven and capacity must handle bursts.

9. **Question:** What is data grain?
   **Answer:** Meaning of one stored row/event/document.

10. **Question:** What is source of truth?
   **Answer:** Authoritative record for a data domain.

11. **Question:** What belongs in architecture diagram?
   **Answer:** Components, boundaries, stores, sync/async paths, trust and failure zones.

12. **Question:** What is sequence diagram?
   **Answer:** Ordered interactions for a workflow.

13. **Question:** What is partition key?
   **Answer:** Field used to distribute records/requests across shards.

14. **Question:** What is cache TTL?
   **Answer:** Maximum configured time a cache entry remains valid.

15. **Question:** What is SLI?
   **Answer:** Measured service indicator.

16. **Question:** What is failure mode?
   **Answer:** Way a component/system can deviate or stop functioning.

17. **Question:** What is RTO?
   **Answer:** Target time to restore service.

18. **Question:** What is RPO?
   **Answer:** Target maximum data loss.

19. **Question:** What is trade-off?
   **Answer:** Benefit in one quality with cost/risk in another.

20. **Question:** Why discuss alternatives?
   **Answer:** Shows requirement-driven decision rather than pattern memorization.

21. **Question:** What is trust boundary?
   **Answer:** Point where identity/data/authority assumptions change.

22. **Question:** What is observability plan?
   **Answer:** Signals, alert ownership and runbook needed to operate system.

23. **Question:** Why include cost?
   **Answer:** Architecture decisions affect resource spend and operational overhead.

24. **Question:** What is assumption?
   **Answer:** Unverified condition used to derive design.

25. **Question:** How finish an HLD?
   **Answer:** Summarize decision, risks, evidence and next validation steps.
