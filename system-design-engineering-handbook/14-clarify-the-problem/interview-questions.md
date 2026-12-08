# Clarify the Problem interview questions and answers

1. **Question:** Why clarify first?
   **Answer:** Requirements determine architecture and prevent solving wrong problem.

2. **Question:** What is functional requirement?
   **Answer:** Behavior/capability system must provide.

3. **Question:** What is quality attribute?
   **Answer:** Measurable property such as latency, availability or security.

4. **Question:** What is a constraint?
   **Answer:** Fixed boundary such as platform, regulation, budget or compatibility.

5. **Question:** What is an assumption?
   **Answer:** Unconfirmed premise used to proceed.

6. **Question:** What is non-goal?
   **Answer:** Capability explicitly excluded from current scope.

7. **Question:** Why ask scale?
   **Answer:** Capacity and partition choices depend on workload magnitude and shape.

8. **Question:** What is p99 latency?
   **Answer:** 99th percentile of measured request duration.

9. **Question:** What is RTO?
   **Answer:** Target duration to recover service.

10. **Question:** What is RPO?
   **Answer:** Maximum acceptable data-loss interval.

11. **Question:** What is read-after-write?
   **Answer:** Consistency guarantee that a writer can immediately observe committed change.

12. **Question:** What is freshness?
   **Answer:** Age/delay between source change and visible result.

13. **Question:** What makes a good clarification question?
   **Answer:** Answer could change design decision or tradeoff.

14. **Question:** What is assumption log?
   **Answer:** Record of uncertain premise, impact and validation.

15. **Question:** Why distinguish peak and average?
   **Answer:** Peak drives capacity and overload behavior.

16. **Question:** What is data residency?
   **Answer:** Requirements on where data is stored/processed.

17. **Question:** What is tenant isolation?
   **Answer:** Prevent one customer from accessing another’s resources/data.

18. **Question:** Why define lifecycle?
   **Answer:** Creation, update, deletion, expiry and recovery affect storage/consistency.

19. **Question:** How prioritize questions?
   **Answer:** Ask high architecture impact/uncertainty first.

20. **Question:** What if user cannot give scale?
   **Answer:** State realistic range/assumption and describe sensitivity.

21. **Question:** What is availability SLO?
   **Answer:** Target fraction of eligible service requests that succeed over window.

22. **Question:** What is durability?
   **Answer:** Likelihood data remains intact over time.

23. **Question:** Why define non-goals?
   **Answer:** Prevent scope creep and clarify evaluation boundary.

24. **Question:** What is decision log?
   **Answer:** Trace of facts, assumptions, risks and chosen decisions.

25. **Question:** When choose technology?
   **Answer:** After requirements and major tradeoffs are understood.
