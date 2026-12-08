# Advanced Python for engineering workloads

This topic follows Python's core language material and covers lazy iteration, generators and `yield`, lambda/map/filter/reduce, closures and decorators, context managers, regular expressions, type hints and generics, memory management, CPython's global interpreter lock, threads and processes, asyncio, concurrent futures, functional programming, logging, debugging, profiling and optimization. A deterministic [local fixture](lab/advanced_features.py) illustrates selected behavior. It does not model a trained ML system.

## Lazy pipelines and generator state

An iterable provides values for iteration. An iterator tracks progress and supplies the next value through its iteration protocol. A generator function returns a generator object whose execution suspends at `yield`. Its local variables and instruction position are retained until it resumes, finishes or closes. This allows a pipeline to transform and filter a stream without constructing every intermediate collection. Generators can retain resources or large objects in locals, so use context managers for resource lifecycles and close early when the consumer stops.

`map` and `filter` return lazy iterators in Python 3. A lambda is useful for a small expression, while named functions make domain validation and diagnostics easier to test. `reduce` folds values to one result and should normally have an explicit initializer when empty input is meaningful. Iteration order is observable. Keep preprocessing order stable between training and inference. Laziness limits intermediate allocation, not input, output or parser-buffer costs. Measure the actual boundary.

The `running_sum` generator yields partial sums and returns the final value. After exhaustion that value appears on `StopIteration.value`. Normal for loops intentionally consume and discard it. A caller that needs it can explicitly advance the iterator and catch StopIteration. Avoid manually catching iteration control exceptions around unrelated application code.

## Closures, decorators, type contracts and regular expressions

A closure function may retain references to names from an enclosing scope. Those are bindings, not necessarily snapshots of their current values. Default arguments also bind once at function definition time. Use immutable configuration or explicit factory objects when a long-lived function must preserve an independent setting. Decorators wrap a callable and can alter identity, signature, side effects and exceptions. `functools.wraps` preserves useful metadata and the wrapped callable reference. State retry, timing and logging behavior in a testable policy rather than hiding it in a general decorator.

Type hints and generics help readers and static analyzers reason about input/output relationships. Unless additional validation is implemented, a hint does not enforce runtime data schema. Validate external JSON or feature values at their boundary. Use regular-expression full matching when the entire value must satisfy a grammar. The fixture accepts bounded uppercase sensor identifiers with finite decimal syntax and returns `None` on a mismatch. Validate numeric ranges and finiteness separately if the source grammar permits forms such as infinity or exponent notation.

## Context managers and safe cleanup

A context manager pairs entry and exit behavior with a lexical scope. It is useful for files, locks, temporary resources and staged mutations. A generator-based context manager yields once, then handles normal exit or an exception. The fixture's `staged` manager keeps a copy of a caller list and restores it when the body raises. This small rollback illustrates behavior, not a safe transaction for large datasets or concurrent writers. Copy-on-write, durable commits and interprocess coordination need their own designs. Resource cleanup errors can interact with a pending exception. Preserve and report both outcomes deliberately.

## Memory management and concurrency choices

CPython commonly uses reference counts to reclaim acyclic objects promptly. Reference cycles can remain after becoming unreachable and are handled by cyclic garbage collection when eligible. Other Python implementations and builds may use different memory management behavior. A cycle can be inspected with weak references and `gc`, but experiments should not claim immediate process RSS reduction. `tracemalloc` traces Python allocations, whereas RSS includes more process and native memory.

The global interpreter lock in conventional CPython builds affects execution of Python bytecode across threads. Threads can still overlap I/O and native operations that release the lock. Processes can execute Python code in parallel with separate interpreter state, startup cost and serialization or IPC overhead. Concurrent futures offers executor abstractions for callables, but it does not select an efficient worker count for a particular workload. Measure task duration, queue delay, memory, exceptions and cleanup under a bounded workload.

Asyncio runs coroutines cooperatively. An `await` allows the event loop to advance other tasks. CPU loops and synchronous file/network calls can block progress until they return. Move blocking work through a bounded executor or use a nonblocking library, preserve cancellation behavior, and control task admission to avoid an unbounded queue. Async calls do not automatically run in parallel on multiple CPU cores.

## Debug and optimize from evidence

Start with a reproducible input, correctness assertion and measured boundary. Use deterministic profiling for call counts and hotspots. Use high-resolution timers and repeated runs for an explicitly described local timing. Use `tracemalloc` for Python allocation traces, and an operating-system measurement when resident memory matters. Report interpreter version, build, input size, warm-up and contention. Optimize only after profiling points to a cost center and re-run the same correctness checks. Avoid logging raw feature payloads or tokens. Record safe identifiers, stage names, sizes and stable error categories.

The [lab tests](lab/tests/test_advanced_features.py) run on CPython 3.12 and validate generators, closure/decorator metadata, rollback on exceptions, regex behavior and async results. Seven tests pass. The CLI also illustrates ThreadPoolExecutor output ordering with a trivial pure function. That example is not a thread performance claim. Consult the local [practice and interview bank](README.md).

## Sources

Verified against Python 3.12.14 behavior on 2026-12-08. [Generator expressions and yield](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/expressions.rst) · [Context managers](https://github.com/python/cpython/blob/v3.12.14/Doc/library/contextlib.rst) · [Concurrent futures](https://github.com/python/cpython/blob/v3.12.14/Doc/library/concurrent.futures.rst) · [Asyncio](https://github.com/python/cpython/blob/v3.12.14/Doc/library/asyncio.rst) · [Garbage collection](https://github.com/python/cpython/blob/v3.12.14/Doc/library/gc.rst)
