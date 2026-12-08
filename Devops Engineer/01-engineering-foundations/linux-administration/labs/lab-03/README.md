# Lab 03 — Diagnose a failed user service

## Context

A local user service should run a tiny HTTP process but exits after a configuration change. You must determine whether the failure is process startup, unit configuration, socket binding or application health. Work only in a disposable VM/account and with a service you own.

## Guided workflow

1. Record `systemctl --user status UNIT` and `journalctl --user -u UNIT --since '15 minutes ago' --no-pager` before changing anything.
2. Inspect the unit using `systemctl --user cat UNIT`; record `ExecStart`, `User`, `WorkingDirectory`, environment references and restart behavior.
3. Confirm the executable exists and is accessible to the configured user. Run its documented config validator if available.
4. Inspect sockets with `ss -lntp` and verify whether the service binds to loopback or another intended interface.
5. Correct only the invalid port/configuration. If the unit changed, run `systemctl --user daemon-reload`; restart the unit.
6. Verify active state, listener, and an HTTP health response. Keep sample output illustrative in notes; paste actual output only if you executed the commands.
7. Preserve a rollback diff and remove the temporary unit and process.

## Acceptance criteria

The root cause is supported by logs/config evidence; a single reversible change fixes it; the listener and health check succeed; no secret is exposed; cleanup leaves no service process. If user-level systemd is not available, complete a process-only simulation and document the difference.

## Hints

A unit may be active while the application is not ready. `After=` controls ordering but does not alone start a dependency. A bind address of `127.0.0.1` accepts local traffic only. Do not use `chmod 777`, `kill -9` first, or restart repeatedly without gathering evidence.

Instructor notes: [solution](SOLUTION.md).
