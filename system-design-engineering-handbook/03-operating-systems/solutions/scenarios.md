# Operating systems scenario responses

## OS-01
Compare process RSS and cgroup memory.current/events to heap; include direct buffers, metaspace, stacks, native libraries and page cache. Capture OOM kill evidence and test under the same limit. JVM max heap is not total container memory.

## OS-02
Check fd count/ulimit, socket state churn, local ephemeral-port range, listen backlog and TIME_WAIT/connection reuse. Add bounded connection pooling and close leaks; verify with load and fd telemetry.

## OS-03
Measure throttled periods, CPU quota, runnable queue and per-hop latency. Reduce concurrency or add capacity within budget; test tail under representative quota rather than only host CPU.

## OS-04
Define whether acknowledgment means process buffer, OS page cache or durable media. Use appropriate fsync/transaction guarantees, ordering and storage semantics; crash-test the target filesystem and document cost/latency tradeoff.

## OS-05
Use bounded executors/queues and backpressure/rejection, enforce request deadlines and downstream semaphores. Observe queue age, memory and saturation; avoid unbounded buffering.
