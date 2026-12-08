# Additional design principles practical answers

1. Compare policy meaning and change owner; only unify if same business rule must stay consistent.
2. Remove unsupported speculative options but retain required retry/cancellation guarantees.
3. Reduce unnecessary layers while keeping bounded queues, deadlines, observability and recovery.
4. Validate config at constructor/startup, report exact field and prevent partial deployment.
5. Invalid request gets domain/client error; corrupted global invariant may require fail-fast process handling and alerting.
6. Expose a cohesive operation instead of traversing internals; don't forbid fluent APIs that are stable and clear.
7. Separate by different reasons to change, ownership and transaction boundary.
8. State order/error/time semantics in contract and test them.
9. Use validated record fields with explicit units and no invalid combinations.
10. Shared validator if semantic rule is shared; separate if owners/contracts diverge despite similar code.
11. Add compatible path, observe, switch, retain rollback and remove old code after clients migrate.
12. Added abstraction, duplicated code, migration complexity or cognitive load should be explicit and justified.
