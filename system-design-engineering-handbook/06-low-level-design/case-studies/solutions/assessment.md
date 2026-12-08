# Low-Level Design Case Studies: Parking Lot assessment answer key

1. **Expected answer:** Use an atomic transition and durable uniqueness at the persistence boundary.
2. **Expected answer:** It loses state on restart and provides no cross-process coordination.
3. **Expected answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.
4. **Expected answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.
5. **Expected answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.
6. **Expected answer:** Use an atomic transition and durable uniqueness at the persistence boundary.
7. **Expected answer:** It loses state on restart and provides no cross-process coordination.
8. **Expected answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.
9. **Expected answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.
10. **Expected answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.
11. **Expected answer:** Use an atomic transition and durable uniqueness at the persistence boundary.
12. **Expected answer:** It loses state on restart and provides no cross-process coordination.
13. **Expected answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.
14. **Expected answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.
15. **Expected answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.
16. **Expected answer:** Use an atomic transition and durable uniqueness at the persistence boundary.
17. **Expected answer:** It loses state on restart and provides no cross-process coordination.
18. **Expected answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.
19. **Expected answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.
20. **Expected answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.
21. **Expected answer:** Use an atomic transition and durable uniqueness at the persistence boundary.
22. **Expected answer:** It loses state on restart and provides no cross-process coordination.
23. **Expected answer:** Use an idempotency key and reconcile durable payment outcome before retrying or releasing capacity.
24. **Expected answer:** It makes valid transitions explicit and allows illegal operations to be rejected and tested.
25. **Expected answer:** Local lifecycle behavior only; not concurrency, persistence, pricing or provider integration.
26. **Expected answer:** Identify driver, attendant/admin, vehicle/spot/ticket and park/exit/availability use cases; state lot size, concurrency and pricing scope assumptions.
27. **Expected answer:** A spot is assigned to at most one active ticket; active tickets refer to occupied spots; exits complete once.
28. **Expected answer:** Define addSpot, park, exit, lookup and availability; distinguish full, unknown ticket, duplicate and invalid input.
29. **Expected answer:** Represent spot/vehicle capabilities and use a deterministic compatible-spot selection strategy.
30. **Expected answer:** Compute fee from immutable entry/exit times, use idempotent payment intent and define compensation when payment fails.
