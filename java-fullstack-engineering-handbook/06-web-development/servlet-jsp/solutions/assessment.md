# Servlets and JSP assessment answer key

1. **Expected answer:** A servlet instance is shared across requests; mutable per-request instance fields can race and leak data.
2. **Expected answer:** Applies request/response cross-cutting behavior such as auth, logging or headers before/after downstream handling.
3. **Expected answer:** To prevent session fixation by ensuring authenticated state uses a fresh unpredictable identifier.
4. **Expected answer:** It prevents ordinary browser script APIs from reading the cookie; it does not prevent CSRF.
5. **Expected answer:** Untrusted text can be interpreted as active markup/script in the browser.
6. **Expected answer:** A browser can attach ambient credentials to a forged cross-site request; use tokens/origin controls and safe method semantics.
7. **Expected answer:** Separating view rendering keeps logic testable and avoids coupling presentation to persistence/workflow.
8. **Expected answer:** Data needed for this request/response only, usually a prepared immutable view model.
9. **Expected answer:** Do not close request/response objects; follow container ownership and release only app-owned resources.
10. **Expected answer:** Clients need an unambiguous representation and encoding to interpret output safely.
11. **Expected answer:** A generic message and correlation ID, not stack traces, SQL details or internal filesystem paths.
12. **Expected answer:** No; each operation/resource needs permission checks.
13. **Expected answer:** They bound exposure of abandoned bearer credentials.
14. **Expected answer:** Invalidate server session and expire the cookie; address concurrent session/token policy.
15. **Expected answer:** Run concurrent container requests that target shared state and assert isolation under the actual container.
16. **Expected answer:** A servlet instance is shared across requests; mutable per-request instance fields can race and leak data.
17. **Expected answer:** Applies request/response cross-cutting behavior such as auth, logging or headers before/after downstream handling.
18. **Expected answer:** To prevent session fixation by ensuring authenticated state uses a fresh unpredictable identifier.
19. **Expected answer:** It prevents ordinary browser script APIs from reading the cookie; it does not prevent CSRF.
20. **Expected answer:** Untrusted text can be interpreted as active markup/script in the browser.
21. **Expected answer:** A browser can attach ambient credentials to a forged cross-site request; use tokens/origin controls and safe method semantics.
22. **Expected answer:** Separating view rendering keeps logic testable and avoids coupling presentation to persistence/workflow.
23. **Expected answer:** Data needed for this request/response only, usually a prepared immutable view model.
24. **Expected answer:** Do not close request/response objects; follow container ownership and release only app-owned resources.
25. **Expected answer:** Clients need an unambiguous representation and encoding to interpret output safely.
26. **Expected answer:** Show init once, concurrent service calls, destroy on shutdown; keep request data local and resources owned/closed explicitly.
27. **Expected answer:** Build a view model in a service/controller boundary; keep JSP for rendering only.
28. **Expected answer:** Authenticate identity at the boundary; authorize every protected operation and test anonymous, allowed and denied paths.
29. **Expected answer:** Use Secure, HttpOnly, SameSite as required; rotate after login, expire appropriately and avoid sensitive session payloads.
30. **Expected answer:** Use context-aware output escaping such as JSTL c:out; validate input, and do not insert untrusted content into script context.
