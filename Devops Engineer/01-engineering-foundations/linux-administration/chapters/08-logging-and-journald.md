# Linux logging, journald and log rotation

**Priority:** P0 · **Prerequisites:** Linux process and service basics. **Goal:** find useful evidence without losing incident context or exposing sensitive data.

## Logs and event records

A log is a time-stamped event record emitted by a kernel, service, runtime or application. Logs help reconstruct what happened, but they may be incomplete, delayed, duplicated or written with incorrect clocks. Correlate with host identity, service/version, request ID and time zone. A message's severity indicates producer intent, not necessarily user impact.

Traditional syslog implementations route messages by facility/severity to files or remote collectors. systemd-journald can collect service stdout/stderr, kernel messages and structured fields; persistent versus volatile storage depends on configuration. A local journal is not automatically a durable centralized archive. Retention, disk limits, forwarding and access permissions must be understood.

## Query systemd journal

```bash
journalctl -u nginx --since '30 minutes ago' --no-pager
journalctl -b -p warning..alert
journalctl -k --since today
journalctl -fu nginx
```

The first command filters a unit/time range; the second selects priorities for the current boot; `-k` selects kernel messages; `-f` follows new entries. Exact supported fields/options vary by systemd version. Avoid dumping all logs into a shared ticket; redact tokens, credentials, private data and customer content.

`systemctl status UNIT` shows a recent summary but not the full event history. Use explicit time boundaries and correlate start times, deployment IDs and host clocks. If logs are absent, verify the process output destination, journald/syslog service health, permissions, rate limits, storage configuration and remote forwarding.

## Rotation and disk protection

Log rotation limits file growth through time/size policies, compression and retention. The service may need a signal or reopen operation to release a renamed file handle; otherwise it may continue writing to an unlinked/rotated inode. `copytruncate` copies then truncates and can lose lines during races; prefer application-supported reopen when practical. Rotation config syntax and service behavior vary.

Never manually delete active logs as a first response. Determine ownership, open descriptors, retention obligations and central copies. Centralized logging has ingestion, storage, query and transfer costs; define sampling/retention based on operational and compliance needs.

## Incident workflow

1. Establish affected service, host, region, deployment version and time window.
2. Normalize time zones and check clock synchronization.
3. Query service and kernel logs around the event; correlate request IDs and deployment changes.
4. Compare a healthy host/service instance, protecting sensitive output.
5. Form hypotheses and collect confirming/disconfirming evidence.
6. Preserve relevant evidence before restarting or rotating.
7. After remediation, verify new logs and user-facing health; document gaps and follow-up actions.

| Symptom | Possible cause | Next evidence |
|---|---|---|
| No service log entries | App writes elsewhere, journald unavailable, permissions/rate limit | Unit output settings, journal service, process stdout/stderr |
| Logs stop after rotation | Process holds old descriptor | `lsof +L1`, service reopen/reload behavior |
| Disk remains full after deleting log | Deleted-open file or other mount/inodes | `df`, `df -i`, open descriptors, mount boundaries |
| Events appear out of order | Clock skew, buffering, mixed time zones | NTP/chrony state, timestamps, collector arrival time |
| Log volume suddenly spikes | Retry loop, debug mode, repeated failure | Rate by service/request, deployment/config change, sampling policy |

## Security and production practice

Restrict journal/group access because logs may contain secrets or personal data. Redact at source, limit fields, enforce retention and audit access. Prefer structured key/value fields with bounded cardinality; never use raw user input as an unbounded metric label. Avoid logging full prompts, tokens, SSH command arguments or environment dumps. Centralize logs with transport encryption, access controls and deletion policy. A log pipeline outage should not block critical service behavior unless loss prevention requirements demand it; use bounded buffers and explicit backpressure policy.

## Practical tasks

1. Create a user-level service that writes a non-sensitive message; query by unit/time and distinguish active status from log history.
2. In a disposable VM, rotate a sample application log and observe whether the process reopens it; compare safe reopen with copytruncate behavior.
3. Simulate clock mismatch in a test log fixture and normalize timestamps during incident analysis.

## Key notes

- Logs are evidence, not a complete system history.
- Correlate service, host/version, request ID and time.
- `systemctl status` is a summary; `journalctl` supports targeted queries.
- Journal persistence/retention depends on host configuration.
- Log rotation must match application file-handle behavior.
- `copytruncate` can lose data during races.
- Deleted-open files retain disk allocation until descriptors close.
- Redact secrets and minimize customer data at source.
- Central logging has access, retention and cost implications.
- Time-zone and clock skew errors distort event ordering.
- Preserve evidence before restarting during an incident.
- Protect journal access and audit retrieval.
- Avoid high-cardinality labels in metrics derived from logs.
- Bound buffers and decide behavior during collector outages.
- Verify recovery by checking new events and service health.

## References and research status

[systemd journalctl manual](https://www.freedesktop.org/software/systemd/man/latest/journalctl.html), [journald.conf](https://www.freedesktop.org/software/systemd/man/latest/journald.conf.html), [logrotate manual](https://man7.org/linux/man-pages/man8/logrotate.8.html). External references were blocked with HTTP tunnel 403; verify exact flags and installed version locally.
