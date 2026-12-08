# System concurrency scenarios

## SC-01 · Duplicate reservation
Network retry submits the same reservation twice while a response is lost. Design idempotency, atomic storage and lookup.

## SC-02 · Stale lease owner
A worker pauses past lease expiry then resumes and writes after a new owner acquired the lease. Prevent stale writes.

## SC-03 · Hot inventory row
One popular item creates lock contention and high p99 latency. Preserve stock correctness and restore throughput.

## SC-04 · Oversubscribed service
Concurrency rises but throughput plateaus and queue time explodes. Apply queueing/capacity evidence and controls.

## SC-05 · Regional partition
Two regions accept conflicting updates during a network partition. Define consistency and recovery semantics.
