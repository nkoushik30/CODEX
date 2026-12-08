# REST API Development interview questions and answers

1. **Question:** Explain the principle: What is an idempotent HTTP operation?
   **Answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.

2. **Question:** Explain the principle: Why is POST retry ambiguous?
   **Answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.

3. **Question:** Explain the principle: What does ETag/If-Match protect?
   **Answer:** Conditional updates from overwriting a representation that changed after the client read it.

4. **Question:** Explain the principle: Why bound pagination?
   **Answer:** To cap resource consumption and stabilize latency/memory.

5. **Question:** Explain the principle: Does CORS provide API authorization?
   **Answer:** No; server-side authentication and authorization are still required.

6. **Question:** How would you test: What is an idempotent HTTP operation?
   **Answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.

7. **Question:** How would you test: Why is POST retry ambiguous?
   **Answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.

8. **Question:** How would you test: What does ETag/If-Match protect?
   **Answer:** Conditional updates from overwriting a representation that changed after the client read it.

9. **Question:** How would you test: Why bound pagination?
   **Answer:** To cap resource consumption and stabilize latency/memory.

10. **Question:** How would you test: Does CORS provide API authorization?
   **Answer:** No; server-side authentication and authorization are still required.

11. **Question:** What failure mode affects: What is an idempotent HTTP operation?
   **Answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.

12. **Question:** What failure mode affects: Why is POST retry ambiguous?
   **Answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.

13. **Question:** What failure mode affects: What does ETag/If-Match protect?
   **Answer:** Conditional updates from overwriting a representation that changed after the client read it.

14. **Question:** What failure mode affects: Why bound pagination?
   **Answer:** To cap resource consumption and stabilize latency/memory.

15. **Question:** What failure mode affects: Does CORS provide API authorization?
   **Answer:** No; server-side authentication and authorization are still required.

16. **Question:** How would you operate: What is an idempotent HTTP operation?
   **Answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.

17. **Question:** How would you operate: Why is POST retry ambiguous?
   **Answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.

18. **Question:** How would you operate: What does ETag/If-Match protect?
   **Answer:** Conditional updates from overwriting a representation that changed after the client read it.

19. **Question:** How would you operate: Why bound pagination?
   **Answer:** To cap resource consumption and stabilize latency/memory.

20. **Question:** How would you operate: Does CORS provide API authorization?
   **Answer:** No; server-side authentication and authorization are still required.

21. **Question:** What tradeoff applies to: What is an idempotent HTTP operation?
   **Answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.

22. **Question:** What tradeoff applies to: Why is POST retry ambiguous?
   **Answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.

23. **Question:** What tradeoff applies to: What does ETag/If-Match protect?
   **Answer:** Conditional updates from overwriting a representation that changed after the client read it.

24. **Question:** What tradeoff applies to: Why bound pagination?
   **Answer:** To cap resource consumption and stabilize latency/memory.

25. **Question:** What tradeoff applies to: Does CORS provide API authorization?
   **Answer:** No; server-side authentication and authorization are still required.
