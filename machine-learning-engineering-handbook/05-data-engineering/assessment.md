# ML Data Engineering assessment

Answer each question briefly with assumptions and a failure case. Review the separate [answer key](solutions/assessment.md).

1. What is event time?
2. Why is a stable event ID useful?
3. Does checkpointing guarantee exactly-once side effects?
4. What is a watermark?
5. How should late data be handled?
6. Why preserve raw immutable events?
7. What belongs in a data contract?
8. Why can partitioning hurt?
9. What makes a backfill risky?
10. What is point-in-time feature correctness?
11. Which pipeline checks go beyond schema?
12. How should schema evolution be rolled out?
13. What is an idempotent write?
14. How can a partial batch failure be recovered?
15. Why quarantine bad rows?
16. What does lineage record?
17. Why monitor lag and freshness separately from job success?
18. How does sensitive data minimization help?
19. What is a hot key?
20. How can data quality create model risk?
21. Why should raw and curated layers differ?
22. What is processing time?
23. What should happen before publishing a backfill?
24. What does the local test fixture prove?
25. How should online/offline feature parity be checked?
26. Give a concrete implementation outline for: Define the event schema, identity and event-time contract for one source.
27. Give a concrete implementation outline for: Make batch ingestion idempotent under retries.
28. Give a concrete implementation outline for: Set late-arriving event and watermark behavior.
29. Give a concrete implementation outline for: Design a safe historical backfill alongside live ingestion.
30. Give a concrete implementation outline for: Choose partitions for a large training dataset.
