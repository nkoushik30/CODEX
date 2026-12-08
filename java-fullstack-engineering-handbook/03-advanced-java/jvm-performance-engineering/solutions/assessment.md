# JVM performance assessment key

1. Work completed per time versus duration per operation.
2. 99% observations at or below defined percentile; sample/window and workload matter.
3. Creation volume versus live reachable objects retained.
4. Unreachable managed heap objects.
5. Native, stack, metaspace, direct memory, code cache and page cache contribute.
6. Runtime compilation optimizing hot code based on profiles.
7. Cold startup differs from optimized steady state.
8. Warmup, forks, state/input control, result consumption.
9. Consume/check benchmark result or use JMH Blackhole.
10. Runtime events/profiling data such as GC, allocation and execution samples.
11. Where CPU execution samples are concentrated.
12. Which code paths allocate objects.
13. Temporary creation versus unintended persistent reachability.
14. Correlate pause/GC behavior with request impact; correlation alone is not causation.
15. Determines whether object escapes and enables optimizations.
16. Invalidation of optimized assumptions and fallback/recompile.
17. Extra memory retention, contention and management overhead.
18. Heap plus native/runtime/stacks/direct memory and safety headroom.
19. Mean hides tail; small samples make estimates unstable.
20. Load generator omits delays while blocked/waiting and underreports tails.
21. Sampled stack traces aggregated by path.
22. Inspect repeated thread dumps, states, lock owners and JFR/task traces.
23. Startup and JIT/classloading costs differ from steady workload.
24. Baseline, one change, representative correctness/load, target metrics, headroom and revert threshold.
25. Network, queue, serialization, contention, runtime/container constraints and workload mix.
26. Sorted value at one-based ceil(p*n) converted to array index.
27. JDK build, flags, CPU/OS/container, input, workload, forks and warmup.
28. Percentile helper arithmetic and input validation only.
29. It says nothing about actual JVM latency, allocation or throughput.
30. Reproducible benchmark/profiles and production-like end-to-end load evidence. Synthetic percentile checks alone are not JVM validation.
