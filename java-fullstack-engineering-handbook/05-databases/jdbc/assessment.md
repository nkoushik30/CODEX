# JDBC assessment

Answer briefly and state relevant assumptions. The separate [answer key](solutions/assessment.md) gives expected reasoning.

1. What does closing a pooled Connection mean?
2. Why use PreparedStatement for values?
3. Can a placeholder bind a table name?
4. When is auto-commit dangerous?
5. What should happen after rollback itself fails?
6. How can retry create duplicate writes?
7. Why is ResultSet order undefined without ORDER BY?
8. What is a connection pool timeout?
9. How do you map a nullable numeric column?
10. Why must batch behavior be checked per driver?
11. How do you detect N+1 queries?
12. What does isolation level describe?
13. Why are SQLState codes useful?
14. How can generated keys be retrieved?
15. What belongs in a DAO/repository boundary?
16. Why should queries have deadlines?
17. How can credentials be managed safely?
18. What does a schema migration version record?
19. Why can SQLite tests mislead?
20. How should a large result set be consumed?
21. When are indexes harmful?
22. How do you avoid leaking transaction state in a pool?
23. What is an idempotency key?
24. How should SQL errors be logged?
25. Which evidence proves a JDBC path works in production?
26. Describe a sound solution for: Draw a connection-pool lifecycle and assign ownership for acquisition, transaction and close.
27. Describe a sound solution for: Implement a parameterized lookup with no row, one row and nullable columns.
28. Describe a sound solution for: Implement a transfer transaction and list each failure point.
29. Describe a sound solution for: Propose a retry policy for deadlock, timeout and constraint-violation SQL states.
30. Describe a sound solution for: Replace a concatenated sort column with safe dynamic ordering.
