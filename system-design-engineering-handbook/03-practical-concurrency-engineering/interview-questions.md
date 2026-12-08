# Practical concurrency engineering interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Why bound queues? | Bound memory and waiting latency under overload. | Queue until success eventually. | Age metric? |
| 2 | What is admission control? | Decide whether new work enters scarce capacity. | Let all work start. | Reject path? |
| 3 | What is full jitter? | Random delay across zero and exponential cap. | Synchronizing equal clients. | Cap? |
| 4 | Why share retry budget? | Prevent each layer multiplying attempts. | Per-layer independent retries. | Example factor? |
| 5 | What is retry amplification? | Extra load caused by repeated attempts. | Treating retry free. | Overload loop? |
| 6 | When retry a write? | Only with idempotency/dedup/reconciliation contract. | Retry on timeout blindly. | Ambiguous commit? |
| 7 | What is idempotency retention? | Period during which duplicate key remains recognized. | Expiring before replay horizon. | Business uniqueness? |
| 8 | What is a bulkhead? | Separate capacity/failure domains. | One pool for every dependency. | Tenant isolation? |
| 9 | Define load shedding. | Reject/degrade lower priority work to protect service. | Let all requests queue. | User signal? |
| 10 | What is a hedge request? | Parallel duplicate request after delay to reduce tail. | Launching under saturation. | Safe scope? |
| 11 | Why cancel losing hedge? | Reduce wasted work; may be cooperative only. | Assuming server stops. | Idempotency? |
| 12 | What is a retry-after signal? | Server guidance for delay before retry. | Ignoring deadline. | Cap? |
| 13 | What is a DLQ for? | Isolate repeatedly failing messages for repair. | Hide failures forever. | Owner? |
| 14 | What is controlled redrive? | Audited reprocessing after diagnosis/fix. | Requeue all blindly. | Dedup? |
| 15 | Why inject after-commit timeout? | Validate ambiguous completion recovery. | Only testing pre-commit. | Query status? |
| 16 | What is a drain-time estimate? | Backlog divided by net processing capacity. | Ignore arrivals/retries. | Stable condition? |
| 17 | Why track queue age? | Captures user delay even if depth varies. | Depth-only dashboard. | SLO? |
| 18 | What does deadline propagate? | Remaining end-to-end time budget. | Resetting full timeout each hop. | Cancel? |
| 19 | How avoid tenant monopolization? | Per-tenant quotas/fair scheduling and global capacity. | One noisy tenant. | Cost? |
| 20 | Why disable retries at multiple layers? | Prevent attempt multiplication and overload. | Independent defaults. | Budget owner? |
| 21 | What is degraded response? | Explicit partial/fallback result with bounded semantics. | False full success. | Contract? |
| 22 | How evaluate retry tuning? | Fault/slowdown load test with attempt, latency and recovery metrics. | Unit math only. | Failures? |
| 23 | What is timeout ambiguity? | Caller stops waiting while remote outcome may continue. | Assuming cancel. | Reconcile? |
| 24 | What is DLQ age? | Time message has awaited repair/redrive. | Only count. | Escalate? |
| 25 | What does retry-delay lab prove? | Capped deterministic exponential jitter arithmetic. | Production resilience. | Next evidence? |
