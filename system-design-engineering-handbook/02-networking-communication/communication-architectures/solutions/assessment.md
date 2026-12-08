# Communication architectures assessment key

1. Immediate bounded decision needed by caller.
2. Decouples timing; costs include lag, redelivery, broker operation and eventual consistency.
3. Command requests action; event records completed fact.
4. Resource/HTTP semantics versus operation-oriented call contract (often generated RPC).
5. Carry remaining time budget through dependency calls.
6. Write domain mutation and outbox record in same transaction, publish asynchronously.
7. Publish may succeed before relay records completion/crashes.
8. Persist message identity to detect repeated processing.
9. At-most-once can drop; at-least-once can duplicate.
10. Brokers cannot atomically cover arbitrary external side effects and all crash windows.
11. After durable effect and dedupe record commit.
12. Message repeatedly fails to process.
13. Quarantine, inspect/correct, preserve IDs and safely replay with audit and idempotency.
14. Ordering guaranteed only within configured key/partition scope.
15. One hot key serializes work and caps its partition throughput.
16. Repeating same message has same intended business effect.
17. Prevents a crash leaving marker and mutation inconsistent.
18. Add optional fields/defaults, tolerant readers, compatibility tests and staged rollout.
19. Old readers may reject or misinterpret new values.
20. It can check declared structural compatibility but may miss business meaning and operational rollout hazards.
21. Oldest message age, backlog depth, processing latency and arrival/service-rate gap.
22. Amplifies load and saturation while dependencies are degraded.
23. They support observability/correlation; authorization needs trusted security credentials/policy.
24. Locks and resources remain held across unbounded remote latency/failure.
25. Accepted for processing, not necessarily completed.
26. Message ID, reason, operator/action, timestamp, source and replay attempt/correlation.
27. Messages persist/replicate and broaden exposure and retention obligations.
28. In-memory state disappears on process crash and cannot atomically couple to a durable external effect.
29. Crash after DB commit before ack, then redeliver and verify effect occurs once.
30. Passing unit tests plus broker/database integration at crash boundaries, schema-version matrix, backlog/load behavior and measured operational evidence. Local fixture is not durability proof.
