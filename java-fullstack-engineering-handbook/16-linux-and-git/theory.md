# Linux and Git for Java Engineers

Java services run within operating systems and are commonly built/deployed from Git. Reliable operations start with reproducible commands, least privilege, controlled artifacts and explicit rollback. This module focuses on practical shell and version-control operations rather than memorizing command lists.

## Linux process, files, permissions and networking

Processes have IDs, parentage, environment, file descriptors, limits, signals and resource usage. Diagnose with `ps`, `top`, `pgrep`, `lsof`, `ss`, `journalctl` and service tooling; inspect before killing. SIGTERM asks a process to stop gracefully; SIGKILL cannot be caught and may leave work incomplete. File permissions, ownership, umask, ACLs, symlinks, mounts and disk/inode capacity govern service behavior. Avoid running services as root. Check logs, timestamps, rotation, filesystem fullness, descriptor limits, memory pressure, DNS, routes and listening sockets in order.

Use shell quoting, arrays and `set -euo pipefail` carefully; pipelines need explicit failure handling and untrusted values must not become shell code. Use `grep`/`rg`, `find`, `xargs -0`, `curl` and `jq` with clear timeouts. Secrets should not be placed in command arguments, shell history, world-readable files or logs. Container/process namespaces alter what host tools can see.

## Git workflow and recovery

Git stores snapshots and references. Working tree, index and commit are distinct; inspect with `status`, `diff`, `diff --cached` and `log`. Branch from a known base, commit focused changes, review staged diff, and prefer fast-forward/rebase policy appropriate to team. Merge preserves branch history; rebase rewrites commits and should not rewrite shared branch without coordination. Resolve conflicts by understanding both intent and rerun checks. `revert` adds an inverse commit; `reset` moves refs and can discard local work. Use reflog to recover reachable prior refs; tags identify releases. `.gitignore` is not retroactive and does not remove tracked secrets.

## Java service operations

Inspect process command line carefully while avoiding credential disclosure. Use JVM-specific tools (`jcmd`, `jstack`, `jstat`) only with compatible JDK and permissions. Capture heap/thread diagnostics with incident context and secure retention. Verify artifact checksum, JDK/runtime version, health endpoint, service user, resource limits, logs and shutdown behavior. Shell scripts should have dry-run or validation paths for risky operations.

## References

- [GNU Bash manual](https://www.gnu.org/software/bash/manual/)
- [Git documentation](https://git-scm.com/docs)
- [Linux man-pages](https://man7.org/linux/man-pages/)
- [OpenJDK tools](https://docs.oracle.com/en/java/javase/21/docs/specs/man/index.html)
