# Linux administration assessment

Answer without running destructive commands. Use a disposable VM for command exercises.

1. Explain PID reuse and why a saved PID is not enough to identify a process.
2. Compare SIGTERM and SIGKILL, including cleanup behavior.
3. Explain zombie and orphan processes.
4. Distinguish systemd active state, enabled state and application readiness.
5. Interpret a service exit status and list evidence needed to find root cause.
6. Explain the difference between `After=` and a dependency that pulls another unit into a transaction.
7. Describe when `daemon-reload` is required.
8. Compare cgroups and process rlimits.
9. A process disappears under load: describe an evidence-first OOM investigation.
10. `ss` shows a listener on loopback but clients fail remotely. What can you conclude, and what remains to check?

## Output exercise

Given an illustrative `systemctl status` showing `Active: failed (Result: exit-code)` and `ExecStart ... status=2`, explain what it proves and why it does not identify the config error.

## Practical competency

- [ ] Inspect process owner, parent, state and resource limits.
- [ ] Stop a disposable process gracefully and verify exit.
- [ ] Inspect a unit definition and recent logs before changing it.
- [ ] Diagnose active-but-unhealthy service separately from process state.
- [ ] Write a rollback and cleanup procedure.
