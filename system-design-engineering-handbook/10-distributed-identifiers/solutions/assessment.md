# Distributed Identifiers assessment answer key

1. **Expected answer:** Random bits with format/version constraints.
2. **Expected answer:** Time-oriented sortable UUID format with random/counter components.
3. **Expected answer:** 128-bit time plus randomness identifier with lexical sortability.
4. **Expected answer:** Usually timestamp, worker id and per-time-unit sequence.
5. **Expected answer:** Unique worker allocation plus time/sequence assumptions.
6. **Expected answer:** More IDs requested in time unit than available sequence space.
7. **Expected answer:** Wait/reject/use defined logical policy; avoid duplicate time/sequence.
8. **Expected answer:** No.
9. **Expected answer:** Random insertion order can reduce locality in some index structures.
10. **Expected answer:** Protect internal order/volume and prevent enumeration.
11. **Expected answer:** Probability random identifiers duplicate under bit-space/generation assumptions.
12. **Expected answer:** Guarantee differs across process, worker, deployment, time and namespace.
13. **Expected answer:** Generator identity bits that must be uniquely allocated.
14. **Expected answer:** Possible duplicate if timestamp/sequence state overlaps.
15. **Expected answer:** A strategy to increment randomness component within same timestamp for ordering.
16. **Expected answer:** No; clocks, concurrent generation and delivery differ.
17. **Expected answer:** Monitor, bound and define reject/wait/logic behavior.
18. **Expected answer:** Guessing sequential IDs to access/extract objects.
19. **Expected answer:** Authorization on object access; obscurity is not authorization.
20. **Expected answer:** Worker/epoch/sequence state if uniqueness depends on restart continuity.
21. **Expected answer:** Local monotonicity, sequence exhaustion, rollback and worker range.
22. **Expected answer:** No.
23. **Expected answer:** Simple global order at coordination/availability/capacity cost.
24. **Expected answer:** Approximate creation time/volume patterns.
25. **Expected answer:** Collision resistance under assumptions and less predictability.
26. **Expected answer:** Select UUIDv7/ULID/Snowflake-like scheme with stated clock, collision and ordering scope.
27. **Expected answer:** Allocate unique worker identities with lease/registry and safe restart semantics.
28. **Expected answer:** Reject/wait or use logical-time policy; never silently duplicate timestamp/sequence.
29. **Expected answer:** Wait for next time unit or fail within defined policy.
30. **Expected answer:** Use opaque random public reference separate from internal sortable key.
