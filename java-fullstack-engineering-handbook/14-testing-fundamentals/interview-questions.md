# Software Testing Fundamentals interview questions and answers

1. **Question:** What is a unit test?
   **Answer:** Fast isolated check of a small behavior boundary.

2. **Question:** What is an integration test?
   **Answer:** Verifies interaction between connected components/contracts.

3. **Question:** What is an end-to-end test?
   **Answer:** Exercises a user path through a deployed-like stack.

4. **Question:** What does arrange/act/assert provide?
   **Answer:** Clear setup, behavior execution and observable verification.

5. **Question:** What is test isolation?
   **Answer:** A test’s result does not depend on order or unrelated shared state.

6. **Question:** Why avoid arbitrary sleeps?
   **Answer:** Timing varies and wastes time; synchronization should observe condition.

7. **Question:** What does line coverage prove?
   **Answer:** Only that lines executed, not that assertions validate outcomes.

8. **Question:** What is mutation testing?
   **Answer:** Introduce code faults to see if tests detect them.

9. **Question:** When mock an external API?
   **Answer:** At unstable/expensive boundary when contract behavior can be meaningfully controlled.

10. **Question:** What is a flaky test?
   **Answer:** Same code/test sometimes passes and sometimes fails without intended input difference.

11. **Question:** Why inject clock?
   **Answer:** Make time-dependent logic deterministic.

12. **Question:** What is a regression test?
   **Answer:** Test preserving behavior that previously failed.

13. **Question:** What is property-based testing?
   **Answer:** Generate many inputs and check general invariants.

14. **Question:** What is equivalence partitioning?
   **Answer:** Group inputs expected to behave alike and sample each class.

15. **Question:** Why cover boundaries?
   **Answer:** Logic commonly changes at limits and off-by-one conditions.

16. **Question:** What is fixture cleanup?
   **Answer:** Restore resources/state after test so later tests remain isolated.

17. **Question:** Why capture random seed?
   **Answer:** Reproduce nondeterministic generated case.

18. **Question:** What can excessive mocking hide?
   **Answer:** Actual integration/contract mismatch.

19. **Question:** What is test pyramid concept?
   **Answer:** Favor fast focused tests, fewer integration tests and small number high-value end-to-end tests.

20. **Question:** What is bounded wait?
   **Answer:** Synchronization that fails after defined maximum time.

21. **Question:** Why run static checks in CI?
   **Answer:** Catch structural/type/security issues early and repeatably.

22. **Question:** What is a useful test name?
   **Answer:** Describes condition and expected behavior.

23. **Question:** How assign test ownership?
   **Answer:** Clear team/component responsible for maintaining failing feedback.

24. **Question:** What does lab compile check?
   **Answer:** Java source compiles and assertions pass in main method.

25. **Question:** Does lab replace JUnit?
   **Answer:** No.
