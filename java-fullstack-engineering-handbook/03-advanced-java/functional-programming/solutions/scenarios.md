# Functional Java scenario solutions

## FP-01
Use a merge function such as `Integer::sum` only if aggregation is the business rule. Otherwise collect duplicates and report a conflict. Test empty input, duplicate values and overflow policy.

## FP-02
Streams are lazy; intermediate operations execute only when a terminal operation consumes the pipeline. Put required effects in an explicit terminal operation or outside the transformation; reserve peek for diagnostics.

## FP-03
The shared ArrayList is not a concurrent collector. Use `toList` or a collector, then verify size and unique IDs across repeated seeded workloads. Side effects still need separate synchronization/ownership.

## FP-04
`orElse(expensive())` evaluates the argument eagerly. Use `orElseGet(this::expensive)` to defer fallback until absent; test invocation count.

## FP-05
Benchmark equivalent work with JMH, realistic sizes, warmup and forks on the deployment JDK. Profile allocation and contention. Retain the loop if control flow is clearer or measurements show no useful benefit.
