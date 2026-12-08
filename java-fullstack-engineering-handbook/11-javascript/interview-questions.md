# JavaScript for Full Stack Applications interview questions and answers

1. **Question:** Why is const not deep immutability?
   **Answer:** It fixes the binding, not the object’s properties; nested referenced objects can still change.

2. **Question:** What does a closure retain?
   **Answer:** Access to its lexical bindings for as long as the closure remains reachable.

3. **Question:** Why use strict equality?
   **Answer:** It avoids implicit coercion surprises; conversions become explicit and reviewable.

4. **Question:** What is the difference between a rejected fetch and a 404?
   **Answer:** Network failures reject; HTTP error statuses normally resolve and must be checked via response.ok/status.

5. **Question:** When is Promise.all appropriate?
   **Answer:** For independent operations where all results are required and fail-fast group rejection is desired.

6. **Question:** How do you prevent stale async results?
   **Answer:** Cancel obsolete work when possible and verify the active request identity before applying results.

7. **Question:** Why avoid innerHTML for untrusted values?
   **Answer:** It parses markup and can create DOM-based script injection.

8. **Question:** What does type=module provide?
   **Answer:** Module scope and explicit import/export semantics with browser module loading.

9. **Question:** How does await affect the event loop?
   **Answer:** It suspends the async function continuation while other event-loop work can proceed.

10. **Question:** Why is client validation insufficient?
   **Answer:** Clients can be bypassed or modified; the server owns trust and authorization decisions.

11. **Question:** What causes a closure memory leak?
   **Answer:** Long-lived references can retain otherwise-unused objects; remove listeners and release ownership.

12. **Question:** Why use AbortController?
   **Answer:** It gives cancellable control over fetch and other abort-aware asynchronous operations.

13. **Question:** What should unknown query keys do?
   **Answer:** Ignore or reject according to a documented contract; they must never grant authority.

14. **Question:** How should a successful response with empty data render?
   **Answer:** As a deliberate empty state distinct from loading and error.

15. **Question:** Why prefer native controls?
   **Answer:** They provide browser-tested keyboard, focus and accessibility behavior by default.

16. **Question:** What is event delegation?
   **Answer:** A parent handles bubbled events from descendants, reducing listener count for dynamic children.

17. **Question:** How do ES modules handle exports?
   **Answer:** They expose explicit live bindings through named or default exports.

18. **Question:** What is a race in UI state?
   **Answer:** Concurrent operations complete in a different order than they started and can overwrite newer state.

19. **Question:** Why avoid secrets in localStorage?
   **Answer:** Any script executing in the origin can read it; XSS can expose stored credentials.

20. **Question:** What should be tested in query parsing?
   **Answer:** Defaults, bounds, malformed values, repeated keys, unknown keys and stable encoding.

21. **Question:** Does textContent sanitize every URL?
   **Answer:** No; URL schemes and navigation destinations need separate validation.

22. **Question:** Why keep pure parsing separate from DOM code?
   **Answer:** Pure functions are deterministic and easy to test across edge cases.

23. **Question:** What is a promise chain rejection handler for?
   **Answer:** It observes or transforms failure so the caller can recover or report an error.

24. **Question:** Why not block on CPU-heavy work in the browser?
   **Answer:** It blocks the main thread and delays input, rendering and accessibility feedback.

25. **Question:** How do you test keyboard accessibility?
   **Answer:** Exercise focus order, activation, escape/return behavior and visible focus with keyboard and assistive technology.
