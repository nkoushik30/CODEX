# Practical concurrency engineering tasks

1. Derive queue capacity from caller deadline and measured service rate.
2. Define admission/rejection responses for a saturated critical dependency.
3. Implement bounded retries with exponential backoff, jitter, deadline and attempt cap.
4. Explain why retries at three layers can multiply attempts.
5. Build an idempotent payment operation and define duplicate-key retention.
6. Add a bulkhead per dependency and prevent one tenant monopolizing capacity.
7. Compare hedged reads with ordinary retries, including load cost.
8. Design cancellation and reconciliation for ambiguous writes.
9. Define a DLQ ownership, alert and redrive workflow.
10. Inject timeout before commit and after commit; verify results.
11. Define recovery metrics for queue drain and duplicate handling.
12. Run a load test with dependency slowdown and preserve a safe operating envelope.
