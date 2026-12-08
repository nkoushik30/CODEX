# Software Testing Fundamentals assessment answer key

1. **Expected answer:** Fast isolated check of a small behavior boundary.
2. **Expected answer:** Verifies interaction between connected components/contracts.
3. **Expected answer:** Exercises a user path through a deployed-like stack.
4. **Expected answer:** Clear setup, behavior execution and observable verification.
5. **Expected answer:** A test’s result does not depend on order or unrelated shared state.
6. **Expected answer:** Timing varies and wastes time; synchronization should observe condition.
7. **Expected answer:** Only that lines executed, not that assertions validate outcomes.
8. **Expected answer:** Introduce code faults to see if tests detect them.
9. **Expected answer:** At unstable/expensive boundary when contract behavior can be meaningfully controlled.
10. **Expected answer:** Same code/test sometimes passes and sometimes fails without intended input difference.
11. **Expected answer:** Make time-dependent logic deterministic.
12. **Expected answer:** Test preserving behavior that previously failed.
13. **Expected answer:** Generate many inputs and check general invariants.
14. **Expected answer:** Group inputs expected to behave alike and sample each class.
15. **Expected answer:** Logic commonly changes at limits and off-by-one conditions.
16. **Expected answer:** Restore resources/state after test so later tests remain isolated.
17. **Expected answer:** Reproduce nondeterministic generated case.
18. **Expected answer:** Actual integration/contract mismatch.
19. **Expected answer:** Favor fast focused tests, fewer integration tests and small number high-value end-to-end tests.
20. **Expected answer:** Synchronization that fails after defined maximum time.
21. **Expected answer:** Catch structural/type/security issues early and repeatably.
22. **Expected answer:** Describes condition and expected behavior.
23. **Expected answer:** Clear team/component responsible for maintaining failing feedback.
24. **Expected answer:** Java source compiles and assertions pass in main method.
25. **Expected answer:** No.
26. **Expected answer:** Use fast unit tests for pure policy and add boundary/integration tests for persistence/API contracts.
27. **Expected answer:** Cover valid extremes, just-outside values, null/malformed input and equivalence classes.
28. **Expected answer:** Inject clock or synchronize on bounded condition instead of arbitrary sleep.
29. **Expected answer:** Control fake dependency sequence and assert attempts, idempotency and terminal result.
30. **Expected answer:** Mock external unstable boundaries; verify behavior via observable contract rather than internals.
