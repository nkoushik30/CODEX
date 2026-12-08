# Practical concurrency engineering assessment

1. What resources do bounded queues protect?
2. Define admission control.
3. Why is queue age important?
4. Write capped exponential backoff.
5. What does jitter change?
6. What is a shared retry budget?
7. Calculate amplification for three retry layers with three tries each.
8. When is a write retry safe?
9. How long should idempotency records persist?
10. What is a bulkhead?
11. Define load shedding.
12. When can hedging reduce tail latency?
13. Why can hedging worsen saturation?
14. What should happen after caller timeout on a write?
15. What does a DLQ need besides storage?
16. How should redrive be controlled?
17. Why test before and after commit failures?
18. Define queue drain time under backlog.
19. How isolate tenant capacity?
20. What does Retry-After affect?
21. Why should retry not exceed remaining deadline?
22. What are useful overload metrics?
23. What is an async accepted-work contract?
24. Why coordinate retries across SDK/gateway/service?
25. What does the lab helper compute?
26. What failure behavior is outside helper scope?
27. How validate operation-key retention?
28. How measure hedge cost/benefit?
29. What does the deterministic unit test establish?
30. What evidence is required to validate this design?

## Completion check
Run the delay tests and design a fault-injected service experiment covering retry budget, idempotency and queue recovery.
