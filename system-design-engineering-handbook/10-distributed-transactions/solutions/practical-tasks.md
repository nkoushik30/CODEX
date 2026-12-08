# Distributed Transactions practical task solutions

1. **Expected approach:** Use 2PC only when participants support blocking atomic protocol; saga for local commits with explicit compensation.
2. **Expected approach:** Persist stable workflow/step key and return prior outcome on duplicate.
3. **Expected approach:** Issue refund as a new business action and track success/manual recovery.
4. **Expected approach:** Commit domain update and message intent in same local DB transaction.
5. **Expected approach:** Persist inbox/event id and side effect atomically or use operation key.
6. **Expected approach:** Persist step state/attempts and add reconciliation/operator repair for terminal failure.
7. **Expected approach:** Record failed compensation and alert/escalate; do not pretend workflow rolled back.
8. **Expected approach:** Bound retries/step durations and expose pending/failed state.
9. **Expected approach:** Central orchestrator makes flow visible; event choreography reduces central coordination but obscures global state.
10. **Expected approach:** Describe at-least-once delivery plus durable idempotent effect handling.
11. **Expected approach:** Inject later failure and verify prior completed operations compensate in reverse.
12. **Expected approach:** It has no durable journal, process crash recovery or distributed transaction protocol.
