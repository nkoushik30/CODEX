# Java and Spring Boot Testing interview questions and answers

1. **Question:** What is JUnit 5?
   **Answer:** Java testing platform with Jupiter programming model and extensions.

2. **Question:** What does WebMvcTest load?
   **Answer:** MVC slice such as controllers, mapping, conversion and selected filters.

3. **Question:** What does DataJpaTest target?
   **Answer:** JPA repository/entity slice and persistence behavior.

4. **Question:** When use SpringBootTest?
   **Answer:** For selected broad context/wiring integration tests.

5. **Question:** What is a fake repository?
   **Answer:** Small working test implementation of a port.

6. **Question:** What is a mock?
   **Answer:** Test double that programs/records interactions without real dependency behavior.

7. **Question:** Why inject Clock?
   **Answer:** Deterministic time behavior.

8. **Question:** What does test transaction rollback hide?
   **Answer:** Commit hooks and visibility after a real commit.

9. **Question:** What is Testcontainers?
   **Answer:** Runs real service/database containers for integration tests.

10. **Question:** Why avoid arbitrary sleep?
   **Answer:** Nondeterministic timing and slow feedback.

11. **Question:** What should MVC validation test assert?
   **Answer:** Status, response shape and relevant field errors.

12. **Question:** What is CSRF test?
   **Answer:** Verifies token requirement for cookie-authenticated mutation.

13. **Question:** Why test authorization per resource?
   **Answer:** Authenticated user may still lack access to selected object.

14. **Question:** What does parameterized JUnit test do?
   **Answer:** Runs same test contract over multiple arguments.

15. **Question:** What is a context cache?
   **Answer:** Spring test reuse of loaded application contexts.

16. **Question:** Why excessive full-context test?
   **Answer:** Slow, coupled, harder failure diagnosis.

17. **Question:** What does Test slice not prove?
   **Answer:** Full deployment wiring or external integration outside its slice.

18. **Question:** How test after-commit listener?
   **Answer:** Commit transaction and observe outcome in new transaction/async condition.

19. **Question:** What is deterministic test data?
   **Answer:** Known fixtures independent of order, time or shared state.

20. **Question:** What does integration test add over fake?
   **Answer:** Actual framework/persistence/service contract behavior.

21. **Question:** Why cleanup container data?
   **Answer:** Prevent order coupling and ensure repeatability.

22. **Question:** How handle async exception?
   **Answer:** Capture and assert propagated/reporting behavior with bounded wait.

23. **Question:** What does lab actually execute?
   **Answer:** Plain JUnit service contract tests with fake repository.

24. **Question:** Does it run Spring Boot?
   **Answer:** No.

25. **Question:** What does test pyramid suggest?
   **Answer:** More fast focused tests, selected integrations and few end-to-end tests.
