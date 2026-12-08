# Assessment answer key

1. Python specifies behavior. CPython implements it using a particular compiler, object model and interpreter.
2. Source is text. Compiling makes a code object with instructions and metadata. Executing it has an active frame with execution state.
3. The function adds context such as defaults, globals and closures required to call the body.
4. Default expressions are evaluated during execution of the definition. A mutable result can be reused by later calls.
5. Import executes top level module code as needed and normally gives its module name to `__name__`. A program entry has `__name__ == "__main__"`.
6. `-m` uses the module loader and package context and executes the selected module as main.
7. Bytecode is implementation and version specific, including specialization. Assert required program behavior separately.
8. Assignment binds a name. A shallow copy duplicates the outer container and shares children. A deep copy recursively copies supported children with memoization.
9. `None` is a unique singleton and an identity check is an unambiguous absence test.
10. A binding anywhere in a function normally makes the name local throughout that function. Earlier reads use an unbound local slot.
11. A closure can retain a cell for an enclosing function's variable. Each factory invocation can provide independent cells.
12. It bounds the bytes allocated for one record before text or parser allocation and works even for invalid input bytes.
13. Booleans are `int` subclasses. An exact check enforces the contract without coercing `False` to zero.
14. A generator suspends at `yield`, retaining execution state until resumed, completed or closed.
15. Provide a valid observation and an invalid final one. Capture stdout and stderr separately, require a nonzero status and check stdout stays empty.
16. Count 4, sum 100, min 12, max 32, mean 25.0.
17. Combined total `60` and count `7` gives `60/7 ≈ 8.571`. Local means are 4 and 10.4, whose unweighted average is 7.2.
18. Sum `9`, count `3`, mean `3.0`. The empty batch contributes zero sum and zero count.
19. `16384 - 16 - 1 = 16367` spaces.
20. Maximum total is `1,000,000n`. Memory is `O(B)` for the bounded record plus accumulator objects whose integer bit widths grow on the order of `log(n)` for fixed value bound.
21. Prints `[1, 2] []`. Append mutates the shared list. Rebinding `y` leaves `x` unchanged after that.
22. If the appender adds exactly one item each time, there are two items in the reused list after two calls.
23. `True` and `False`, respectively.
24. Returns `4`, as the global binding exists when the body runs.
25. `UnboundLocalError`, because the assignment makes `value` local and reads it before assignment.
26. Record kernel executable, Python version, working directory, import error and dependency versions. Recreate the known environment and rerun top to bottom.
27. Call feature generation twice with the same controlled input. Inspect input equality and object identity before and after the call and look for shared defaults or in place mutation.
28. Check bytes per row, buffering and decompression, parsed object size and whether another layer materializes the full iterator.
29. Inspect counts and totals and check for unweighted averaging, duplicates, unit mismatch and empty partitions.
30. Reproduce with controlled invalid input and test actual process status, output artifacts and stdout/stderr. A log message does not itself produce a failure status.
31. Test expected outputs, input validation and observable resource behavior on each supported runtime. Disassembly remains a debugging aid for implementation issues.
32. Agree on versioned feature names, types, units, bounds and missing value behavior. Test both call paths with `True`, zero, invalid values and an ordinary integer.
33. Retain authorized observations and use exact selection, or add an appropriate mergeable quantile approximation and define its error. Those existing summaries lose information needed for the median.
34. Deduplicate contributions using immutable partition identifiers before summing. The merge operation is associative but duplicate inputs still change the result.
35. Use a minimized synthetic fixture with the same type or shape defect, and emit a stable error category, input location and job identifier. Limit access and data exposure for any authorized live diagnostics.
