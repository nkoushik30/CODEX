# Generics assessment

Answer without consulting the [key](solutions/assessment.md). Include compiler evidence where requested.

1. State two benefits of generics.
2. Define a type parameter.
3. Define an upper bound and give an example.
4. Are `List<Integer>` assignable to `List<Number>`? Explain.
5. Why do arrays allow covariance, and what risk follows?
6. What operations are safe on `List<?>`?
7. State PECS in terms of data flow.
8. Write a method signature that copies from a producer to a consumer.
9. What can be added to `List<? extends Number>`?
10. What is the read type of `List<? super Integer>`?
11. Distinguish a generic method from a generic class.
12. What is type inference and one constraint on it?
13. Why are raw types unsafe?
14. Describe erasure.
15. Why is `new T()` unsupported?
16. Why is generic array creation restricted?
17. What does `instanceof List<?>` establish?
18. What is heap pollution?
19. Why cannot a static member refer to class T?
20. What problem does a bridge method solve?
21. Explain `Comparable<? super T>`.
22. What is capture conversion?
23. What runtime check can `Class<T>.cast` perform?
24. How can erasure create overload clashes?
25. When should an API avoid wildcards?
26. Give one safe legacy raw-type boundary strategy.
27. Name two compile-time tests for a generic library.
28. What is the danger of an unchecked cast?
29. What source and binary checks should accompany a public signature change?
30. What evidence is required to validate this design?

## Completion check

Run the Java 21 fixture and explain its limitations. Propose validation for a public library release, including client compilation and binary compatibility checks.
