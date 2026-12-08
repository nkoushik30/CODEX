# Java concurrency interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Concurrency vs parallelism? | Overlap versus simultaneous execution. | Equating both. | I/O example? |
| 2 | What is a data race? | Unsynchronized conflicting access with at least one write. | Blaming scheduler alone. | How remove? |
| 3 | What is happens-before? | Ordering/visibility relation guaranteed by memory model. | Assuming wall-clock order. | Give a synchronization edge. |
| 4 | What does synchronized provide? | Mutual exclusion and monitor visibility guarantees. | Using different locks. | Deadlock risk? |
| 5 | What does volatile provide? | Visibility/order for variable reads/writes. | Claiming compound atomicity. | Why count++ fails? |
| 6 | When use AtomicInteger? | Atomic operations on a numeric value. | Treating several fields atomically. | CAS? |
| 7 | What does compare-and-set do? | Conditional atomic update if observed value matches. | Assuming no retry loop cost. | ABA? |
| 8 | What is a critical section? | Code accessing a protected invariant/resource. | Locking too broad. | Minimize how? |
| 9 | What is deadlock? | Cyclic waiting for resources. | Confusing with starvation. | Avoidance? |
| 10 | What is starvation? | Work indefinitely denied progress. | Claiming it is deadlock. | Fairness tradeoff? |
| 11 | Why use ExecutorService? | Separates task submission/lifecycle from thread creation. | Ignoring shutdown. | Bounded queue? |
| 12 | How observe task exceptions? | Inspect Future or use completion handler. | Dropping Future. | Which exception type? |
| 13 | What does cancel(true) mean? | Request cancellation and interruption. | Assuming forcible stop. | Task requirement? |
| 14 | How handle InterruptedException? | Propagate or restore interrupt when translating. | Swallowing signal. | Cleanup? |
| 15 | Why bound executor queues? | Prevent unbounded memory/latency under overload. | Setting arbitrary limit. | Reject policy? |
| 16 | What is backpressure? | Slowing/rejecting producers to protect capacity. | Infinite buffering. | Metric? |
| 17 | What does Future.get guarantee? | Waits for result and exposes failure; completion visibility. | Forgetting blocking. | Timeout form? |
| 18 | Thread confinement benefit? | Mutable state needs no cross-thread synchronization. | Leaking reference. | Example? |
| 19 | What does concurrent collection guarantee? | Specific thread-safe operations/iteration contract. | Assuming compound workflow atomic. | Use compute? |
| 20 | Do virtual threads make CPU unlimited? | No; CPU cores and downstream resources remain bounded. | Scaling without admission limits. | Best fit? |
| 21 | What is monitor pinning? | Certain blocking with monitor/native interactions can pin carrier in some JDK contexts. | Assuming every block pins. | Check JDK docs. |
| 22 | Why not test races with sleep? | Timing is nondeterministic and sleep establishes no synchronization. | Treating pause as barrier. | Better primitive? |
| 23 | How reduce deadlock risk? | Stable lock ordering, limited nesting and ownership. | Timeout without recovery. | Show ordering. |
| 24 | How benchmark concurrency? | JMH with thread/workload variation and measured latency/throughput. | One unit-test timer. | Capture environment? |
| 25 | What does local fixture prove? | Count completion for one bounded atomic workload. | Claiming all schedule safety. | Add stress evidence. |
