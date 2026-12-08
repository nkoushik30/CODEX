# Inventory reservation across architecture views

All diagrams describe a hypothetical library system. The runnable code models the Java component and a single JVM store. The API, database and deployment views describe a candidate production system that should be validated independently.

## Context and application boundary

```mermaid
flowchart LR
    Reader[Reader or mobile client] -->|Request reservation and retry by key| System[Library reservation system]
    Staff[Library staff] -->|Update inventory and check result| System
    System -->|Confirmation after commit| Notifications[Notification service]
```

The synchronous promise is confirmation only after stock and the replay outcome are committed. Notification is separate. A temporary notification failure can delay email while the reservation remains valid. Staff inventory adjustment is in the context because it shares stock authority. Its policy and implementation are outside the code sample. A public catalog may display older availability and needs language directing users to the reservation command for a definitive answer.

```mermaid
flowchart LR
    Client[Authenticated client] --> Gateway[Ingress and identity]
    Gateway --> A[Java API replica A]
    Gateway --> B[Java API replica B]
    A -->|Commit one reservation transaction| DB[(Authoritative inventory and outcomes)]
    B -->|Commit one reservation transaction| DB
    DB -.->|Committed event through an outbox| Worker[Delivery worker candidate]
    Worker --> Notification[Notification provider]
```

An outbound confirmation event is optional here. If a product requires it, write an outbox row as part of the same transaction and have a relay publish later. The consumer should tolerate replay. The code has no event transport and makes no delivery guarantee. The shared data store must be deployed with a defined failure policy for replica promotion, durability, consistency and recovery tests. Two replicas in the same failure domain do not protect against loss of that domain. A single shared store without recovery planning remains a failure dependency regardless of replica count.

## Component boundary and state transition

```mermaid
classDiagram
    class ReservationStore {
        <<interface>>
        +reserve(Request request) Result
    }
    class InMemoryReservationStore {
        -inventory
        -operations
        +reserve(Request request) Result
    }
    class Request {
        +clientId
        +requestKey
        +sku
        +quantity
    }
    class Result {
        +status
    }
    ReservationStore <|.. InMemoryReservationStore
    ReservationStore ..> Request : accepts
    ReservationStore ..> Result : returns
```

The port accepts a typed command and returns a stable domain status. The adapter owns both maps, and neither is exposed for writes. The constructor copies initial inventory because a caller must not change stock behind the monitor. In the local implementation, the synchronized method holds one monitor from lookup through stock mutation and outcome insertion. A single `ConcurrentHashMap` per map could protect individual map operations. The business invariant spans both maps and would still require a shared atomic boundary. The Java record keeps input values immutable and supports full request equality for replay checks.

```mermaid
sequenceDiagram
    participant C as Caller
    participant S as Store port
    participant D as Atomic state boundary
    C->>S: reserve(client, key, SKU, quantity)
    S->>D: Enter monitor or begin transaction
    alt Key already used with same command
        D-->>S: Recorded result
    else Key already used with different command
        D-->>S: Key conflict
    else New key
        D->>D: Evaluate stock and record outcome
        D-->>S: Commit or release local monitor
    end
    S-->>C: Domain status
```

The initial `UNKNOWN_ITEM` and `UNAVAILABLE` outcomes are recorded in this example. Replaying the same key replays the result even if the catalog or stock later changes. A fresh intent uses a new key. A conflicting payload never overwrites the original outcome. Production keys need a retention contract with an explicit rule for expired keys. The adapter retains outcomes until its process disappears and offers no persistence or cleanup.

```text
reserve(command):
    atomically for the local store or durable transaction:
        key = (client identity, request key)
        if key exists:
            if command equals recorded command: return recorded outcome
            return KEY_CONFLICT
        if the SKU does not exist: outcome = UNKNOWN_ITEM
        else if remaining stock < quantity: outcome = UNAVAILABLE
        else:
            remaining stock = remaining stock - quantity
            outcome = RESERVED
        record command and outcome at key
        return outcome
```

## Database architecture and crash boundaries

An illustrative relational model has `inventory(sku PRIMARY KEY, remaining CHECK remaining >= 0)` and `operations(client_id, request_key, sku, quantity, outcome, created_at)` with a unique `(client_id, request_key)`. A production design can make its replay decision and inventory adjustment in one transaction with a clear lock order. One approach attempts to claim the operation key by inserting an outcome row placeholder under the uniqueness rule. For a new key, conditionally update stock with a predicate that includes enough quantity and write the terminal outcome before commit. If item creation or deletion can race with the failed update, distinguish unknown and insufficient only under an explicit row or catalog concurrency policy. Alternatives use inventory row locking with a standardized lock order or simplify the public failure to one state. Contending duplicate operations must wait for or read the committed terminal outcome, and a transaction retry policy must handle serialization failures or deadlocks without issuing a new business key. In PostgreSQL Read Committed, statements obtain snapshots separately. Confirm how command retries and `ON CONFLICT` behavior interact with your particular transaction sequence. [Research notes](references.md)

If the process loses contact after a commit, a retry with the same authenticated scope and key recovers the terminal outcome. If the transaction rolled back, no stock decrement or durable outcome from that attempt is visible and the next attempt may apply once. There is an important remaining failure boundary when restoring from backup or failing over to a replica that lacks recent commits. Replay correctness then depends on what committed state the infrastructure can recover. Document the recovery point objective and compare the recorded promise with its actual failover behavior. A local in-memory test cannot establish those properties.

## Alternatives and operational implications

| Design | Best fit | Cost and failure considerations |
|---|---|---|
| Single-process monitor | Deterministic lab or low-risk transient data in one JVM | One shared monitor serializes even unrelated SKUs. Restart loses stock and outcomes. |
| Shared durable transaction | Synchronous confirmed reservation with manageable write contention | Hot inventory rows may dominate latency. Connection limits and failover affect confirmation. |
| Asynchronous queue with keyed processing | Burst smoothing where pending status is acceptable | Client needs status lookup, queue age limits and retry semantics for both publisher and consumer. |
| Partitioned ownership | Many independent hot or cold partitions with measured scaling need | Cross-SKU operations and owner failover require explicit contracts. Skew can still make one partition hot. |

Observe admission rate, completed outcomes by category, p95 end to end latency, queue depth if used, dependency errors, lock wait, and restart or failover effects. Avoid high cardinality raw IDs or sensitive authorization inputs in metric labels. Alert on user-visible failures with enough telemetry to narrow down whether the pressure is at ingress, the application pool, the database or a notification worker. Before changing architecture, reproduce the bottleneck using representative traffic variation. Steady average throughput does not describe a hot SKU, an outage or a retry surge.
