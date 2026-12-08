# JVM performance interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Throughput vs latency? | Completed work rate versus time per operation. | Optimizing one metric only. | Tail? |
| 2 | What is p99? | Value at 99th percentile under defined sample. | Treating as max. | Sample size? |
| 3 | What is allocation rate? | Object/byte creation over time/work. | Equating with leak. | Retention? |
| 4 | What is a memory leak on managed heap? | Unwanted objects remain reachable. | High temporary allocation. | Dominator? |
| 5 | What does GC reclaim? | Unreachable managed heap objects. | Native buffers automatically. | Container memory? |
| 6 | Why can heap be healthy during OOM? | Native/runtime/stack/page usage outside heap max. | Heap-only diagnosis. | cgroup evidence? |
| 7 | What is JIT warmup? | Profile-guided optimization evolves as code runs. | Benchmark first call. | Deopt? |
| 8 | Why use JMH? | Controls JVM benchmark pitfalls with harness/forks. | Hand timing loop. | Warmup? |
| 9 | What is dead-code elimination risk? | JIT removes unused benchmark work. | Ignoring result. | Consume output? |
| 10 | Why multiple forks? | Independent JVM runs reduce process-state bias. | One noisy run. | Report variance. |
| 11 | What is JFR useful for? | Runtime event/profile evidence with low-overhead recording options. | Treating samples exact. | Correlate? |
| 12 | CPU profile vs allocation profile? | Execution hot paths vs object creation sources. | Inferring cause from one. | Retention profile? |
| 13 | What is a GC pause? | Stop-the-world phase may pause application threads. | Every GC pause equivalent. | Collector? |
| 14 | What is escape analysis? | Compiler analysis of object escape enabling optimizations. | Assuming stack allocation always. | Verify how? |
| 15 | What is deoptimization? | Optimized code invalidated and execution falls back/recompiles. | Assuming static optimization. | Evidence? |
| 16 | Why can pooling hurt? | Retention, contention and lifecycle overhead. | Allocation reduction means win. | Measure? |
| 17 | What is container headroom? | Margin for native/runtime growth and bursts under cgroup cap. | Setting heap to full limit. | Include what? |
| 18 | Why measure p95/p99? | Tail user impact hidden by averages. | Reporting only mean. | Segment? |
| 19 | What is a flame graph? | Aggregated stack sample visualization. | Exact time accounting. | Sampling bias? |
| 20 | What do thread dumps show? | Stack/state/blocking snapshot. | Full causal history. | Repeat snapshots? |
| 21 | Why separate cold and warm latency? | Startup/classloading/JIT differ from steady path. | Mixing distributions. | Deployment? |
| 22 | What is coordinated omission? | Load generator fails to record delays when it waits for slow responses. | Trusting naive latency histograms. | Correct harness? |
| 23 | Why tune one variable at a time? | Causal attribution and rollback clarity. | Combining flags blindly. | Interaction later? |
| 24 | What does nearest-rank percentile do? | Selects sorted observation at ceil(p*n) rank. | Calling it universal quantile. | Other interpolation? |
| 25 | What does the lab prove? | Percentile helper behavior on synthetic values. | Claiming JVM performance. | What next? |
