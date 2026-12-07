# Scenario solutions

## 1. Service fails after a config edit

Inspect service status and full recent unit logs, confirm the executable/config path and permissions, validate the changed config with the service’s validator if available, compare the diff, then roll back only the bad setting. Verify active state, listener and a health request. Do not assume restart success means application health.

## 2. Disk usage grows while df disagrees with du

Check blocks and inodes (`df -hT`, `df -i`), mount boundaries, deleted-but-open files (for example `lsof +L1` if installed), snapshots/reserved blocks and container/runtime storage. Do not delete unfamiliar system files; rotate or truncate only through the owning service procedure.

## 3. Permission works interactively but not in service

Inspect effective service user/group, every parent path (`namei -l`), ACLs, mount options and systemd sandbox settings. Grant the minimum required read/traverse permissions to the service identity and retest under that identity; never use world-writable permissions as a shortcut.

## 4. High load without high CPU

Check runnable/blocked tasks, memory pressure, swap, I/O wait, storage latency and process states. Correlate with application logs and recent workload changes. Load average includes tasks waiting for resources; it is not a CPU percentage.

## 5. SSH access suddenly fails

Verify DNS/IP and host-key change through a trusted channel first. On the server, inspect sshd service logs, authorized key ownership/modes, account state, allowed authentication policy and firewall path. Never disable host-key checking or enable password/root login as an unreviewed workaround.
