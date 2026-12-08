# Linux administration

**Priority:** P0 · **Prerequisites:** terminal basics · **Target:** inspect and troubleshoot a Linux host independently.

## Why it matters

Linux hosts run many build agents, containers, cloud instances and Kubernetes nodes. Reliable operations starts with evidence: process state, permissions, resource pressure, service status and logs. A command's exit code and scope matter as much as its output.

## Core model

The kernel manages CPU scheduling, virtual memory, devices, filesystems and networking. User processes interact through system calls; services are long-running processes managed by init systems such as systemd. Filesystem paths form a single hierarchy rooted at `/`; `/etc` commonly holds system configuration, `/var/log` persistent logs, `/run` runtime state, `/home` user data and `/proc`/`/sys` expose kernel information. Distribution layout can vary.

A process has a PID, credentials, open file descriptors, environment and resource limits. Permissions combine owner/group/other read-write-execute bits; execute on a directory means traversal. `sudo` elevates a command and should be used narrowly. ACLs can add entries beyond the basic mode bits. Never make a directory globally writable as a generic permission fix.

## Inspect safely

```bash
id
uname -a
cat /etc/os-release
pwd; ls -la
stat path/to/file
namei -l /path/to/file
ps -eo pid,ppid,user,stat,%cpu,%mem,cmd --sort=-%cpu | head
free -h
df -hT
ss -lntup
```

`df` reports filesystem capacity; `du` estimates directory usage. `free` shows memory accounting including cache. `ss` inspects sockets. Use `lsof` when installed to inspect open files. Be cautious: process arguments and environment may contain secrets.

## Services and logs

On systemd systems, `systemctl status NAME` summarizes service state; `systemctl is-enabled NAME` reports boot enablement, which is distinct from running. `journalctl -u NAME --since '30 minutes ago'` narrows logs. For a service failure, inspect the full unit name, dependencies, permissions, config syntax, port conflicts and recent changes before restarting. Restarting can interrupt traffic or hide evidence.

```bash
systemctl status ssh
journalctl -u ssh --since today --no-pager
systemctl show ssh -p ActiveState -p SubState -p MainPID
```

Use the service name available on your distribution. Avoid blindly copying commands that change firewall, disk or account state.

## Text and shell tools

- `grep` selects matching lines; `sed` transforms streams; `awk` processes fields; `cut`, `sort`, `uniq` and `xargs` compose simple pipelines.
- Quote variables (`"$name"`), prefer `--` before untrusted path arguments, and use `find ... -print0 | xargs -0` for filenames with whitespace.
- `>` replaces a file; `>>` appends; `2>` redirects errors; `|` connects stdout to another process. Pipelines can hide an earlier command's failure unless `set -o pipefail` is used.

## SSH and hardening

Use key-based SSH with a passphrase and agent where appropriate. Verify host keys; do not disable host-key checking as a routine workaround. Restrict inbound access, patch supported packages, remove unused services, protect secrets, and retain audit logs. Firewall tools and defaults differ by distribution and cloud security group.

## Practical tasks

1. **Host inventory:** record OS release, kernel, disks, memory, CPU count, users and listening sockets. Explain which commands need elevated permissions.
2. **Permissions:** create a shared group-owned directory with least access for two users. Verify traversal and write behavior using `stat` and `namei`.
3. **Service diagnosis:** run a local HTTP service, deliberately give it an invalid port/config, inspect exit state and logs, repair it, and verify its listener.
4. **Resource pressure:** create a temporary large file in a disposable directory, identify the space consumer with `du`, remove it, and recheck `df`.

## Troubleshooting checklist

- Command not found: inspect `PATH`, package ownership and user shell; do not run random installer scripts.
- Permission denied: check every parent directory, effective user/groups, ACLs, mount options and service sandboxing.
- Service active but unreachable: check bind address, socket, local firewall, route, cloud firewall and application health separately.
- Disk full: distinguish blocks from inodes (`df -i`); identify logs/cache before deleting; preserve evidence.
- High load: inspect CPU, run queue, memory pressure and I/O wait; load average alone does not identify the bottleneck.

## Knowledge check

1. Why can `systemctl is-enabled` say disabled while a service is running?
2. What does execute permission on a directory control?
3. Why can a process hold deleted disk space open?
4. What additional evidence is needed before concluding that a listening port is reachable from the internet?

## References

Linux man-pages: <https://man7.org/linux/man-pages/> · systemd manuals: <https://www.freedesktop.org/software/systemd/man/> · Ubuntu Server guide: <https://ubuntu.com/server/docs>

## Limits

Commands and service names vary across distributions and versions. Examples are illustrative and have not been executed on a target host. Never run destructive filesystem or account commands on production without a reviewed change plan.


## Scenario practice

Complete the five cases in [scenario practice](scenarios/README.md); compare your evidence and repair plan with the independent [solutions](scenarios/SOLUTIONS.md).


## Process and service management chapter

See [Processes, signals and systemd services](chapters/04-processes-signals-and-services.md) for lifecycle internals, commands, diagnostics, practical work and revision notes. A guided process-lifecycle solution is in [solutions](solutions/process-lifecycle.md).


## Assessment

Complete the [assessment](assessment.md) and review the separate [solutions](assessment-solutions.md). Topic-specific interview practice is in [interview questions](interview-questions.md).


The independent [process-triage task](practical-tasks/task-03-process-triage.md) builds on the guided process lab; review the separate [solution notes](practical-tasks/SOLUTION.md) after attempting it.


File authorization is covered in [permissions, ownership and ACLs](chapters/05-file-permissions-and-acls.md), with a separate [solution note](solutions/file-permissions.md).


Identity lifecycle and workload credentials are covered in [users, groups and service accounts](chapters/06-users-groups-and-accounts.md) with separate [solution notes](solutions/user-groups.md).


See [filesystems, mounts and storage](chapters/07-filesystems-and-storage.md) for capacity, mount and safe troubleshooting workflows.

For incident log collection and retention, read [Linux logging and journald](chapters/08-logging-and-journald.md).
