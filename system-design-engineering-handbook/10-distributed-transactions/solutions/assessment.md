# Distributed Transactions assessment answer key

1. **Expected answer:** Prepare participants then commit/abort through coordinator.
2. **Expected answer:** Participants may hold prepared state while coordinator/communication is unavailable.
3. **Expected answer:** Sequence of local transactions with compensating actions on failure.
4. **Expected answer:** No, it is a new business action that may fail.
5. **Expected answer:** Atomically persists local business change and message intent.
6. **Expected answer:** Publisher retry after ambiguous acknowledgment can duplicate send.
7. **Expected answer:** Durable record preventing repeated message side effect.
8. **Expected answer:** Processing duplicate logical message produces one business effect.
9. **Expected answer:** Workflow id, step state, attempts, outcomes and compensation status.
10. **Expected answer:** Central workflow component directs saga steps.
11. **Expected answer:** Services advance workflow through events without central coordinator.
12. **Expected answer:** End-to-end state and failure paths become distributed/less visible.
13. **Expected answer:** Workflow needs operator or business intervention after automated actions fail.
14. **Expected answer:** Bound time/attempts and provide user-visible pending status.
15. **Expected answer:** Broker/transport semantics only; not enough to guarantee end-to-end business effect.
16. **Expected answer:** Stable idempotency key and durable prior result lookup.
17. **Expected answer:** Undo dependencies in reverse sequence where applicable.
18. **Expected answer:** Process that compares intended/current state and repairs inconsistencies.
19. **Expected answer:** Identifier linking step events/logs for one business process.
20. **Expected answer:** Participants support protocol and blocking/coordination costs fit requirements.
21. **Expected answer:** No; irreversible actions need alternative business remedy/manual handling.
22. **Expected answer:** Durable state, crash recovery, network and distributed atomicity.
23. **Expected answer:** Retry delivery and mark progress while tolerating duplicates.
24. **Expected answer:** Atomic inbox/dedupe with business side effect or idempotent operation key.
25. **Expected answer:** Automated forward/compensating actions exhausted and intervention/reconciliation needed.
26. **Expected answer:** Use 2PC only when participants support blocking atomic protocol; saga for local commits with explicit compensation.
27. **Expected answer:** Persist stable workflow/step key and return prior outcome on duplicate.
28. **Expected answer:** Issue refund as a new business action and track success/manual recovery.
29. **Expected answer:** Commit domain update and message intent in same local DB transaction.
30. **Expected answer:** Persist inbox/event id and side effect atomically or use operation key.
