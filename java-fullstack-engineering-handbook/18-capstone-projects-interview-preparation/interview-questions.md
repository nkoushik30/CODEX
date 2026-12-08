# Java Full Stack Capstone and Interview Preparation interview questions and answers

1. **Question:** What should a capstone README include?
   **Answer:** Scope, architecture, prerequisites, commands, tests, diagrams, limits and evidence.

2. **Question:** Why use synthetic data?
   **Answer:** Avoid exposing personal/sensitive data while demonstrating flow.

3. **Question:** What is booking invariant?
   **Answer:** No conflicting active reservations for the same provider/time resource.

4. **Question:** How prevent double booking?
   **Answer:** Atomic conditional write/constraint with transaction.

5. **Question:** What is outbox?
   **Answer:** Transactional event intent relay pattern.

6. **Question:** What is inbox?
   **Answer:** Consumer deduplication record atomically stored with effect.

7. **Question:** What is idempotency key?
   **Answer:** Stable request identity to make retry one logical operation.

8. **Question:** How handle payment timeout?
   **Answer:** Reconcile provider state before repeating ambiguous action.

9. **Question:** What is JPA N+1?
   **Answer:** One query per parent/related entity causing query explosion.

10. **Question:** What is optimistic lock?
   **Answer:** Version check preventing lost updates.

11. **Question:** What is threat model?
   **Answer:** Systematic assets, actors, boundaries, threats and mitigations.

12. **Question:** Why OpenAPI?
   **Answer:** Machine-readable API contract for clients/tests/docs.

13. **Question:** What is CSRF?
   **Answer:** Cross-site request forgery using ambient authenticated credentials.

14. **Question:** Why CORS not authorization?
   **Answer:** Browser cross-origin policy does not enforce server-side access rights.

15. **Question:** What is accessibility in UI?
   **Answer:** Usable semantics/interaction for diverse abilities and assistive tech.

16. **Question:** What is SLO?
   **Answer:** Target measurable reliability/latency for user operation.

17. **Question:** Why load-test protocol?
   **Answer:** Results depend on hardware, workload, warmup and concurrency.

18. **Question:** What is graceful shutdown?
   **Answer:** Stop new work and drain/close safely before termination deadline.

19. **Question:** What is migration expand/contract?
   **Answer:** Compatible schema transition across versions before removing old form.

20. **Question:** What is ADR?
   **Answer:** Decision record of context, alternatives and consequences.

21. **Question:** What should benchmark claim include?
   **Answer:** Exact setup, workload, version, results and limitations.

22. **Question:** What is STAR?
   **Answer:** Situation, task, action, result structure for experience story.

23. **Question:** How explain personal contribution?
   **Answer:** Distinguish own work from team/framework contribution with evidence.

24. **Question:** What is interview complexity analysis?
   **Answer:** Time and memory growth in input size with assumptions.

25. **Question:** How discuss a failure?
   **Answer:** State impact, diagnosis, corrective action and learning without blame.
