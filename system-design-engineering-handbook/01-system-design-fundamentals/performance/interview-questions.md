# Performance interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What is latency? | Elapsed delay between defined events. | Treat CPU time as complete response. | Choose start/end for HTTP caller. |
| 2 | What is throughput? | Amount of completed work per unit time under a declared denominator. | Use input rate. | How distinguish failed completions? |
| 3 | What is bandwidth? | Rate/capacity of bytes or bits through defined layer. | Use bytes and bits interchangeably. | Estimate payload observed per second. |
| 4 | RPS versus QPS? | Requests vs storage queries per second at named stage. | Assume 1:1 for cached and multicall operations. | How instrument DB rate? |
| 5 | TPS versus QPS? | Transactions can group queries. Definitions must name the boundary and outcome. | Treat every statement as a whole scenario. | Handle failed transactions. |
| 6 | What is goodput? | Meaningful delivered payload under declared exclusions. | Include network overhead and report as useful. | Can transport bitrate differ? |
| 7 | Response time vs processing? | Response includes queue, service and post-service intervals; service elapsed may include remote wait. | Call all elapsed time CPU. | How measure the queue? |
| 8 | One-way network latency versus RTT? | RTT includes a return path and possibly remote overhead. | Assume RTT/2 is always one-way. | Where do clocks matter? |
| 9 | What determines disk elapsed latency? | Caller and device queueing, caching, device and protocol work. | Use seek time as entire application read. | How verify wait origin? |
| 10 | How define P50? | A designated central percentile by documented interpolation or rank rule. | Assume all tools give same median for even samples. | Compute lower rank case. |
| 11 | How define P95? | A high quantile of the observed population and selected window. | Treat as guaranteed 95% SLA alone. | Count failed outcomes separately. |
| 12 | What causes unstable P99? | Sparse samples, tails from resource waits, and different workload windows. | Treat one four-sample P99 as precise. | How plan sample sufficiency? |
| 13 | Why not average percentiles? | Quantile of pooled data requires joint distributions and counts. | Average instance p99. | What bucket scheme helps? |
| 14 | What is a histogram estimate? | Bucket counts approximate quantiles around defined boundaries. | Expect exact raw samples from interpolation. | Choose bounds near target. |
| 15 | What is tail amplification? | Multiple critical dependencies increase chance at least one is slow, given independence in simple formula. | Assume independence automatically. | Compute five 2% probabilities. |
| 16 | Utilization versus saturation? | Busy fraction versus inability to start work due to limited resource. | Average CPU is complete saturation evidence. | Which queue metric matters? |
| 17 | Why measure queue age? | Old waiting work can violate deadline before count looks high. | Queue capacity guarantees latency. | Inspect rejected work too. |
| 18 | What is Little's Law? | Average in-boundary population equals matching rate times average time under assumptions. | Plug p95 into W. | How use for waiting queue only? |
| 19 | When can't arrival replace completion rate? | Unstable or partial windows and differing cohorts can diverge. | Ignore in-flight boundary requests. | Compare clipping and count. |
| 20 | Finite exact occupancy identity? | Overlapped durations divided by window length. | Unclipped sum for incomplete intervals. | When equals λW with completions? |
| 21 | What if no successes? | Success latency percentile unavailable; report counts separately. | Return zero milliseconds. | What about all timeouts? |
| 22 | What is coordinated omission? | A measurement schedule tied to completions can underobserve waits from late or unoffered arrivals. | All closed-loop observations represent open-loop demand. | Test an independent offered schedule. |
| 23 | What changes in warm runs? | Caches, connections, runtime compilation resources and warmed replicas can change behavior. | Compare a warm baseline to cold change. | How isolate startup? |
| 24 | How validate latency improvement? | Reproduce comparable traffic and data, measure real completion/outcomes and quantify uncertainty. | Report simulated time as benchmark. | Name abort conditions. |
| 25 | Can nominal bandwidth fix small-chat RTT? | It helps bytes per second when serialization dominates; propagation/setup may still dominate. | More bandwidth solves everything. | Estimate transfer lower bound. |
