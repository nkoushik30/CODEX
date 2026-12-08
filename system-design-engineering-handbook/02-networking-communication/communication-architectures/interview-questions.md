# Communication architecture interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | When use synchronous request/response? | Caller needs bounded immediate result. | Ignoring dependency coupling. | Deadline? |
| 2 | What does async messaging decouple? | Producer and consumer timing/availability. | Claiming failures disappear. | What operational state appears? |
| 3 | REST vs RPC? | Resource-oriented uniform semantics versus operation-oriented call contract. | Treating one as always better. | What constraints matter? |
| 4 | What is a command? | Request that an owner perform an action. | Calling all messages events. | Example? |
| 5 | What is an event? | Record of a fact that occurred. | Publishing intent as completed fact. | When publish? |
| 6 | What is a transactional outbox? | Atomic business write plus event row, relayed later. | Claiming relay is once-only. | Why dedupe? |
| 7 | What is an inbox pattern? | Durable processed-message identity tied to effect. | Storing marker separately from effect. | Atomic boundary? |
| 8 | At-most-once delivery risk? | Work can be lost. | Calling it reliable by lack of duplicates. | Use case? |
| 9 | At-least-once risk? | Duplicate delivery. | Assuming broker removes business duplicates. | Mitigation? |
| 10 | Why is end-to-end exactly once difficult? | Side effects cross systems and failure windows. | Generalizing broker transaction scope. | State the scope. |
| 11 | When acknowledge a message? | After durable effect/dedupe transaction. | Ack before commit. | Crash window? |
| 12 | What is a poison message? | Repeatedly unprocessable item. | Infinite retry loop. | Safe handling? |
| 13 | What does a dead-letter queue provide? | Isolation for failed messages and diagnosis. | Treating as permanent disposal. | Redrive safeguards? |
| 14 | What determines message ordering? | Broker scope, partition/key and consumer behavior. | Assuming global order. | Hot-key tradeoff? |
| 15 | Why use an idempotent consumer? | Repeated delivery does not repeat business effect. | Relying on delivery uniqueness. | How persist? |
| 16 | What does schema compatibility mean? | Producer/consumer versions can interpret changes safely. | Assuming syntactic parse is semantic compatibility. | Rollout order? |
| 17 | Why preserve unknown fields? | Tolerant readers support additive evolution. | Rejecting harmless optional additions. | Enum risk? |
| 18 | What is queue age? | Age of oldest pending work. | Watching depth only. | Why useful? |
| 19 | What is backpressure? | Limiting intake to protect capacity. | Scaling blindly. | Downstream risk? |
| 20 | What is a retry budget? | Bound on retry volume/attempts under deadline. | Infinite exponential retry. | Jitter role? |
| 21 | How propagate tracing across messages? | Carry trace context/correlation metadata in headers. | Treating context as trusted auth. | Privacy? |
| 22 | Why not hold DB transaction across RPC? | Long locks and coupling to remote latency/failure. | Expanding atomicity accidentally. | Alternative? |
| 23 | What does 202 Accepted signal? | Work accepted, completion may be pending. | Reporting final success. | Status endpoint? |
| 24 | How choose partition key? | Align required ordering with load distribution. | Choosing a single hot key. | Measure what? |
| 25 | What does the provided fixture prove? | Process-local dedupe behavior in one memory state. | Claiming durable broker semantics. | What integration next? |
