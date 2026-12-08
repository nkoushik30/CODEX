# Design APIs interview questions and answers

1. **Question:** What is safe HTTP method?
   **Answer:** Does not request state change by semantics (for example GET).

2. **Question:** What is idempotent method?
   **Answer:** Repeated same request has same intended effect.

3. **Question:** Is POST idempotent?
   **Answer:** Not inherently; application can implement idempotency key.

4. **Question:** What is ETag?
   **Answer:** Representation validator usable for conditional requests.

5. **Question:** What is If-Match?
   **Answer:** Condition requiring current representation validator match before update.

6. **Question:** What is keyset pagination?
   **Answer:** Cursor based on ordered key values rather than offset.

7. **Question:** Why opaque cursor?
   **Answer:** Hide internal pagination state and prevent client tampering.

8. **Question:** What is idempotency key?
   **Answer:** Client identifier for one logical operation across retries.

9. **Question:** How scope key?
   **Answer:** By authenticated principal/operation and payload identity.

10. **Question:** What if same key has different request?
   **Answer:** Reject conflict rather than return unrelated result.

11. **Question:** What is OpenAPI?
   **Answer:** Language-neutral HTTP API description format.

12. **Question:** What is contract test?
   **Answer:** Automated check for provider/consumer API agreement.

13. **Question:** Authentication versus authorization?
   **Answer:** Who the caller is versus what actions are allowed.

14. **Question:** Why stable error schema?
   **Answer:** Clients can handle outcomes without parsing prose.

15. **Question:** What is rate limit?
   **Answer:** Bound request rate/quota for defined identity/resource.

16. **Question:** Why Retry-After?
   **Answer:** Guides client delay after throttling.

17. **Question:** What is backward-compatible field addition?
   **Answer:** New optional field accepted without breaking existing clients.

18. **Question:** What is API deprecation?
   **Answer:** Planned removal process with notice, telemetry and deadline.

19. **Question:** What is PATCH?
   **Answer:** Partial modification with explicitly defined semantics.

20. **Question:** Why max page size?
   **Answer:** Bound server work and response size.

21. **Question:** What is cursor integrity?
   **Answer:** Prevent client altering continuation position/filter state.

22. **Question:** What is DTO?
   **Answer:** Data transfer object representing API boundary contract.

23. **Question:** Why avoid exposing database schema?
   **Answer:** Decouple persistence and prevent unauthorized/internal fields leakage.

24. **Question:** What is async API contract?
   **Answer:** Message schema plus delivery/order/retry/replay semantics.

25. **Question:** What does HTTP 409 mean?
   **Answer:** Conflict with current resource/state semantics.
