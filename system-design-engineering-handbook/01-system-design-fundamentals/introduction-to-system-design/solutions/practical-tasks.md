# Reference solutions for architecture labs

The six independent challenges have example solutions below. Keep the constraints visible when changing an answer. The diagrams in the [chapter](../architecture.md) illustrate the common architecture and can be used as a base for the exercise diagrams.

## SD-02 · one bike promise

```mermaid
flowchart LR
    App[Rental app] --> Pickup[Authoritative pickup command]
    Pickup --> Stock[(Station inventory and outcomes)]
    App -.-> View[Station availability estimate]
```

Authenticate the actor, then scope the operation key to that actor and the pickup command. Atomically record a result with the station inventory change. For one remaining bike, two distinct commands yield one `RESERVED` and one `UNAVAILABLE`, in an unspecified order. If the first response is lost, replay its key and body to return the prior success without consuming a second bike. If the store is unreachable, return service unavailable with retry guidance. Estimated maps and SMS are asynchronous. Have the product owner decide the maximum freshness of the read estimate. Bound the experiment to one station and use the [local contention and retry checks](../tests/java/handbook/design/reservation/ReservationChecks.java) as equivalent Java tests. Synchronous notification makes provider latency part of the promise and can produce ambiguous failures even when the stock command succeeded.

## SD-04 · second failure domain

```mermaid
flowchart LR
    R[Clients] --> G[Routing and owner epoch]
    G --> A[Primary site application and store]
    G -.-> B[Recovery site application and standby]
    A -->|Replicate committed transactions| B
```

Steady state has one writer. On confirmed loss, stop old writer access using fencing or a lease with a monotonic epoch that the write system enforces. Check replication delay and promotion safety, promote standby, run availability and invariant probes, then admit traffic progressively. A client key written within five minutes may be lost under the proposed asynchronous recovery policy. Reconcile known confirmations from the authoritative business process and decide whether writes pause until missing commitments are accounted for. A hard zero-loss reservation promise would require stronger commit acknowledgment and tested recovery. Verify normal replays, crash before commit, and lost response after commit with a skipped or delivered replication position. Measure detection, promotion, verification and traffic restoration together against 20 minutes. A synchronous multi-site commit can reduce accepted loss exposure for covered failures while raising write latency and possibly reducing availability during isolation. A drawing alone does not demonstrate either RTO or RPO.

## SD-05 · guided changed SKU check

Insert this check in `ReservationChecks.main` in a scratch copy. The first operation consumed only `book`, so the replay key cannot be reused to consume a `pen`.

```java
check("cross-SKU key conflict", () -> {
    var store = new InMemoryReservationStore(Map.of("book", 1, "pen", 1));
    var original = new Request("reader", "key", "book", 1);
    equal(Status.RESERVED, store.reserve(original).status());
    equal(Status.KEY_CONFLICT, store.reserve(new Request("reader", "key", "pen", 1)).status());
    equal(1, store.remaining("pen"));
    equal(Status.RESERVED, store.reserve(original).status());
    equal(0, store.remaining("book"));
});
```

## SD-06 · exact stock reaches zero once

Here is the test body for the existing Java harness. The interface isolates the operations from the store choice, while the local probe supplies evidence for the adapter-specific stock check.

```java
check("exact stock and replay", () -> {
    var adapter = new InMemoryReservationStore(Map.of("book", 2));
    ReservationStore service = adapter;
    var original = new Request("reader", "first", "book", 2);
    equal(Status.RESERVED, service.reserve(original).status());
    equal(Status.UNAVAILABLE, service.reserve(new Request("reader", "next", "book", 1)).status());
    equal(Status.RESERVED, service.reserve(original).status());
    rejects(() -> new Request("reader", "bad", "book", -1));
    equal(0, adapter.remaining("book"));
});
```

The checks take constant expected work for fixed-size keys in the local adapter. A conformance test for a real store also verifies durability and transaction isolation. For a remote test, query the verified stock or attempt a second positive reservation after restart. Returning a success status alone does not prove a correct mutation count.

## SD-08 · change storage while preserving callers

| Case | Local fixture | Durable integration |
|---|---|---|
| Fresh reservation | Confirm one stock change | Confirm transaction writes both rows. |
| Replay of rejection | Stable `UNAVAILABLE` | Restart then replay the original rejection. |
| Key conflict | Change quantity under same key | Send changed payload through a different API replica. |
| Scope isolation | Same key across two clients | Authenticate distinct identities and verify no cross-client result read. |
| Lost response | Call again with same key and payload | Fail network delivery after commit, then retry via another process. |

Port conformance tests execute against adapters as shown by the [local Java test harness](../tests/java/handbook/design/reservation/ReservationChecks.java). In a real migration, define a cutover epoch, backfill stock and replay outcomes, compare invariants and fence the old writer before switching. If rolling back, either preserve shared authority and replay state or migrate confirmed writes back before resuming. Do not use an empty legacy ledger as a rollback if it permits duplicated prior operations. Shadow read comparison can help verify a backfill, while independent shadow writes can trigger side effects and should be avoided. Complexity depends on data volume and replay retention.

## SD-10 · launch envelope

Daily attempts are `300,000`, average `300,000 / 86,400 ≈ 3.4722/s` and peak `62.5/s`, or 63/s rounded up for planning. At exact estimated peak and mean `0.06 s`, work in flight averages `3.75`. Confirmation storage is `150,000 × 600 × 14 × 3 = 3,780,000,000 B`, or 3.78 decimal GB. At 30 days it is `8,100,000,000 B`. Verify by calling `TrafficEnvelope.estimate(300_000, 18, 150_000, 600, 14, 3)` and then changing 14 to 30. Increasing the multiplier affects peak and work in flight. Increasing retention affects retained bytes. Connection sizing needs measured service time distribution, concurrent transaction duration, replica topology and headroom. Neither a mean nor a single multiplier bounds it.

## SD-12 · pending during burst

At 200 arrivals/s and 80 completions/s the fluid backlog grows by 120/s. For 30 seconds that is 3,600 pending. At 28 incoming/s and 80 processed/s, drain is 52/s, about 69.23 seconds. With 90% of calls in one partition, a second 80/s consumer helps only where work can be divided. The hot owner's `180/s` still exceeds 80/s under the stated distribution. Check partition-level metrics before counting two workers as 160/s for that key.

A small one-second simulation reproduces the envelope:

```python
backlog = 0
for second in range(30):
    backlog = max(0, backlog + 200 - 80)
assert backlog == 3_600
seconds = 0
while backlog:
    backlog = max(0, backlog + 28 - 80)
    seconds += 1
assert seconds == 70
```

Expose `PENDING` after durable admission, assign a stable operation key and return a status endpoint. Define queue maximum age and admission limits. If the admission limit rejects a request, respond with a retryable overload status and guidance rather than creating an invisible command. Keep processing and retry deadlines consistent with duplicate retention. Observe pending age, per-partition depth, failure outcomes and completion latency. If synchronous confirmation is mandatory, shed or rate-limit early and improve the actual bottleneck. Stateless replicas alone cannot eliminate owner contention. The model needs constant storage and linear time in simulated steps, ignores stochastic traffic and gives no percentile bound.
