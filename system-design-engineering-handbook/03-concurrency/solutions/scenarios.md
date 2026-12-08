# System concurrency scenario responses

## SC-01
Use a unique operation key committed atomically with the reservation effect and stored result. Replays return the result; key-payload mismatch conflicts. Reconcile uncertain outcomes through operation lookup.

## SC-02
Issue monotonic fencing tokens and require storage to reject writes with stale tokens. Lease expiry alone cannot stop a paused process from resuming.

## SC-03
Measure lock wait and key skew. Preserve invariant with atomic conditional update or partitioned sequencing; batch where semantics allow, bound waiting and reject/queue under explicit policy.

## SC-04
Measure arrival/service rates, in-flight work, queue age, CPU and dependency saturation. Limit concurrency, apply backpressure/load shedding and avoid retries multiplying load. Scale only at the bottleneck.

## SC-05
Choose whether writes are rejected, serialized to one authority or reconciled with conflict rules. Define user-visible behavior, durable conflict history and deterministic recovery; no design simultaneously guarantees unconstrained availability and strong consistency under arbitrary partition.
