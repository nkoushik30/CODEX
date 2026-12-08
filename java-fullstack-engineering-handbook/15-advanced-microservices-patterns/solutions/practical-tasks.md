# Advanced Microservices Patterns practical task solutions

1. **Solution:** Write domain row and outbox atomically; relay at least once; dedupe by stable event ID.
2. **Solution:** Use orchestration for visible complex flow; choreography for simpler loosely coupled reactions; list failure paths.
3. **Solution:** Specify business-correct reverse action and cases where compensation cannot fully undo.
4. **Solution:** Set shared deadline/budget, transient classification, jitter, caps and idempotency.
5. **Solution:** Persist inbox/event ID and effect in one local transaction.
6. **Solution:** Use expand/contract and compatibility tests across old/new producer-consumer versions.
7. **Solution:** Strangle one bounded path with routing, data ownership, rollback and reconciliation.
8. **Solution:** Isolate dependency resources with explicit capacity and saturation behavior.
9. **Solution:** Propagate trace/correlation context through message metadata while controlling cardinality/privacy.
10. **Solution:** State TTL/freshness, invalidation, stale behavior and owner of source of truth.
11. **Solution:** Persist state, expire safely, retry/reconcile and expose operator/human intervention.
12. **Solution:** Describe extra consistency, operations, deployment or monitoring introduced.
