# System concurrency interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a race condition? | Result varies with uncontrolled interleaving. | Only considering threads. | Distributed retry example? |
| 2 | What is atomicity? | Operation appears indivisible relative to defined observers/invariant. | Assuming one SQL statement always enough. | Transaction scope? |
| 3 | What is lost update? | Concurrent writes overwrite based on stale reads. | Looking only at final API response. | Fix? |
| 4 | What is pessimistic concurrency? | Lock before update to exclude conflicts. | Ignoring contention/deadlock. | Hot key? |
| 5 | What is optimistic concurrency? | Conditional update on version, conflict on stale state. | Infinite retries. | Retry policy? |
| 6 | What is idempotency? | Repeating logical operation preserves intended effect. | Same response required always. | Key storage? |
| 7 | Why persist effect and dedupe ID atomically? | Avoid inconsistent crash states. | Separate writes. | Transaction? |
| 8 | What does a lease guarantee? | Temporary coordination claim under lease assumptions. | Fencing stale process automatically. | Token? |
| 9 | What is a fencing token? | Monotonic token downstream uses to reject stale holder. | Relying only on clock time. | Enforce where? |
| 10 | State Little's Law. | L=λW for stable averages and consistent units. | Using peak values uncritically. | Queue example? |
| 11 | What happens near saturation? | Queueing delay/tail latency can grow sharply. | Assuming throughput grows linearly. | Control? |
| 12 | What is backpressure? | Limit intake to protect finite processing capacity. | Accumulating unbounded queue. | Rejection semantics? |
| 13 | Why cap in-flight requests? | Bound memory and dependency pressure. | Unlimited concurrency as scaling. | Bulkhead? |
| 14 | Why avoid locks during RPC? | Remote latency extends lock hold and couples failure. | Distributed transaction by accident. | Alternative? |
| 15 | What does serializable isolation provide? | Behavior equivalent to some serial execution if DB implements contract. | Assuming no aborts/cost. | Conflict? |
| 16 | Why can optimistic retry storm? | Hot conflicts cause repeated work and load. | Unbounded immediate loop. | Backoff? |
| 17 | What is linearizability? | Each operation appears atomic in real-time order. | Assuming eventual DB provides it. | Tradeoff? |
| 18 | What is eventual consistency? | Replicas converge if updates stop/conditions hold. | Assuming immediate read-your-writes. | Conflict? |
| 19 | What is a network partition? | Nodes cannot communicate reliably while each may run. | Treating as crash. | Availability choice? |
| 20 | Why don't clocks define total order? | Skew and uncertainty can reorder timestamps. | Trusting wall time. | Sequence? |
| 21 | How test interleavings? | Barriers, deterministic schedules, stress/fault injection. | Sleep-only test. | Invariant? |
| 22 | Why load test locks? | Expose wait, throughput collapse and tail behavior. | Unit test inference. | Metric? |
| 23 | What is a hot key? | Key disproportionately receives operations and serializes/contends. | Just adding partitions. | Mitigation? |
| 24 | What does the local ledger guarantee? | Serialized idempotent updates in one live process. | Claiming persistence. | Crash behavior? |
| 25 | What does it not model? | Multi-process/distributed state, DB durability and partitions. | Overclaiming lock scope. | Next evidence? |
