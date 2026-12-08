# Capacity estimation for a service

Follow [performance](../performance/theory.md) and [reliability and availability](../reliability-and-availability/theory.md). Build an evidence ledger for traffic, retention, network, cache, compute and database connections. Every number here is a synthetic assumption or a mathematical consequence. Measure production baselines or representative workloads before purchasing or configuring infrastructure.

## Keep assumptions attached to units

The fictional Dispatch Library serves browser sessions that look up route calendars and submit bookings. Reads and writes have different paths. A cache applies only to reads. For the first estimate assume 120,000 monthly active users (MAU), 36,000 daily active users (DAU), two sessions per active user per day, six minutes per session and 12 API calls per session. Define active as performing an eligible operation. DAU counts distinct users in a day. MAU counts distinct users in an explicitly named month or rolling period. Summing DAU counts repeatedly active users again. Here the same population and cohort definitions allow 36,000 / 120,000 = 30% for the sample day's active share. Use first-party activity evidence and check windows before comparing the ratio across products.

| Quantity | Formula and assumptions | Worked result | Limitation |
|---|---|---:|---|
| Sessions per day | DAU × sessions per active user per day | 36,000 × 2 = 72,000 sessions/day | Returning and one-off users have distinct usage. |
| Concurrent sessions | daily sessions × mean session duration ÷ seconds/day | 72,000 × 360 ÷ 86,400 = 300 mean sessions | Uses a stable or appropriately bounded interval. Peak sessions need a separate arrival profile. |
| Requests per day | sessions/day × average calls/session | 72,000 × 12 = 864,000 requests/day | Counts only the defined API boundary. Add polling, retries, jobs and fan-out where they apply. |
| Average traffic | daily requests ÷ seconds/day | 864,000 ÷ 86,400 = 10 requests/s | The day average smooths regional and event bursts. |
| Peak traffic | average request rate × assumed peak multiplier | 10 × 5 = 50 requests/s | Specify a practical peak interval such as the busiest one-minute bin. Use measured peaks and bursts when available. |
| Read and write split | peak × each operation share, with 4 reads per write | 50 × 4/5 = 40 reads/s, 50 × 1/5 = 10 writes/s | Peak mix may differ from average mix. Measure costs by endpoint as well as counts. |

Rate and concurrency measure different dimensions. Six minutes of session activity interact with session arrival rate. Individual requests may occupy a resource for only milliseconds. Apply Little's Law `L = λW` to a stable window and matching boundary and units. Maintain an input table that identifies which assumptions are observed, projected or synthetic, and note each factor's applicable time window.

## Size data and transport

Assume each write appends a 1,000-byte record, daily traffic and the 4:1 mix are steady, and records expire after 30 days. Average write rate is 10 × 1/5 = 2/s. Append volume is 2 × 86,400 = 172,800 rows/day. At steady retention the ledger contains 172,800 × 30 = 5,184,000 rows. Logical data is 5,184,000 × 1,000 = 5,184,000,000 B, or 5.184 decimal GB. Index bytes estimated at 25% add 1.296 GB, giving 6.48 GB per copy. Three total copies require 6.48 × 3 = 19.44 GB. If the policy requires three replicas plus a primary, use four copies instead. Real designs also estimate row and page overhead, free space, log bursts, compaction or vacuum, compression and backups. Use actual table and index measurements once available. Plan garbage collection and representative retention age distributions, especially when deletions lag.

Bandwidth is a rate. At 50 requests/s, using 500 B/request inbound and 2,000 B/response outbound, ingress is 25,000 B/s or 0.2 Mbit/s and egress is 100,000 B/s or 0.8 Mbit/s. Multiply bytes per second by eight to get bit/s. Track directions separately for link capacity and billing. If each peak write sends one 1,000 B payload to two replica destinations, replication adds an estimated 10 × 1,000 × 2 = 20,000 B/s outbound on the relevant datastore boundary. Real network demand adds TLS, headers, acknowledgements, database log overhead, retries, batching and fan-out. Avg payload gives an expectation and can understate a burst of large responses. Apply the same evidence discipline to asynchronous traffic and cold-cache fills.

## Estimate working memory and cache

Assume 60,000 hot keys, 512 B value and 128 B/key for keys and estimated metadata. Working set before headroom is 60,000 × (512 + 128) = 38.4 decimal MB. At desired occupancy of 70%, allocate 38.4 ÷ 0.70 ≈ 54.86 MB for the modeled components. Do not multiply by a hit rate to size memory. Measure reuse distances or hit curves with realistic request traces and test miss storms. Include serialization, allocator overhead, index structures, eviction policy, replication and operational headroom. In-memory RSS can retain allocator pages after keys are removed. Compare actual resident memory and useful dataset size. [Redis memory optimization](https://github.com/redis/docs/blob/main/content/operate/oss_and_stack/management/optimization/memory-optimization.md)

With a 75% read hit rate, 40 × (1 − 0.75) = 10 reads/s reach origin at peak. Add 10 writes/s to estimate 20 origin requests/s. A cold cache can raise it back to 50 requests/s with the same mix. Consider protection for the DB and safe load shedding during cache recovery.

Process memory sizing is separate. Suppose a worker has 160 MiB resident baseline, supports 40 in-flight requests within the modeled envelope and holds 256 KiB private working state per request. In-flight memory is 40 × 256 KiB = 10 MiB, so baseline plus transient is 170 MiB. Adding a 20% allowance for growth or runtime overhead gives 204 MiB. At a 70% ceiling consider a capacity envelope of 204 ÷ 0.70 ≈ 291.43 MiB per worker, rounded up in usable provider sizes. Explain overlap between allowances before applying both in a real design. Task memory differs from isolated process RSS and container accounting can differ. Validate measurements under representative peak traffic and failure cases. Kubernetes uses memory requests in scheduling and memory limits in resource enforcement. Derive configured requests and limits from evaluated workload and failure handling. [Kubernetes resource management](https://github.com/kubernetes/website/blob/release-1.34/content/en/docs/concepts/configuration/manage-resources-containers.md)

## Size compute and pool budgets

Forecast 20% yearly growth, a steady peak multiplier and a stable mix. After two years, multiplier is `1.2² = 1.44`. Forecast origin peak is 20 × 1.44 = 28.8 requests/s. Use a hypothetical 12 origin requests/s per worker at the boundary of acceptable behavior. If the planned utilization limit of that capacity is 70%, each contributes 8.4 requests/s of modeled usable capacity. Round upward `ceil(28.8 / 8.4) = 4` surviving workers. Configure five to tolerate one unavailable worker at the modeled demand. If a single zone hosts two or more workers, the one-worker calculation does not model a complete zone outage. Recalculate placement and survival requirements with domain failures. If an observed load test already reports a supported rate at the desired utilization and latency, account for it explicitly before multiplying by another headroom factor. Record CPU, memory, I/O and request latency, and test representative mixtures and burst durations.

Database concurrency and configured connections describe different limits. Assume each origin request occupies a connection for an average of 80 ms total during steady busy windows. With matching boundaries, 28.8 requests/s × 0.08 s/request = 2.304 average connections in use. This does not bound burst concurrency. Five workers with max pool size three can open 15 connections. A temporary rolling surge of two workers can open (5 + 2) × 3 = 21. With five remaining slots reserved for operations or other explicit clients the minimum plan totals 26 connection slots, subject to the DB's reservation semantics and other loads. Prefer a known admission policy and distinguish configured, active and waiting connections. Validate queue waits and tail behavior instead of increasing pool limits automatically. PostgreSQL sizes some resources based on its configured maximum and distinguishes reserved connections. [PostgreSQL resource configuration](https://github.com/postgres/postgres/blob/REL_17_STABLE/doc/src/sgml/config.sgml)

## Make a credible estimate

```mermaid
flowchart LR
    Users[Active users and sessions] --> Traffic[Request peak and mix]
    Traffic --> Cache[Read cache and origin traffic]
    Traffic --> Network[Link and transfer rates]
    Traffic --> Writes[Writes and retained bytes]
    Cache --> Compute[Worker capacity and pools]
    Writes --> Replicas[Copies and replication stream]
```

The largest uncertainty in the example could be a lower hit rate or an increased peak multiplier. At 50% hit rate and a steady mix, peak origin rises to 30 requests/s before growth. Under two-year growth, projected origin demand is 43.2 requests/s. At 8.4 each, `ceil(43.2/8.4) = 6` workers must survive, and seven would cover one unavailable worker. Document a baseline and a high case for each critical assumption. Use enough margin for measurement variance, growth and failure without double-counting, and validate the design at a chosen business time horizon.

From `lab` run `python capacity_lab.py` and `python -m unittest discover -s tests -v`. Tests cross-check rates, retention, network, cache, connection and replica-count arithmetic under the selected assumptions. The fixture rounds allocated storage and countable capacity upward, and uses exact fractions for intermediate estimates. Unit tests establish arithmetic behavior under given inputs. They do not measure service capacity or validate the infrastructure. Primary source files linked here were accessed on 2026-12-08.
