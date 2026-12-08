# Worked answers to performance exercises

## SD-PERF-02

Offered 125 RPS; finished 115 RPS; successful `(460−12)/4=112` RPS. Attributed QPS `690/4=172.5`, TPS `100/4=25`. A 40-event difference can reflect work still in flight, rejection, loss, health definition or mismatched presence of requests starting before/ending after the window. Track both lifecycle and boundaries before labeling 40 as an unfinished or failure cohort.

## SD-PERF-04

Payload is 60 Mbit. At 30 Mbit/s serialization needs at least 2.0 seconds under the ideal assumption. Sequential 60 ms plus 140 ms gives 2.20 s. With 15 ms it gives 2.155 s. Compare against timestamped actual bytes, connection setup paths, service computation, throughput, overhead and queueing. Overlap or buffering can change timing; document whether each duration is on the critical path.

## SD-PERF-06

| Input index | Arrival | Work start | Work end | Received | Queue | Work | After-work |
|---:|---:|---:|---:|---:|---:|---:|---:|
| 0 | 0 | 0 | 3 | 4 | 0 | 3 | 1 |
| 1 | 2 | 3 | 7 | 8 | 1 | 4 | 1 |
| 2 | 2 | 7 | 8 | 11 | 5 | 1 | 3 |
| 3 | 8 | 8 | 10 | 10 | 0 | 2 | 0 |

Values in ms. Fourth response is received before third even though worker starts in FCFS order. Use a distinct completion/receipt timestamp. Response intervals are `4,6,9,2` ms. Throughput within a window depends on chosen receipt or work complete event. Do not reorder inputs to make received order monotonic by index.

## SD-PERF-08

A percentile estimates a rank within its own distribution and cannot be averaged into another percentile from available summaries. Two distinct underlying distributions can share p99 values but yield different joint p99. Collect histogram buckets with shared units and cuts near 100 ms (for example 25, 50, 75, 100, 125, 200, 500 ms and overflow) and merge cumulative counts by matching bound over comparable windows. Gate labeled latency by request and outcome schema and report totals and failures. Interpolation within a bucket remains an estimate.

## SD-PERF-10

Record queue/wait by key, lock time and blocker ownership at DB, pool waits, CPU and progress across workers. Generate safe, isolated workload with balanced and hot-key inputs at equal offered rates. Check if tail and failures concentrate on lock or pool waits. Reduce lock duration or improve invariant representation before scaling replicas. Preserve transaction correctness; verify loss/duplicate/retry behavior under the new locking strategy.

## SD-PERF-12

Under same stable flow and one visit per item, queued `2000×.03=60`, executing `2000×.01=20`, total mean within these two intervals `80`. A growing backlog is not stationary, and input/completion rates differ. Use finite-window occupancy and incomplete work counts, or stabilize first. Do not conclude that mean 80 establishes a p95 or a safe hard concurrency limit.

## SD-PERF-14

Closed-loop clients wait to respond before issuing next request, so stalls reduce offered arrivals and can omit long observed wait under real independent traffic. Compare against a fixed offered schedule under a safety-bounded local workload. Record generator's intended and actual sends, accepted, rejected, timed out and finished outcomes; keep warmup, schema, data, hardware and per-stage boundaries identical between comparisons. Set max rate, total requests and abort rules; use disposable synthetic data and report all failed runs.
