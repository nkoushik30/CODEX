# Functional Java practical tasks

1. Implement a `Predicate<Order>` and compose it with `and` and `or`.
2. Convert an anonymous comparator to a lambda and method reference where readable.
3. Use `map` to normalize strings and `flatMap` to flatten nested lists.
4. Group active orders by customer and define duplicate aggregation behavior.
5. Use `toMap` with an explicit merge function for repeated keys.
6. Demonstrate stream laziness with a counter and a terminal operation.
7. Compare `Stream.toList()` with a mutable collection result.
8. Model a missing lookup with Optional; compare `orElse` and `orElseGet` evaluation.
9. Explain why mutating a shared list in `forEach` is unsafe in a parallel stream.
10. Design an associative reduction for counts and show why subtraction is not one.
11. Rewrite a complex stream as a loop and compare debuggability.
12. Propose a JMH comparison of loop and stream without inferring speed from one run.
