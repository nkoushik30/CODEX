# Advanced Python interview bank

| # | Question | Short answer | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What does yield do? | Suspends a generator while retaining its frame. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 2 | Where is generator return value stored? | StopIteration.value on exhaustion. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 3 | Why lazy iteration? | Process incrementally with less intermediate storage. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 4 | What does a closure retain? | Bindings from enclosing lexical scope. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 5 | Why use functools.wraps? | Preserve wrapped metadata and __wrapped__. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 6 | What is a context manager? | Scoped entry and cleanup behavior. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 7 | What does TypeVar express? | Type relationships for static analysis. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 8 | Do hints validate JSON at runtime? | No. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 9 | What does CPython reference counting do? | Reclaims common acyclic objects when references reach zero. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 10 | What handles tracked cycles? | Cyclic garbage collection. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 11 | What does GIL affect? | Concurrent Python bytecode execution in applicable CPython builds. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 12 | When use threads? | Often for overlapping I/O or native code releasing the interpreter lock. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 13 | When use processes? | CPU parallelism when overhead is justified. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 14 | How does asyncio schedule? | Cooperatively at await points. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 15 | What blocks an event loop? | Long synchronous work on its thread. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 16 | What is backpressure? | Bounded admission/queueing when producers outpace consumers. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 17 | reduce([], fn) without initializer? | TypeError. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 18 | What does tracemalloc show? | Traced Python allocations, not RSS. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 19 | Why call regex fullmatch? | Require the whole string to satisfy the grammar. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 20 | What metadata does wraps expose? | Wrapped name and __wrapped__ reference, among other metadata. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 21 | How read generator final return? | Catch StopIteration and inspect value. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 22 | What can cancel async task? | Cancellation propagated at an await point. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 23 | What can deadlock a thread pool? | All workers wait for tasks queued to same saturated pool. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 24 | How profile fairly? | Repeat representative work and record runtime, inputs and boundary. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 25 | Can toy benchmark predict production? | No. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
