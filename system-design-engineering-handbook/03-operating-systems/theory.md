# Operating systems for system design

An operating system schedules processes and threads, manages virtual memory and files, and mediates access to devices and system calls. Application architecture depends on these shared resources: thread exhaustion, file-descriptor limits, memory pressure, context switching and disk/network wait all influence throughput and tail latency. This chapter introduces processes, threads, scheduling, memory, I/O, syscalls, containers and resource limits. The fixture computes a simple worker upper bound from declared capacity; it is not an OS scheduler model.

## Processes, threads and scheduling

A process has an address space and operating-system resources. Threads within a process share memory but have separate execution stacks and scheduling state. Context switches have cost; runnable threads beyond CPU capacity compete and can increase latency. Blocking I/O suspends a thread while waiting, whereas CPU-bound work consumes execution time. Scheduling policy, quotas, affinity and host contention affect observed service behavior. A process boundary improves fault isolation but requires explicit IPC and resource budgeting.

## Virtual memory and files

Virtual memory maps process addresses to physical pages and isolates address spaces. Allocation can reserve virtual range without immediately committing all resident memory. Page faults, swapping and memory reclaim can cause large latency changes. Containers share the host kernel and may be constrained by cgroups; a memory limit can trigger reclaim or OOM termination. Observe RSS, working set, page faults, heap and native memory separately.

File descriptors are finite per-process references to sockets, files and pipes. Leaks can prevent new connections even when CPU and heap look healthy. Sockets have buffers and timeout/backlog behavior in addition to application queues. Durable writes depend on filesystem, mount and flush semantics; application-level success before durable storage is not necessarily crash durability. Use explicit file ownership and close resources promptly.

## System calls and containers

System calls cross the user/kernel boundary for operations such as read, write, accept and scheduling. Batching may reduce per-call overhead but increases buffering and latency tradeoffs. Linux namespaces isolate selected views of resources; cgroups constrain or account CPU, memory and I/O. Containers are not separate kernels by default and do not automatically provide resource limits, network isolation or durable storage. Validate limits, signals, PID 1 behavior, file descriptors and shutdown handling in the target runtime.

## Design implications and evidence

Estimate per-request CPU time, memory, open sockets and file handles; multiply by concurrency and include runtime overhead/headroom. Bound worker pools and queues against downstream capacity. Separate CPU and blocking work when their resource behavior differs. Observe saturation, runnable queue, context switches, RSS, OOM events, fd usage, disk latency and network retransmits. Load-test under realistic cgroup limits and failure conditions; host-local microbenchmarks can misrepresent container behavior.

The capacity helper takes available CPU slots, memory budget, per-worker memory and an external concurrency cap, returning the minimum feasible worker count. It assumes fixed per-worker memory and no shared overhead. The [cgroup v2 profile](lab/cgroup_profile.py) reads configured/current CPU, memory and PID limits and ran a bounded 1M-iteration/16 MiB workload in this container, which exposed a two-core CPU quota and 8 GiB memory limit. This is an environment observation, not a representative application benchmark or deployment guarantee. [Linux cgroup v2 documentation](https://docs.kernel.org/admin-guide/cgroup-v2.html), [Linux proc process documentation](https://man7.org/linux/man-pages/man5/proc.5.html), [Open Containers runtime specification](https://github.com/opencontainers/runtime-spec).
