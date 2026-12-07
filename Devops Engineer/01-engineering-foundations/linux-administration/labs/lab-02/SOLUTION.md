# Lab 02 — Solution notes

A correct sequence identifies the process by PID, owner and command before sending a signal. `SIGTERM` requests graceful shutdown and can be handled; `SIGKILL` cannot be caught and should be a last resort because cleanup may not run. Verify the target after each action and never reuse a PID from stale notes. User services are separate from system-wide services and may not exist on every distribution.
