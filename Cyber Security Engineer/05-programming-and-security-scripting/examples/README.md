# Defensive scripting examples

These are illustrative source examples, not executed or tested during course generation. Use a disposable local directory and synthetic datasets. Review permissions, data sensitivity, platform differences and intended scope before learner use. The examples do not make automatic remediation changes.

- [Analyze synthetic authentication logs](analyze_auth_logs.py) — counts outcomes per synthetic user; a pattern is a lead for investigation, not proof of attack.
- [Hash an evidence inventory](hash_inventory.py) — computes SHA-256 in blocks and prints relative paths.
- [Compare configuration snapshots](compare_configs.py) — displays a unified text diff; it does not decide whether a change is safe.
- [Review broad file permissions](audit_permissions.py) — flags group/world writable regular files in a selected POSIX training folder; it does not change permissions and cannot replace ACL or mount review.

To complete the workbook, create synthetic input files, predict expected results by inspection, then have a reviewer inspect the code before running it in an isolated directory. Do not use real identities, secrets or incident evidence.
