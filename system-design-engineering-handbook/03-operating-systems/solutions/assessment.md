# Operating systems assessment key

1. Process owns address space/resources; threads are scheduled executions sharing process resources.
2. Switching execution state between runnable tasks.
3. Address abstraction mapping virtual pages to physical memory.
4. Reserved address range versus physical pages resident in RAM.
5. Memory access that needs mapping/service; can be minor or storage-backed.
6. CPU, memory, PIDs, file descriptors, I/O and sockets.
7. Process handle/reference to an OS resource.
8. Requests kernel operation such as read, accept or write.
9. Account for and constrain resource groups.
10. CPU time budget/rate.
11. Native memory, stacks, direct buffers, page cache and co-resident usage count.
12. cgroup memory events, kernel logs, exit status and runtime RSS/limit evidence.
13. Forward/handle signals and reap child processes.
14. Unbounded memory and queue delay can grow without control.
15. Regulating/rejecting intake to protect capacity.
16. Failures to open/accept sockets/files, often with descriptor-limit errors.
17. Exhausted local ports preventing new outbound connections.
18. It may only be in process or OS cache until durability operations complete.
19. Moving pages to storage, causing severe latency and thrashing.
20. Native heap, stacks, metaspace, direct buffers, runtime and mapped pages.
21. Throttling delays runnable work and widens tail latency.
22. Limits change throttling, reclaim, scheduling and OOM behavior.
23. Stop intake, bounded drain/cancel, close resources and exit.
24. CPU throttle/run queue, memory/RSS/OOM, fd usage, disk latency, socket errors.
25. Minimum of CPU, floor(memory budget/per worker) and external cap, with shared overhead reserve.
26. Different resource profiles and blocking behavior need distinct bounds.
27. Separate kernel; they share host kernel unless using a VM boundary.
28. Minimum explicit resource caps and invalid inputs.
29. Scheduler, page reclaim, cgroup throttling, disk durability or network stack.
30. Unit evidence plus target-runtime load/failure tests measuring CPU, memory, fds, I/O and shutdown. Formula alone does not validate deployment capacity.
