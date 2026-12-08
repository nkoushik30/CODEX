# Numerical design envelopes and verification

These are hypothetical workload estimates for the reservation case. The numbers help choose what to investigate and test. An external workload, load generator or production service was not used for these estimates.

## Worked example 1 · requests per second

Assume 60,000 daily active clients, four reservation attempts per active client on an average day and a peak to average multiplier of 10 over a comparable short observation window. Then daily attempts are `60,000 × 4 = 240,000`. Divide attempts per day by `86,400 s/day` to get approximately `2.78 attempts/s` over the whole day. The peak estimate is `10 × 2.777… = 27.777… attempts/s`, rounded upward to 28 for a simple integer planning target. Users, attempts and successful reservations are different units. A replay adds an attempt and can return a previous success without creating another durable reservation. Track unique successes separately from success responses. A peak factor is an assumption. A batch sale or diurnal traffic can significantly exceed it.

## Worked example 2 · retained confirmation bytes

Assume 72,000 newly confirmed operations per day. At 400 logical bytes per confirmation, 30 days of retention and three total copies, the estimate is `72,000 × 400 B × 30 × 3 = 2,592,000,000 B`, or 2.592 decimal GB. The primary only would hold about 864 MB. This envelope excludes replay outcomes for rejected operations, indexes, overhead, logs, backups and migrations. In a real design, budget capacity for idempotency records as a separate logical category, and validate observed row and index sizes with the actual schema. Increasing retention doubles the estimate when the other quantities stay fixed. Compression and replication overhead depend on actual deployment.

## Worked example 3 · work in flight

For a stable window, Little's Law relates average arrivals or completions to average time spent at the same system boundary as `L = λW`. At 28 requests/s and a mean time of 40 ms per request, mean work in the service boundary is `28 × 0.04 = 1.12 requests`. This is an average, and a request can include downstream waits. It does not give the p95, instantaneous concurrency, per SKU distribution or actual thread count. As the service becomes overloaded, observations can cover a growing queue or incomplete work, so the steady-state interpretation needs care. Use measured mean latency and throughput for the same window and boundary. The stable relationship can help identify a unit mistake or forecast concurrency for a planned experiment.

## Java reproducer and behavior

[TrafficEnvelope.java](implementations/java/src/handbook/design/reservation/TrafficEnvelope.java) uses `BigDecimal` for request rates and `BigInteger` for the multiplied byte count. Rates use a defined decimal precision for nonterminating divisions. Storage uses exact integer arithmetic and validates numeric inputs. The helper takes daily attempts and daily new confirmations separately so an observed confirmation ratio can be substituted later. The model does not compute available host capacity or claim performance.

The [reservation demonstration](implementations/java/src/handbook/design/reservation/ReservationDemo.java) runs the baseline, replay and conflicting request cases against one in-memory adapter before printing the estimated envelope. This command runs from the repository root with a full JDK 21 and Bash:

```sh
./scripts/verify-foundations.sh
```

The worked demonstration is verified against this output:

```text
first=RESERVED
replay=RESERVED
changed=KEY_CONFLICT
other=UNAVAILABLE
remaining=1
average_rps=2.78 peak_rps=27.78 retained_bytes=2592000000
```

`InMemoryReservationStore.reserve()` performs a fixed number of hash-map operations under one monitor. Hash-map access is expected constant time under suitable distribution, ignoring hash key length and resizing. The bounded identifier length makes key processing bounded in the exercise. The time a caller waits for the lock depends on concurrent calls and scheduling. Memory is proportional to stock keys and distinct operation keys, since the example never expires its ledger. A database would change allocation, persistence and latency behavior. Neither the time complexity nor the smoke test is a capacity benchmark.
