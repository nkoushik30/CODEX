# Linux administration assessment solutions

1. A PID is a temporary kernel identifier and may be reused after exit; confirm command, owner and start identity before acting.
2. SIGTERM is catchable and allows cleanup; SIGKILL is not catchable and causes abrupt termination.
3. A zombie exited but awaits parent status collection; an orphan's parent exited and it is adopted.
4. Active describes current manager/process state; enabled describes boot activation; readiness is application-level ability to serve.
5. Exit code is evidence of process termination result, not root cause; inspect timestamped journal, config, executable, permissions, dependencies and recent change.
6. `After=` orders units already selected; `Wants=` or `Requires=` can pull dependencies into a transaction, with different failure semantics.
7. Run daemon-reload after changing unit definitions/drop-ins so systemd sees new definitions; it does not itself restart the process.
8. Cgroups manage/account resource groups; rlimits bound resources per process.
9. Correlate OOM journal/kernel evidence, cgroup counters, memory pressure, workload/concurrency and recent changes before capacity or code remediation.
10. Only loopback-bound socket state is proven. Check intended bind interface, health, local firewall, routing and remote network policy.

The status output proves systemd observed a process exit with code 2. It does not reveal whether the cause was config, permissions, a missing file, dependency failure or application logic. Use journal and application validation.
