# Full Stack Application Integration interview questions and answers

1. **Question:** What does CORS control?
   **Answer:** Which browser origins may read cross-origin responses under browser policy.

2. **Question:** Does CORS authenticate a client?
   **Answer:** No.

3. **Question:** What is authentication?
   **Answer:** Establishing identity/principal.

4. **Question:** What is authorization?
   **Answer:** Checking permission for an operation/resource.

5. **Question:** Where enforce authorization?
   **Answer:** On trusted server/API for every protected operation.

6. **Question:** What is an idempotency key?
   **Answer:** Stable operation identifier allowing safe duplicate request handling.

7. **Question:** What does 204 mean?
   **Answer:** Successful response with no content body.

8. **Question:** Why validate response content type?
   **Answer:** Avoid parsing a body inconsistent with the contract.

9. **Question:** What does an OpenAPI contract describe?
   **Answer:** API paths, operations, schemas and response behavior.

10. **Question:** What is CSRF?
   **Answer:** Cross-site request forgery using ambient browser credentials.

11. **Question:** What does outbox pattern ensure?
   **Answer:** Local state and message intent are committed atomically.

12. **Question:** What is an inbox/dedupe record?
   **Answer:** Durable record preventing duplicate message side effect.

13. **Question:** Why propagate deadlines?
   **Answer:** Bound end-to-end work and avoid spending after caller no longer needs result.

14. **Question:** What is backward-compatible API evolution?
   **Answer:** Changes old clients can tolerate during mixed deployment.

15. **Question:** What should request id avoid?
   **Answer:** Secrets or sensitive user identifiers.

16. **Question:** What does a correlation id help?
   **Answer:** Trace operation across services and logs.

17. **Question:** Why server-side input validation?
   **Answer:** Client can be bypassed and server owns trust boundary.

18. **Question:** What is an ambiguous write timeout?
   **Answer:** Caller does not know whether operation committed.

19. **Question:** What is CORS preflight?
   **Answer:** Browser OPTIONS check of requested cross-origin method/headers.

20. **Question:** Why use parameterized SQL?
   **Answer:** Separate data from executable query syntax.

21. **Question:** What does this lab test?
   **Answer:** Classification of synthetic HTTP status/body combinations.

22. **Question:** Does this test CSRF?
   **Answer:** No.

23. **Question:** What should retries be bounded by?
   **Answer:** Attempt count, deadline, retry budget and idempotency.

24. **Question:** Why use structured logs?
   **Answer:** Enable consistent query by event fields without parsing ad hoc text.

25. **Question:** What is an integration test?
   **Answer:** Exercise connected components/contracts rather than isolated helper only.
