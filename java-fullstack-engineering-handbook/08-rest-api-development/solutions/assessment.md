# REST API Development assessment answer key

1. **Expected answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.
2. **Expected answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.
3. **Expected answer:** Conditional updates from overwriting a representation that changed after the client read it.
4. **Expected answer:** To cap resource consumption and stabilize latency/memory.
5. **Expected answer:** No; server-side authentication and authorization are still required.
6. **Expected answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.
7. **Expected answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.
8. **Expected answer:** Conditional updates from overwriting a representation that changed after the client read it.
9. **Expected answer:** To cap resource consumption and stabilize latency/memory.
10. **Expected answer:** No; server-side authentication and authorization are still required.
11. **Expected answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.
12. **Expected answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.
13. **Expected answer:** Conditional updates from overwriting a representation that changed after the client read it.
14. **Expected answer:** To cap resource consumption and stabilize latency/memory.
15. **Expected answer:** No; server-side authentication and authorization are still required.
16. **Expected answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.
17. **Expected answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.
18. **Expected answer:** Conditional updates from overwriting a representation that changed after the client read it.
19. **Expected answer:** To cap resource consumption and stabilize latency/memory.
20. **Expected answer:** No; server-side authentication and authorization are still required.
21. **Expected answer:** Repeating it has the same intended effect; PUT/DELETE semantics are idempotent by contract, POST needs explicit retry protection.
22. **Expected answer:** The server may commit while the response is lost, so the client cannot infer success from timeout.
23. **Expected answer:** Conditional updates from overwriting a representation that changed after the client read it.
24. **Expected answer:** To cap resource consumption and stabilize latency/memory.
25. **Expected answer:** No; server-side authentication and authorization are still required.
26. **Expected answer:** Use POST to create, return 201 and Location; make retry-safe with a persisted idempotency key and saved response.
27. **Expected answer:** Sort by a unique composite key, encode opaque cursor and limit page size; test inserts/deletes during traversal.
28. **Expected answer:** Return stable type/title/status/detail/instance fields without stack traces or secrets.
29. **Expected answer:** Authorize access to the requested resource using caller identity and ownership/role policy on every operation.
30. **Expected answer:** Return validator and require If-Match for mutations; map stale versions to conflict/precondition failure.
