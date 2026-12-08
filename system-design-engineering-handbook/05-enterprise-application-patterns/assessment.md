# Enterprise Application Patterns assessment

Answer each question briefly with assumptions and a failure case. Review the separate [answer key](solutions/assessment.md).

1. What does a Service Layer do?
2. When is Transaction Script appropriate?
3. What is a Domain Model?
4. What does Repository abstract?
5. What is a Data Mapper?
6. How should Unit of Work be scoped?
7. What is Identity Map?
8. Why is Identity Map not a distributed cache?
9. What is CQRS?
10. Does CQRS require event sourcing?
11. What cost does an asynchronous read projection add?
12. Why use DTOs at API boundaries?
13. What does the outbox solve?
14. Can a database transaction include a remote HTTP call atomically?
15. What is an idempotency key?
16. Why bound transaction duration?
17. What are the risks of a generic Repository?
18. How do you avoid a god Service Layer?
19. Where should transport validation occur?
20. How do migrations affect application patterns?
21. What is optimistic concurrency?
22. When is CQRS not worth it?
23. How do you handle duplicate idempotency keys with different payloads?
24. What does the in-memory OrderService example validate?
25. How do you test application service boundaries?
26. Give a concrete implementation outline for: Choose Transaction Script or Domain Model for a multi-step order workflow.
27. Give a concrete implementation outline for: Define the Service Layer responsibility for checkout.
28. Give a concrete implementation outline for: Design a Repository API without hiding query cost.
29. Give a concrete implementation outline for: Separate an API DTO from a persistence entity.
30. Give a concrete implementation outline for: Bound Unit of Work lifetime and transaction behavior.
