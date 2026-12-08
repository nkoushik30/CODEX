# Performance guided labs and independent exercises

Run `python performance_lab.py` and `python -m unittest discover -s tests -v` from this module's `lab`. Use scratch data for experiments. The [worked answers](solutions/practical-tasks.md) separate numerical fixtures from measured behavior.

## Rate units and window scope

**SD-PERF-01 · Guided.** Derive RPS, attributed QPS and attributed TPS for four finished requests in 0.01 s with two queries and one transaction per request. Contrast tracing work attached to completed requests and counting actual DB events by their own timestamps.

**SD-PERF-02 · Independent.** In four seconds 500 requests arrive, 460 finish and 12 finishes are failed. Completed requests include 690 queries and 100 transactions. Compute offered/finished/successful RPS and attributed database rates. Identify what cannot be inferred about performance of the 40 unfinished difference without knowing boundary crossings.

## Bandwidth, payload and fixed costs

**SD-PERF-03 · Guided.** Confirm the fixture's 3.2 Mbit/s application payload. Convert 16 Mbit/s to decimal MB/s and find the serialization bound for an 8 MB file. Contrast with adding measured handshake and propagation delays.

**SD-PERF-04 · Independent.** A 7.5 MB payload uses a 30 Mbit/s bottleneck. Assume 60 ms fixed network/setup latency and 140 ms before sending. Estimate a no-overlap lower-bound response time. Repeat for cached connections with 15 ms fixed delay and explain what must be measured to verify the estimate.

## Response, processing and wait

**SD-PERF-05 · Guided.** For every fixture request, tabulate caller arrival, service start, work end and received. Verify the decomposition. Explain why tracking worker elapsed time doesn't give CPU consumption and why the post-work gap is not necessarily just network.

**SD-PERF-06 · Independent.** Four arrivals `[0,2,2,8]` ms occupy one FCFS worker for `[3,4,1,2]` ms with post-work times `[1,1,3,0]` ms. Compute timestamps and phases. Determine whether the order of received responses matches input order. Use a synthetic trace or a scratch adaptation of `fcfs` that continues allowing the worker to be released at work end.

## Percentiles and tail metrics

**SD-PERF-07 · Guided.** Rank `[7200,2200,5500,3100]` µs with p50/p95/p99 nearest-rank. Add one finished timeout and compare `success_p99_us` with failure count. Explain why the percentile may remain unchanged while user outcomes worsen.

**SD-PERF-08 · Independent.** One server reports p99 500 ms over 100 observations and another 45 ms over 10,000. Explain why their arithmetic or weighted mean isn't fleet p99. Design compatible histogram bounds around a 100 ms target and describe how to combine bucket counts and outcome cohorts.

## Utilization and saturation

**SD-PERF-09 · Guided.** From the 10,000 µs fixture window compute one worker's modeled utilization from work intervals. Compare disk I/O bottleneck where CPU is low and pending operations increase. Write two metrics that would disambiguate them.

**SD-PERF-10 · Independent.** A worker pool appears 60% utilized. Many operations wait seconds on a single DB key even though other app workers remain idle. Design an isolated experiment identifying actual constrained resource, per-key symptoms, and what to change before adding app workers.

## Queueing and Little's Law

**SD-PERF-11 · Guided.** Verify fixture relation `400/s × 0.0045 s = 1.8`. Clip a request past either window boundary and explain why `completed/window × mean time` won't necessarily reconstruct occupancy inside the window.

**SD-PERF-12 · Independent.** Over a stable observed interval a pool queues about 2,000 work items/s, mean queue delay 0.03 s and mean worker elapsed interval 0.01 s (one visit per item). Compute mean queued, executing and total in-boundary count. Contrast with 150 extra items/sec piling up during an overload.

## Controlled verification and measurement evidence

**SD-PERF-13 · Guided.** Change the fixture arrivals to a relative surge but keep work durations fixed. Record queue wait, complete rate and rejected work if an external cap is modeled. Label everything simulated and specify fields required to compare against a measured local system.

**SD-PERF-14 · Independent.** Compare a closed-loop stress client with an open-loop offered workload for a service with occasional stalls. Specify reproducible seed/workload, windows, warmup, safety bounds, data and credentials boundaries, latency quantiles, load, admission and failure metrics. Design one scenario in which closed-loop alone understates queueing.
