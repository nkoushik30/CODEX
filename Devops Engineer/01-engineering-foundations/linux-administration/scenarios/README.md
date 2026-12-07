# Practical scenarios

Each case requires a written hypothesis, evidence collection, smallest safe change, independent verification, and cleanup or rollback. Solutions are separate so the exercise can be attempted first.

## 1. Service fails after a config edit

A systemd service worked before a reviewed config change. It now exits at startup; the unit file is unchanged. Build an evidence-first inspection sequence and explain what would justify rollback.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 2. Disk usage grows while df disagrees with du

The root filesystem is nearly full; `du` does not account for all of the `df` usage. Identify plausible causes and safe next evidence.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 3. Permission works interactively but not in service

An application can read a file when run by an administrator but fails under its service account.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 4. High load without high CPU

Load average is elevated while CPU utilization appears moderate.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.

## 5. SSH access suddenly fails

A user reports key-based SSH failures after a host change.

**Learner deliverable:** a diagnostic sequence, expected observations, safe fix, verification evidence, and rollback.
