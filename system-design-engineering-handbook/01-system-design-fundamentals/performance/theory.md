# System performance: throughput, latency and saturation

**Prerequisites:** [scalability and queue planning](../scalability/theory.md). **Outcome:** define a measurement population and window, explain where response time accumulates, compute common throughput measures, and interpret percentiles and Little's Law with their boundaries. The executable lab uses a deterministic one-worker model. It does not run a deployed service or estimate actual database speed.

## Define the work and unit

Throughput is the amount of completed work divided by elapsed time. Offered load is arrivals per unit time, admission is what the system accepts, and completed throughput is final outcomes under the measurement contract. Successful throughput counts only completed results that satisfy the chosen criterion. A system can admit fewer requests while reporting a high success ratio among admitted requests. Do not hide rejections, client timeouts or queueing by switching denominators. RPS counts HTTP or operation requests, QPS counts queries crossing the chosen data boundary, and TPS counts transactions matching a defined transaction policy. They are distinct. A request can spawn multiple SQL queries, use a transaction including multiple statements, or use cached data without any query. An attempt sent to a replica can add QPS while the client still sees just one request. Use native event timestamps for measured DB or link rate; the fixture's attributed QPS and TPS are totals attached to request completions and are not independent DB telemetry.

Bandwidth is a capacity or traffic rate in bits/s or bytes/s with a named layer. Goodput counts meaningful delivered payload excluding defined overhead and retransmissions. For example 1,000 bytes per received response at 400 responses/s is 400,000 payload bytes/s or 3.2 decimal Mbit/s. Application payload does not count TCP, TLS, framing or retransmission. An 8 MB decimal object over a 16 Mbit/s bottleneck takes at least 4 seconds for serialization at that rate, separate from propagation, connection setup, queue, loss and processing. High bandwidth does not magically remove a long request-response round trip.

## Response time and execution boundaries

```mermaid
sequenceDiagram
    participant Client
    participant Queue
    participant Worker
    participant Store
    Client->>Queue: Ready to enter measured boundary
    Note over Queue,Worker: Queue delay
    Queue->>Worker: Service begins
    Worker->>Store: Disk or remote operation
    Store-->>Worker: Result
    Worker-->>Client: Response reaches reader
```

The lab measures elapsed response time `received−arrival`. It splits into `start−arrival` queue wait, `work_end−start` processing interval, and `received−work_end` post-processing tail. That processing interval includes synchronous I/O wait or downstream work where present, so it is not CPU time. The post-processing tail can include serialization, network transit, buffering and client receive. The fixture uses one same-clock timeline and does not identify actual network latency. In a distributed trace, show client and server measurement boundaries, clock skew and instrumentation rather than subtracting arbitrary wall-clock times across hosts. Round-trip network measurements differ from one-way timing and can include remote scheduling. TCP and TLS setup matter when connections are cold. DNS/cache state, retry and probe traffic must be consistent in comparisons.

Disk or storage latency has its own layers: caller queue, kernel scheduling, device or network execution, cache hits, serialization and synchronization policy. Disk service time differs from a call's elapsed wall time. A slow ORM operation can be waiting for a connection, lock, planner, disk reads or result decoding. Split the spans, check database and host telemetry, and verify the specific bottleneck using controlled changes. Linux pressure stall information includes time during which tasks are held up by CPU, memory or I/O resource pressure. CPU percentage alone can miss lock waits, I/O waits, quota throttling and overloaded partitions. The [lab](lab/performance_lab.py) models no hardware or downstream execution.

## Tail latency and how to aggregate it

A percentile describes ranked observations in a named cohort and window. With the nearest-rank method used here, sorted observations `[2200,3100,5500,7200]` microseconds have p50 at rank `ceil(0.50×4)=2` or 3100, and p95 and p99 both select 7200. Other percentile conventions interpolate, so document the method. Many high-percentile results for a tiny sample repeat the maximum; this is not high-confidence tail evidence. Tail latency refers to slow but significant observations, often arising from queueing, long requests, garbage collection, pauses, retries, a slow region or variable storage work. For independent parallel calls with a 1% chance each of missing a threshold, the chance at least one of ten misses is `1−.99^10 ≈ 9.56%`. Real fan-out can correlate, and actual end-to-end latency needs measurement.

A per-instance p99 is not something you can average into global p99. The fraction of requests and full bucket counts differ across instances. Combine histogram populations with compatible bounds and scope, or combine appropriate distribution sketches and document approximation. In Prometheus histogram queries, using `histogram_quantile` estimating within buckets differs from exact ranking raw samples. Choose bucket resolution around objectives, retain count and error metadata, and separate release cohorts or request paths where meaningful. Do not average recent short-window percentages when the correct denominator is all eligible observations. Separately report completed failed or timed-out outcomes when displaying a success-latency percentile. A timeout can be unobserved in a server's success samples. Avoid coordinated omission: a closed-loop load generator can issue fewer requests during stalls and miss the queue that an independent arrival process would create. Use an offered-arrival plan, record rejected work and document when results are open-loop or closed-loop.

## Utilization, saturation and queueing delay

Utilization is the busy fraction or resource use relative to a defined ceiling. Saturation is unable-to-start work for lack of resource, often reflected as a queue, waits or throttling. High utilization without observed queueing is possible at a steady smooth workload. Bursty demand, variable processing time and shared resources create long waits even at an apparently acceptable average utilization. Test representative arrival patterns. A useful signal is per-stage rate plus queue length/age and percentile delay, rather than a host-average CPU graph. Use bounded queues, backpressure and explicit rejection before durable acceptance where the contract allows. Confirm that a client retry uses the same scope/key if prior outcome is uncertain.

Little's Law says `L = λW` for a suitable stable population and consistently defined long-run boundaries, with finite expected values. `L` is average count in system, `λ` a matching average arrival/completion rate under stability, and `W` average time in that same system. It does not assume FIFO or a particular arrival distribution for its core long-run relationship. It also does not supply a percentile or independently guarantee stability. A backlog still growing violates use of arrivals, completions and a stationary window as though they were interchangeable. An application can apply it consistently to a queue only when `L` counts waiting requests, `W` counts wait duration and `λ` describes requests flowing through that queue. Keep units paired: at 400 requests/s and 4.5 ms average time, mean in flight is `400×0.0045 = 1.8`.

The code integrates overlapping in-flight spans inside a half-open `[start,end)` window. For a completely observed population whose arrival and receipt intervals lie within that window, time-weighted occupancy equals sum of response durations divided by elapsed time. That finite accounting identity leads to an experimental cross-check: multiplying count/window by mean duration gives same occupancy. In a partial window, requests already in flight or still waiting may contribute overlapping time without corresponding arrivals or completions belonging to the window. Inspect both populations before applying the stable long-run interpretation. No completions means no observed response percentile, not latency zero.

## Worked fixture and verification

There is one FCFS worker. Inputs are ordered arrivals `[0,1000,1000,6000]`, service intervals `[2000,4000,2000,1000]` and received-after-work gaps `[200,500,200,100]`, all microseconds. FCFS uses `start=max(arrival,previous_work_end)` and returns responses at `work_end+after_work`. The post-work gap does not reserve the worker. A trace of all four has total 8,000 µs queueing, 9,000 µs processing and 1,000 µs post-work time. All four finish within 10,000 µs, giving 400 offered and completed/s, an attributed 800 QPS and 400 TPS under declared fixture metadata. Response durations are 2,200, 5,500, 7,200 and 3,100 µs. The mean is 4,500 µs. For this one known worker, processing utilization over that window is 90% in the model; if work overlapped across servers, summing busy time would need division by capacity and explicit utilization definition.

**Beginner:** calculate queue and response durations without the program and compare. **Intermediate:** move the measurement window; verify arrival, completion and overlap membership differ. **Advanced:** model a timeout, keep it in completed outcomes, and show how a success p99 alone would mask failure. Then design a safe local measurement plan with repeat counts, offered schedule, warmups, run environment, precision, error budget and abort criteria. To execute the lab from `lab/` run `python performance_lab.py` and `python -m unittest discover -s tests -v`. No real performance result is implied by output. Use the [guided practice](practical-tasks.md) and [scenarios](scenarios.md) to test each claim.

## KEY NOTES FOR REVISION

- Separate offered, admitted, completed and successful work, and specify each unit and window.
- Response, queue wait and worker elapsed intervals belong to explicit boundaries. Elapsed service isn't CPU time.
- Report p50/p95/p99 method, population, count, failures and window. Do not average instance p99s to get fleet p99.
- Utilization, saturation and throughput answer different questions, especially under burst and skew.
- Use Little's Law with consistent occupancy, flow, duration and steady-state assumptions. A finite complete trace can check the arithmetic separately.
- A queue simulation, unit test and deployed benchmark are different evidence.

## Research notes

Verified on 2026-12-08 against [Prometheus histograms and summaries](https://github.com/prometheus/docs/blob/main/docs/practices/histograms.md), [OpenTelemetry metrics data model](https://github.com/open-telemetry/opentelemetry-specification/blob/main/specification/metrics/data-model.md), [HdrHistogram and coordinated omission](https://github.com/HdrHistogram/HdrHistogram#corrected-vs-raw-value-recording), and [Linux pressure stall accounting](https://github.com/torvalds/linux/blob/v6.12/Documentation/accounting/psi.rst). The [original Little's Law proof](https://doi.org/10.1287/opre.9.3.383) was inaccessible from the environment, and the chapter's calculations were verified through arithmetic and fixtures.
