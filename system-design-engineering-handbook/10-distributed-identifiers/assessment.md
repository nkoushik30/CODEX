# Distributed Identifiers assessment

Answer with assumptions and review using the separate [answer key](solutions/assessment.md).

1. What is UUIDv4 based on?
2. What is UUIDv7 property?
3. What is ULID?
4. What does Snowflake encode?
5. What guarantees uniqueness in Snowflake?
6. What is sequence overflow?
7. What should rollback do?
8. Is sortable id globally causal?
9. Why can random UUID hurt indexes?
10. Why separate public and internal id?
11. What is collision probability?
12. Why define uniqueness scope?
13. What is worker ID?
14. What happens on worker reuse?
15. What is monotonic ULID mode?
16. Does time order equal commit order?
17. How handle clock skew?
18. What is identifier enumeration?
19. How prevent ID security bypass?
20. What should generator persist?
21. What does lab test?
22. Does local lab prove distributed uniqueness?
23. What is a central sequence tradeoff?
24. What does timestamp encoding expose?
25. What does random component provide?
26. How would you approach: Choose identifier for sortable events.
27. How would you approach: Prevent worker id collision.
28. How would you approach: Handle Snowflake clock rollback.
29. How would you approach: Handle sequence overflow.
30. How would you approach: Avoid enumeration of public IDs.
