# Advanced Python worked practice

Compare with [the tasks](../practical-tasks.md).

1. List the iterator for values "-2","0","3" and expect 3 only. Parsing occurs as the iterator is consumed.
2. For [2,4,-1], expect 2, then 6, then 5 and StopIteration with final value 5.
3. multiplier(2)(5) is 10 and multiplier(3)(5) is 15. The factor is captured in each lexical closure.
4. Use @wraps and assert the wrapper name, docstring and result match its wrapped operation.
5. Append a value, raise, and check original contents. Normal exit leaves edits committed.
6. Use uppercase IDs and signed decimals as accepted examples. Reject lowercase, NaN, embedded newline and repeated equals.
7. reduce with initial zero returns zero; without an initial value on empty input raises TypeError.
8. Use repeatable local workload and compare elapsed wall times over multiple runs. Record interpreter/version and note GIL, native code and scheduling effects.
9. Run a short local blocking function through loop.run_in_executor and verify another coroutine can progress. Do not block real production calls.
10. Use tracemalloc for a bounded example comparing a generator with a list comprehension. Report interpreter and workload along with peak traced allocations.
11. Declare TypeVar and Callable generic signature. Static hints aid analysis but do not validate arbitrary data at runtime.
12. Keep the simple comparison inline only while its meaning remains immediately clear.
13. Report safe row number and stable category through logging, and verify no payload value appears in captured records.
14. Test valid full string and invalid prefix/suffix to avoid partial matching.
15. Time repeated representative runs after warmup and pair time with work count. Don't infer deployment performance from a tiny fixture.
16. Show two objects referencing one another and explain refcount alone cannot reclaim the unreachable cycle, while cyclic GC handles eligible tracked cycles.
