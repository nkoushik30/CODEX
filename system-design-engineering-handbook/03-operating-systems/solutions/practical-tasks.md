# Operating systems practical answers

1. Process owns address space/resources; threads share process memory but keep execution context/stacks.
2. Worker cap ≤ floor((budget−reserve)/per-worker); include shared heap/native overhead and safety margin.
3. Inspect per-process fd inventory, growth over time and socket states; correlate accept failures/errors.
4. Virtual address reservation does not imply all physical pages resident/committed.
5. Fault/reclaim can stall memory access and create latency spikes.
6. CPU work competes for cores; blocking work waits and can support more threads but still consumes downstream capacity.
7. Set quotas from measured demand, reserve runtime/headroom and test throttling/OOM behavior; exact values are workload-specific.
8. Application invokes library, syscall transitions to kernel to access file/device/socket, then returns result/error.
9. Stop intake, handle signals, bound drain time, close resources and exit with defined status.
10. Correlate cgroup memory events, kernel logs, RSS/native/heap, limit and traffic; distinguish app exception from kernel kill.
11. Run representative load in same kernel/runtime limits and collect throttling, latency and memory pressure evidence.
12. CPU throttling/run queue, RSS/working set/OOM, fd count/limit, disk latency/queue and socket/connection errors.
