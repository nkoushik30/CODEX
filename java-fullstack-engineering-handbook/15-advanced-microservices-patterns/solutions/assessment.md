# Advanced Microservices Patterns assessment answer key

1. **Expected answer:** Atomically stores state change and event intent in one database transaction.
2. **Expected answer:** Crash after broker publish but before marking row delivered.
3. **Expected answer:** Durable consumer event ID record used to deduplicate side effects.
4. **Expected answer:** Sequence of local transactions coordinated with compensations/recovery.
5. **Expected answer:** New business action attempting to counter prior effect, not true rollback.
6. **Expected answer:** Event reactions distributed across services versus central workflow coordinator.
7. **Expected answer:** Incrementally replace legacy capability by routing bounded functions to new system.
8. **Expected answer:** Compatible schema/API rollout then remove old form after consumers migrate.
9. **Expected answer:** Prevent multiplicative retries across layers and protect capacity.
10. **Expected answer:** Short-circuits calls after failure policy to limit pressure and detect recovery.
11. **Expected answer:** Isolates resource pools so one dependency/workload cannot exhaust all capacity.
12. **Expected answer:** Maps logical service identity to changing network endpoints.
13. **Expected answer:** No; business idempotency and workflow semantics remain application concerns.
14. **Expected answer:** Current step, IDs, deadlines, attempts, outcomes and compensation/reconciliation state.
15. **Expected answer:** Make repeated logical request produce one business effect.
16. **Expected answer:** Edge component for routing and shared ingress policy.
17. **Expected answer:** They add load when dependency is already saturated.
18. **Expected answer:** Metadata linking spans across synchronous and asynchronous work.
19. **Expected answer:** Rules that define freshness and how changed source data reaches cached view.
20. **Expected answer:** Relays database changes from a change stream instead of polling rows.
21. **Expected answer:** Rejecting lower-priority load to preserve critical capacity.
22. **Expected answer:** Decision whether error can plausibly succeed on bounded later attempt.
23. **Expected answer:** Resolve ambiguous/late external outcomes and repair drift.
24. **Expected answer:** Versioned interface with semantics, errors, limits and compatibility expectations.
25. **Expected answer:** Concrete failure/consistency need weighed against operational complexity.
26. **Expected answer:** Write domain row and outbox atomically; relay at least once; dedupe by stable event ID.
27. **Expected answer:** Use orchestration for visible complex flow; choreography for simpler loosely coupled reactions; list failure paths.
28. **Expected answer:** Specify business-correct reverse action and cases where compensation cannot fully undo.
29. **Expected answer:** Set shared deadline/budget, transient classification, jitter, caps and idempotency.
30. **Expected answer:** Persist inbox/event ID and effect in one local transaction.
