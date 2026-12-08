# Linux administration interview questions

## Fundamentals

1. **What is a process?** A running program instance with PID, credentials, address space, file descriptors and execution state. Threads share process resources but are scheduled independently.
2. **What do a process's real and effective user IDs represent?** Real IDs identify the invoking identity; effective IDs influence permission checks. Exact identity transitions depend on exec/setuid and capabilities.
3. **What is a zombie?** An exited child whose parent has not collected its exit status. It is not consuming CPU; fix the parent/reaping behavior rather than repeatedly killing it.
4. **What is an orphan?** A process whose parent exited; it is reparented to an init/subreaper process and may continue running.
5. **How are a process and thread different?** Threads share much process memory/resources while having their own execution state; process boundaries generally isolate address spaces more strongly.

## Commands and internals

6. **How do you identify a high-CPU process?** Use `ps` or `top` to sample CPU, then correlate process command, service, time window, logs and workload; a snapshot is not root cause.
7. **What does `kill PID` do by default?** Sends SIGTERM on common Linux utilities. It requests termination; it does not guarantee immediate exit.
8. **Why is SIGKILL a last resort?** It cannot be caught, so cleanup/flush handlers cannot run; use only after identifying the exact target and applying a safe escalation policy.
9. **What does `systemctl enable` mean?** It configures activation at boot/target according to unit install links; it does not itself imply the unit is currently active.
10. **What does `daemon-reload` do?** It asks systemd to reload unit definitions; it does not automatically restart the service process.
11. **Does `After=database.service` start the database?** No. It establishes ordering if both units are in the transaction; dependency pull-in requires directives such as Wants/Requires as appropriate.
12. **Where would you look for unit-specific logs?** `journalctl -u UNIT` with a time window, then correlate with `systemctl status` and application logs.

## Troubleshooting and production

13. **A unit is active but the app is down. Why?** Process supervision state is not an application SLI. Check listener, readiness endpoint, upstreams, and recent logs.
14. **How do you diagnose a restart loop?** Review journal timestamps, exit status, restart/start-limit state, config validation, dependencies, resource pressure and recent deployment changes.
15. **What could cause a service to work manually but fail under systemd?** Different user, PATH, working directory, environment, permissions, sandbox, limits or dependency ordering.
16. **How do you investigate OOM termination?** Correlate kernel/journal OOM messages, cgroup memory counters, host pressure, concurrency and workload changes; don't just increase limits.
17. **What is the difference between cgroups and rlimits?** Cgroups organize/account/control groups of processes; rlimits impose per-process resource ceilings. systemd can configure both.
18. **How do you safely investigate a full disk when `du` totals less than `df`?** Check mount boundaries/inodes and deleted-open files, snapshots/reserved blocks; avoid deleting unknown files.
19. **How do you troubleshoot a port that is listening but unreachable?** Check bind address and local health, then routes and firewall/security rules along the path; a listener proves only local socket state.
20. **What should be captured before restarting production service?** Impact/time, unit state, recent logs, process/resource/socket state, recent changes and current version, while protecting sensitive data.

For each answer, give one observation, its limitation and the next safe verification. Unit defaults vary by systemd version; check the host's installed manuals.
