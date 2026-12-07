# Lab 02 — Process and service recovery

## Goal

Diagnose and recover a local process that exits after receiving a signal or invalid input. Use a disposable process owned by your account; do not signal system processes.

## Procedure

1. Start a foreground process such as `sleep 600` in one terminal and record its PID with `echo $!`.
2. Inspect it using `ps -o pid,ppid,user,stat,etime,cmd -p PID` and `/proc/PID/status` where available.
3. Send `SIGTERM` with `kill -TERM PID`; observe normal termination and shell exit status.
4. Start it again and send `SIGKILL` only after explaining why graceful termination is unavailable. Compare cleanup behavior.
5. For a local user service you own, inspect `systemctl --user status` and logs; avoid editing system unit files.
6. Re-run the process and service checks, then stop all lab processes.

## Success evidence

Record PID identity, signal sent, process state before/after, exit code, and user-service log output. Explain why PID reuse means stale process IDs must not be signaled blindly.

## Cleanup

Terminate only the process started for this lab and verify it is gone. No AWS resources are used.
