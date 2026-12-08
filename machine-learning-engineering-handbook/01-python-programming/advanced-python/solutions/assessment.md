# Advanced Python assessment answer key

Compare against the [assessment](../assessment.md).
1. Suspends a generator while retaining its frame.
2. StopIteration.value on exhaustion.
3. Process incrementally with less intermediate storage.
4. Bindings from enclosing lexical scope.
5. Preserve wrapped metadata and __wrapped__.
6. Scoped entry and cleanup behavior.
7. Type relationships for static analysis.
8. No.
9. Reclaims common acyclic objects when references reach zero.
10. Cyclic garbage collection.
11. Concurrent Python bytecode execution in applicable CPython builds.
12. Often for overlapping I/O or native code releasing the interpreter lock.
13. CPU parallelism when overhead is justified.
14. Cooperatively at await points.
15. Long synchronous work on its thread.
16. Bounded admission/queueing when producers outpace consumers.
17. TypeError.
18. Traced Python allocations, not RSS.
19. Require the whole string to satisfy the grammar.
20. Wrapped name and __wrapped__ reference, among other metadata.
21. Catch StopIteration and inspect value.
22. Cancellation propagated at an await point.
23. All workers wait for tasks queued to same saturated pool.
24. Repeat representative work and record runtime, inputs and boundary.
25. No.
26. Record safe categories and omit raw sensitive payloads.
27. [3].
28. [2,6,5].
29. Generator retains bounded working state, but measure and include source/parser buffers.
30. Benchmark and compare processes/native vectorization; GIL can limit bytecode parallelism.
31. Move blocking parse into bounded executor or async implementation and test cancellation.
32. Run a deterministic fixture against valid, boundary and rejected inputs.
33. Run a deterministic fixture against valid, boundary and rejected inputs.
34. Run a deterministic fixture against valid, boundary and rejected inputs.
35. Run a deterministic fixture against valid, boundary and rejected inputs.
