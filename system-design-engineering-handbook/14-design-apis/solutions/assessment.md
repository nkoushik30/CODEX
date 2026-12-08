# Design APIs assessment answer key

1. **Expected answer:** Does not request state change by semantics (for example GET).
2. **Expected answer:** Repeated same request has same intended effect.
3. **Expected answer:** Not inherently; application can implement idempotency key.
4. **Expected answer:** Representation validator usable for conditional requests.
5. **Expected answer:** Condition requiring current representation validator match before update.
6. **Expected answer:** Cursor based on ordered key values rather than offset.
7. **Expected answer:** Hide internal pagination state and prevent client tampering.
8. **Expected answer:** Client identifier for one logical operation across retries.
9. **Expected answer:** By authenticated principal/operation and payload identity.
10. **Expected answer:** Reject conflict rather than return unrelated result.
11. **Expected answer:** Language-neutral HTTP API description format.
12. **Expected answer:** Automated check for provider/consumer API agreement.
13. **Expected answer:** Who the caller is versus what actions are allowed.
14. **Expected answer:** Clients can handle outcomes without parsing prose.
15. **Expected answer:** Bound request rate/quota for defined identity/resource.
16. **Expected answer:** Guides client delay after throttling.
17. **Expected answer:** New optional field accepted without breaking existing clients.
18. **Expected answer:** Planned removal process with notice, telemetry and deadline.
19. **Expected answer:** Partial modification with explicitly defined semantics.
20. **Expected answer:** Bound server work and response size.
21. **Expected answer:** Prevent client altering continuation position/filter state.
22. **Expected answer:** Data transfer object representing API boundary contract.
23. **Expected answer:** Decouple persistence and prevent unauthorized/internal fields leakage.
24. **Expected answer:** Message schema plus delivery/order/retry/replay semantics.
25. **Expected answer:** Conflict with current resource/state semantics.
26. **Expected answer:** Require auth, idempotency key, amount/currency validation, stable response/error and async status.
27. **Expected answer:** Map success, validation/auth/conflict/not-found/rate-limit/server outcome consistently.
28. **Expected answer:** Use version/ETag and conditional update; return conflict for stale version.
29. **Expected answer:** Use deterministic sort, opaque keyset cursor and bounded page size.
30. **Expected answer:** Bind to principal/operation/payload hash and atomically store result with effect.
