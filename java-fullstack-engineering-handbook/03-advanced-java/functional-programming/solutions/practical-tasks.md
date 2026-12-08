# Functional Java practical answers

1. Compose predicates with short-circuiting `and`/`or`; test null and boundary policy.
2. Use a lambda for transformations and method reference when it directly names the operation; readability decides.
3. `map(String::trim)` transforms one-to-one; `flatMap(List::stream)` concatenates nested contents.
4. `groupingBy` with downstream `summingInt` has explicit addition semantics.
5. `toMap(key,value,Integer::sum)` resolves collisions; document overflow if totals may exceed int.
6. Intermediate operations do not run until a terminal operation consumes the stream; count invocations before/after.
7. Stream.toList is unmodifiable; Collectors.toCollection(ArrayList::new) is a mutable list.
8. Use `map`/`orElseGet` to keep fallback lazy; `orElse` evaluates its argument first.
9. Shared mutation races and may corrupt state; use a collector or thread-safe ownership pattern.
10. Integer addition with identity zero is associative; subtraction changes with grouping and is invalid as a parallel reduction.
11. Keep the loop if it makes branching, exceptions, or break/continue clearer; no style is always superior.
12. Use JMH forks, warmup, representative sizes/distributions and allocation profiling; pin JDK and report confidence/variance.
