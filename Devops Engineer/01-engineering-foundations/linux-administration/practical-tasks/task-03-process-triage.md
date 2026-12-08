# Independent task 03 — Process triage under load

## Scenario

A Linux host reports intermittent latency. CPU is moderate, load average is high, and a service has several worker processes. Determine whether the evidence points toward CPU contention, blocked I/O, memory pressure, a process leak or an upstream wait.

## Requirements

- Work on a disposable VM or synthetic process only.
- Capture process tree, states, CPU/memory sample, sockets, filesystem and memory pressure.
- Identify whether tasks are runnable, sleeping, blocked or zombies.
- Inspect cgroup and per-process limits when available.
- State at least two hypotheses and a low-risk observation that distinguishes them.
- Do not kill or restart processes before identifying owner, unit and impact.

## Deliverables and acceptance

Provide a time-stamped evidence log, hypothesis table, root-cause argument, narrow remediation, verification and rollback. Explain limitations of load average, `%CPU`, `%MEM` and a single `ps` snapshot. Success requires no destructive command against another user's process and a repeatable check showing recovery.

## Hints

Compare samples over time. Check blocked task state and I/O wait; inspect journal/kernel messages for OOM events; correlate request latency to dependency timing. A process in uninterruptible sleep may not exit immediately on a signal. Avoid dumping environment variables because they can contain credentials.

See the [solution approach](SOLUTION.md) after attempting the task.
