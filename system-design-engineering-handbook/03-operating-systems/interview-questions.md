# Operating systems interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a process? | OS execution/resource container with address space. | Equating with thread. | Isolation? |
| 2 | What is a thread? | Execution context scheduled within process. | Forgetting shared memory. | What is private? |
| 3 | What does scheduler do? | Chooses runnable work for CPU execution. | Assuming app controls exact timing. | Quota effect? |
| 4 | What is context switch? | Save/restore execution state when switching work. | Calling every switch expensive equally. | Measure? |
| 5 | What is virtual memory? | Per-process address mapping/abstraction over physical pages. | Equating reservation and residency. | Page fault? |
| 6 | Define RSS. | Resident physical memory currently mapped to process. | Treating as all container memory. | Native memory? |
| 7 | What is a page fault? | Access requiring page mapping/service, potentially storage wait. | Assuming always disk access. | Latency? |
| 8 | What are file descriptors? | Process handles to files, sockets, pipes and similar resources. | Assuming infinite. | Leak symptom? |
| 9 | What is a system call? | Controlled interface to kernel service. | Thinking library call always crosses boundary. | Example? |
| 10 | What do containers isolate? | Configured namespaces/resource views; share host kernel generally. | Calling each a VM. | cgroups? |
| 11 | What do cgroups do? | Account for and constrain resource usage. | Assuming configured limit exists. | Check runtime? |
| 12 | What happens at CPU quota? | Work can be throttled after budget is consumed. | Adding threads as universal fix. | Observe metric? |
| 13 | Why can memory kill occur below heap max? | Native/runtime/page-cache and other processes count toward limit. | Looking only at Java heap. | Evidence? |
| 14 | What is OOM killer? | Kernel mechanism may terminate process under memory pressure. | Expecting graceful exception. | Diagnose how? |
| 15 | What is PID 1 concern in containers? | Signal forwarding and child reaping behavior. | Ignoring shutdown signals. | Graceful stop? |
| 16 | Why bound file/network pools? | Protect finite descriptors and downstream resources. | Unbounded connection creation. | Metric? |
| 17 | What does buffered write success mean? | Data accepted at a layer; not necessarily durable on media. | Assuming crash persistence. | Flush semantics? |
| 18 | What is swapping? | Moving memory pages between RAM and backing store. | Ignoring severe latency. | Container impact? |
| 19 | What is syscall batching tradeoff? | Lower call overhead versus added buffering/latency. | Optimizing without measurement. | Benchmark? |
| 20 | How estimate process memory? | Heap plus native stacks/direct buffers/runtime and shared overhead. | Equating heap with RSS. | Headroom? |
| 21 | How isolate CPU and I/O work? | Separate bounded pools/limits where behavior differs. | Unlimited thread pools. | Downstream cap? |
| 22 | Why test under cgroup limits? | Quota/reclaim behavior differs from unconstrained host. | Extrapolating workstation result. | Metrics? |
| 23 | What is graceful shutdown? | Stop intake, boundedly drain/cancel and release resources. | Infinite wait. | Signals? |
| 24 | What does low CPU plus socket errors suggest? | Could be fd/port/backlog/connection issue; inspect evidence. | Assume network provider only. | Commands/metrics? |
| 25 | What does worker limit fixture validate? | Minimum of explicit CPU, memory and external caps. | Calling it scheduler simulation. | What is omitted? |
