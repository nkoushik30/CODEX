# Scalability reference solutions

## SD-SCALE-02

Current app limit 360 and shared auth limit 240, so path 240 under assumptions. Doubling replica count changes app to 720 but leaves path 240. Raising auth budget to 400 makes app the next bottleneck at 360. Use an isolated environment with controlled ingress to compare auth saturation, end-to-end latency, and failures. Avoid throwing arbitrary load at a shared dependency. Verify quota and session/cache conditions before using estimates.

## SD-SCALE-04

Keep cart records in a durable shared store or a deliberate cache-plus-persistence contract, keyed by authorized tenant and customer. A read replica or version-aware cache can serve browse where permitted. Final inventory mutation uses authority with an atomic decrement or an allocation policy; each operation includes immutable account and idempotency scope. Stale cart display cannot grant purchases. Route retry across replicas after commit and assert one stock change, same result and no data visible to another identity. If any required context can't be recovered, decline or return an explicit pending/unknown path.

## SD-SCALE-06

| Tick | Ready | Completed | Backlog | Shed |
|---:|---:|---:|---:|---:|
| 0 | 1 | 30 | 0 | 0 |
| 1 | 1 | 30 | 60 | 0 |
| 2 | 1 | 30 | 60 | 60 |
| 3 | 3 | 90 | 60 | 0 |
| 4 | 3 | 90 | 0 | 0 |
| 5 | 3 | 30 | 0 | 0 |

The current training controller still starts two scheduled replicas if demand disappears because it has no cancellation or scale-down policy. That's an explicit simplification. A real service needs evidence for ramp rate, sustained signals, queue wait and scaling cost.

## SD-SCALE-08

Current reads `180/s` plus 200 writes yields 380 primary ops/s, leaving 70 under the stated capacity. Remaining `720/s` exceeds the two replicas' combined 700/s by 20. A 20/s overflow to the primary would use 400/s if consistency and routing permit it. This assumes independent resource rates; replicas consume WAL, networks and storage, and updates can delay replica freshness. Measure lag, tail behavior and health under the same write mix, then test failure of one replica and reject or constrain reads if the reserve collapses.

## SD-SCALE-10

Three partitions allow no more than three consumers to hold nonempty assignments in the same group. Repartitioning many distinct keys may spread work at the cost of state transfer and ordering/partition mapping effects. A truly hot key remains on its ordering partition unless a domain rule permits decomposing independent work. Test order with sequence assertions, duplicate delivery, lag and assignment changes. Separately test cache coalescing and bounded read fallback, and never let stale eligibility authorize durable work.

## SD-SCALE-12

At 4, normalized runtime `.3 + .7/4 = .475`, speedup `2.1053×` and modeled normalized cost `4×.475 = 1.9`. At 12, runtime `.3 + .7/12 ≈ .3583`, speedup `2.7907×`, cost `4.3`. Both meet 50% baseline; 4 is less costly in the given model. Three workers would take about `.5333`, so four is the first integer that meets the target. These costs exclude overhead, resource sizing charges and changes in serial work.

## SD-SCALE-14

Fix data shape and cache conditions, establish a baseline, and test each intervention independently against the same constant arrival and finite burst windows. Track throughput, p95, actual success, rejects, queue age, DB wait, pooled sessions and cost. Use minimal scoped traffic in a disposable environment, bound request rate and abort at capacity or integrity warning. Cold and warm runs demonstrate startup and cache separately. A valid claim names which resource limit moved and whether it preserved freshness, status and correctness. Report run counts, reproducibility and cloud costs only if actually observed.
