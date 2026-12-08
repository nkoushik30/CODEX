# Functional programming assessment

1. Define a functional interface.
2. What target information gives a lambda its type?
3. Explain effectively final capture.
4. Do captured objects become immutable?
5. Name the three stream pipeline stages.
6. Why are intermediate stream operations lazy?
7. Contrast map and flatMap.
8. What does a terminal operation do?
9. Can a stream be consumed twice?
10. What equality rule does distinct use?
11. When is reduce appropriate?
12. Why is associativity necessary for parallel reductions?
13. How should duplicate toMap keys be handled?
14. What does groupingBy produce?
15. What mutability does Stream.toList promise?
16. When is Optional appropriate?
17. Contrast orElse and orElseGet.
18. Why should peek not carry required effects?
19. Name two parallel stream risks.
20. Why can common-pool blocking be harmful?
21. How should checked exceptions be treated?
22. Compare a loop and stream for complex branching.
23. What JMH design improves benchmark credibility?
24. Name a test for a parallel collector.
25. How preserve deterministic output ordering?
26. What can a lambda capture with respect to a local variable?
27. Why is external shared mutation risky in a pipeline?
28. What does the fixture validate?
29. Name a limitation of local stream tests.
30. What evidence is required to validate this design?

## Completion check
Run the Java 21 verifier. Explain when stream semantics clarify the transformation and when an imperative loop would be easier to maintain.
