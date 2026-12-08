# Functional programming assessment key

1. An interface with one abstract method.
2. A compatible target functional-interface type from assignment or invocation context.
3. A captured local cannot be reassigned after initialization.
4. No; the referenced object may be mutable.
5. Source, intermediate, terminal.
6. Pipeline work is deferred until a terminal consumes it.
7. map transforms one item; flatMap transforms then flattens nested streams.
8. Executes the pipeline and produces/consumes a result.
9. No, create another stream from the source.
10. equals semantics.
11. Combining values associatively to one result.
12. Parallel partitioning may regroup operations.
13. Merge by an explicit business rule or reject duplicates.
14. A map from classification keys to downstream results.
15. Unmodifiable list.
16. For a return value that may be absent.
17. orElse evaluates fallback eagerly; orElseGet defers Supplier invocation.
18. Laziness and optimizations mean it may not run; effects should be explicit.
19. Overhead, ordering changes, shared-pool contention, shared-state races.
20. Blocking tasks can occupy threads needed by unrelated common-pool work.
21. Preserve the checked-failure contract by explicit adaptation or boundary handling.
22. Use the form that makes branching and side effects easiest to understand/debug.
23. Warmup, multiple forks, representative inputs, stable JDK and allocation profile.
24. Repeated seeded input, exact output and unique-ID/count assertions under parallel execution.
25. Sort explicitly or use an ordered source/collector contract.
26. Final or effectively final local variables.
27. Races, hidden coupling and non-deterministic results.
28. The synthetic filtering, totals, order and unmodifiable output contract.
29. It does not establish speed, concurrency under production load or domain correctness.
30. Passing Java 21 checks plus application-level correctness; performance claims need representative JMH or production measurements.
