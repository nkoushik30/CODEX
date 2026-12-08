# Frontend Application Development interview questions and answers

1. **Question:** What belongs in URL state?
   **Answer:** Shareable/navigation state such as filters when reload/back-link semantics are desired.

2. **Question:** Where should server state live?
   **Answer:** In a deliberate request cache/data layer with clear invalidation and freshness rules.

3. **Question:** Why model empty separately from error?
   **Answer:** No results is a valid outcome with different user action from failure.

4. **Question:** What is a duplicate-submit guard?
   **Answer:** Prevents repeated local action while pending; backend still needs safe idempotency.

5. **Question:** What does server validation guarantee?
   **Answer:** Trusted enforcement of input/business rules; client checks are feedback only.

6. **Question:** When use link vs button?
   **Answer:** Link navigates; button performs an action.

7. **Question:** What is optimistic UI?
   **Answer:** Update visible state before server confirmation, with rollback/reconciliation policy.

8. **Question:** What is a stale response race?
   **Answer:** An older request completes later and overwrites state for newer context.

9. **Question:** How handle 204?
   **Answer:** Do not parse an absent JSON body.

10. **Question:** Why check response status?
   **Answer:** Fetch resolves for HTTP errors; status maps to application result.

11. **Question:** What does CSRF exploit?
   **Answer:** Ambient browser credentials being sent with an attacker-triggered request.

12. **Question:** Where enforce authorization?
   **Answer:** At the trusted server/API for each protected operation.

13. **Question:** Why use native form controls?
   **Answer:** They provide browser accessibility and keyboard behavior by default.

14. **Question:** What should an error message avoid?
   **Answer:** Secrets, tokens, personal data and internal stack traces.

15. **Question:** What is integration testing for?
   **Answer:** Verifying user-visible interactions across component and API boundaries.

16. **Question:** Why avoid duplicated state sources?
   **Answer:** They can diverge without explicit synchronization ownership.

17. **Question:** What should route transition do to focus?
   **Answer:** Preserve or move focus intentionally so navigation context is perceivable.

18. **Question:** How should loading be announced?
   **Answer:** Use appropriate status/live semantics without noisy repeated announcements.

19. **Question:** Why preserve entered form values after server error?
   **Answer:** It prevents lost work and supports correction.

20. **Question:** What is an API contract test?
   **Answer:** Checks request/response assumptions between client and service.

21. **Question:** What should retry behavior consider?
   **Answer:** Idempotency, operation ambiguity, deadline and user feedback.

22. **Question:** What is client-side validation for?
   **Answer:** Fast feedback, not security or authoritative acceptance.

23. **Question:** Why avoid untrusted innerHTML?
   **Answer:** It interprets attacker-controlled markup and can introduce XSS.

24. **Question:** What is a rollback policy for optimistic updates?
   **Answer:** Restore prior state or reconcile with authoritative server result on failure.

25. **Question:** What does the fixture actually verify?
   **Answer:** Framework-independent pending transition and matching request result behavior.
