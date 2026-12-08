# Communication architectures assessment

1. State a use case for synchronous communication.
2. Name one benefit and two costs of asynchronous messaging.
3. Distinguish command and event.
4. Describe REST-like and RPC communication contracts.
5. What is deadline propagation?
6. Define transactional outbox.
7. Why can an outbox relay publish duplicates?
8. Define consumer inbox/deduplication.
9. Contrast at-most-once and at-least-once.
10. Why is exactly-once end-to-end a strong claim?
11. When should a consumer acknowledge?
12. What is a poison message?
13. How safely redrive dead-letter work?
14. What is partition-scoped ordering?
15. How do hot keys constrain scaling?
16. Define idempotent processing.
17. Why atomically store dedupe marker and effect?
18. Name additive schema evolution practices.
19. Why are enum changes risky?
20. What can a schema registry enforce and omit?
21. What metrics indicate growing queue delay?
22. How can retries worsen an outage?
23. How do correlation and trace IDs differ from authorization?
24. Why avoid holding a DB transaction over RPC?
25. What does HTTP 202 tell a client?
26. What should a replay audit record contain?
27. Why should persistent messages minimize sensitive data?
28. What atomicity limitation does the local fixture have?
29. Name a failure-injection integration test.
30. What evidence is required to validate this design?

## Completion check
Run the local tests and design a broker/database integration test including crash points around commit, publish and acknowledgement.
