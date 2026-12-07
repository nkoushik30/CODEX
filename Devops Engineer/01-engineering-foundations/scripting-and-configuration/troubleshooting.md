# Troubleshooting notes

Use a hypothesis-driven sequence: reproduce, scope, inspect state, change one variable, and verify the same symptom. Preserve logs and exact error text.

| Symptom | First evidence | Common causes | Safe next step |
|---|---|---|---|
| Operation fails immediately | Exit status and stderr | Invalid argument, missing dependency, permissions | Check syntax, identity and required tool |
| Operation hangs | Timeout, process/socket state | Network wait, lock, blocked I/O | Bound the wait and inspect the dependency path |
| Works only for one user | Environment and ownership | PATH, permissions, credentials, home config | Compare environments without printing secrets |
| Fix appears successful but symptom remains | Independent end-to-end check | Wrong target, stale cache, incomplete rollout | Verify target identity and downstream behavior |
