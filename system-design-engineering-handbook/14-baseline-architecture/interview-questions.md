# Create the Baseline Architecture interview questions and answers

1. **Question:** What is baseline architecture?
   **Answer:** Simplest coherent design meeting stated requirements and assumptions.

2. **Question:** Why start simple?
   **Answer:** Provides reference and avoids unnecessary failure/operational complexity.

3. **Question:** What is component table?
   **Answer:** Roles, state, scaling, failure, owner and SLO summary.

4. **Question:** What is authoritative store?
   **Answer:** Canonical owner of state updates.

5. **Question:** What is trust boundary?
   **Answer:** Place where identity/permission/data assumptions change.

6. **Question:** What is synchronous path?
   **Answer:** Request waits for dependent result before response.

7. **Question:** What is asynchronous path?
   **Answer:** Work proceeds independently after durable acceptance.

8. **Question:** When add a queue?
   **Answer:** Need async decoupling, burst buffer or durable background work.

9. **Question:** When add cache?
   **Answer:** Measured repeated reads justify latency/load gain under explicit freshness contract.

10. **Question:** What is stateless app tier?
   **Answer:** No durable request/session state confined to individual instance.

11. **Question:** Why include auth in baseline?
   **Answer:** Security is architectural flow requirement, not late add-on.

12. **Question:** What is failure workflow?
   **Answer:** Expected behavior under timeout, unavailable dependency or partial commit.

13. **Question:** What does idempotency solve?
   **Answer:** Duplicate requests/retries have one intended effect.

14. **Question:** What is scale axis?
   **Answer:** Dimension used to add capacity such as replicas, partitions or shards.

15. **Question:** Why include backup/restore?
   **Answer:** Replicas do not recover from all deletion/corruption and outage cases.

16. **Question:** What is observability baseline?
   **Answer:** SLIs, metrics/logs/traces and diagnosis/alert ownership.

17. **Question:** What is deferred option?
   **Answer:** Candidate improvement with measurable trigger for adoption.

18. **Question:** How choose database?
   **Answer:** Match queries, transactions, consistency, scale and operations.

19. **Question:** What is retry policy?
   **Answer:** Bounded repeated attempt rules for classified transient failures.

20. **Question:** What is failure domain?
   **Answer:** Scope of shared fault such as instance, AZ, region or provider.

21. **Question:** Why mark data ownership?
   **Answer:** Prevent conflicting writers and hidden coupling.

22. **Question:** How validate architecture?
   **Answer:** Trace flows and test riskiest quality attribute with evidence.

23. **Question:** What is deployment view?
   **Answer:** Runtime placement, process, network and topology diagram.

24. **Question:** What is capacity reconciliation?
   **Answer:** Check estimated load against component limits/headroom.

25. **Question:** What does baseline not mean?
   **Answer:** It is not final maximally scaled design; it evolves from evidence.
