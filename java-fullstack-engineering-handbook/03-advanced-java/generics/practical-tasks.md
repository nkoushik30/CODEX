# Generics practical tasks

Work in Java 21. Record compiler output for invalid examples as well as runtime evidence for accepted programs. Compare with [worked answers](solutions/practical-tasks.md).

1. Write `Pair<L,R>` and test both generic positions with unrelated types.
2. Write a generic `first` method and define empty-input behavior.
3. Add `<T extends Number>` aggregation and explain why `Number` is a bound.
4. Implement a `? extends T` producer and `? super T` consumer copy.
5. Demonstrate why `List<Integer>` cannot be assigned to `List<Number>`.
6. Compare generic collections with covariant arrays by triggering a checked array-store failure.
7. Write `min` for `T extends Comparable<? super T>` and test a subtype-comparable class.
8. Show target-type inference and diamond inference in a small API caller.
9. Compile an isolated raw-type example, inspect warnings, then eliminate the raw boundary.
10. Inspect one generic class with `javap -c -v`; identify erased descriptors or a bridge method.
11. Demonstrate why `instanceof List<String>` is illegal and use `List<?>` safely.
12. Design a `Class<T>`-accepting factory; report what runtime check it can and cannot perform.
