# Servlets and JSP interview questions and answers

1. **Question:** Explain the concept: What is servlet thread-safety risk?
   **Answer:** A servlet instance is shared across requests; mutable per-request instance fields can race and leak data.

2. **Question:** Explain the concept: What does a filter do?
   **Answer:** Applies request/response cross-cutting behavior such as auth, logging or headers before/after downstream handling.

3. **Question:** Explain the concept: Why rotate session identifiers after login?
   **Answer:** To prevent session fixation by ensuring authenticated state uses a fresh unpredictable identifier.

4. **Question:** Explain the concept: What does HttpOnly do?
   **Answer:** It prevents ordinary browser script APIs from reading the cookie; it does not prevent CSRF.

5. **Question:** Explain the concept: Why escape JSP output?
   **Answer:** Untrusted text can be interpreted as active markup/script in the browser.

6. **Question:** Explain the concept: What is CSRF?
   **Answer:** A browser can attach ambient credentials to a forged cross-site request; use tokens/origin controls and safe method semantics.

7. **Question:** Explain the concept: Why are business rules not for JSP?
   **Answer:** Separating view rendering keeps logic testable and avoids coupling presentation to persistence/workflow.

8. **Question:** Explain the concept: What belongs in request scope?
   **Answer:** Data needed for this request/response only, usually a prepared immutable view model.

9. **Question:** Explain the concept: How should container-managed objects be treated?
   **Answer:** Do not close request/response objects; follow container ownership and release only app-owned resources.

10. **Question:** Explain the concept: Why set explicit content type and charset?
   **Answer:** Clients need an unambiguous representation and encoding to interpret output safely.

11. **Question:** Explain the concept: What should a safe error page expose?
   **Answer:** A generic message and correlation ID, not stack traces, SQL details or internal filesystem paths.

12. **Question:** Explain the concept: Does authentication imply authorization?
   **Answer:** No; each operation/resource needs permission checks.

13. **Question:** Explain the concept: Why use session inactivity limits?
   **Answer:** They bound exposure of abandoned bearer credentials.

14. **Question:** Explain the concept: What should happen on logout?
   **Answer:** Invalidate server session and expire the cookie; address concurrent session/token policy.

15. **Question:** Explain the concept: How can servlet concurrency be tested?
   **Answer:** Run concurrent container requests that target shared state and assert isolation under the actual container.

16. **Question:** Give a failure example for: What is servlet thread-safety risk?
   **Answer:** A servlet instance is shared across requests; mutable per-request instance fields can race and leak data.

17. **Question:** Give a failure example for: What does a filter do?
   **Answer:** Applies request/response cross-cutting behavior such as auth, logging or headers before/after downstream handling.

18. **Question:** Give a failure example for: Why rotate session identifiers after login?
   **Answer:** To prevent session fixation by ensuring authenticated state uses a fresh unpredictable identifier.

19. **Question:** Give a failure example for: What does HttpOnly do?
   **Answer:** It prevents ordinary browser script APIs from reading the cookie; it does not prevent CSRF.

20. **Question:** Give a failure example for: Why escape JSP output?
   **Answer:** Untrusted text can be interpreted as active markup/script in the browser.

21. **Question:** Give a failure example for: What is CSRF?
   **Answer:** A browser can attach ambient credentials to a forged cross-site request; use tokens/origin controls and safe method semantics.

22. **Question:** Give a failure example for: Why are business rules not for JSP?
   **Answer:** Separating view rendering keeps logic testable and avoids coupling presentation to persistence/workflow.

23. **Question:** Give a failure example for: What belongs in request scope?
   **Answer:** Data needed for this request/response only, usually a prepared immutable view model.

24. **Question:** Give a failure example for: How should container-managed objects be treated?
   **Answer:** Do not close request/response objects; follow container ownership and release only app-owned resources.

25. **Question:** Give a failure example for: Why set explicit content type and charset?
   **Answer:** Clients need an unambiguous representation and encoding to interpret output safely.
