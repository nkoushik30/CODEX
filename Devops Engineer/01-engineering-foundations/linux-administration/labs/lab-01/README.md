# Lab 01 — Linux service diagnosis

## Goal

Run a disposable local HTTP service as a non-root user. Capture process, listening socket, status and journal output. Break its port configuration, identify the cause from evidence, restore it, and verify a successful request.

## Setup

Use a disposable local workspace and the commands already covered in the module. Record tool versions and remove only files created for this lab. This lab uses no AWS resources.

## Procedure

1. Create a clean working directory and record its initial state.
2. Perform the baseline inspection before making any change.
3. Introduce the controlled failure/change described in the goal.
4. Gather evidence before changing state; write down the hypothesis.
5. Make the smallest repair and repeat the baseline checks.
6. Review the output, explain what the evidence establishes, and clean up.

## Success evidence

Process identity and command line; service active state and exit status; listening socket and bind address; relevant log lines; successful `curl` response. Do not expose the service outside localhost.

## Reflection

Compare the failed and healthy service state. Explain which layer caused the fault and why restarting alone would not prove a repair.

## Cleanup

Stop processes started for the lab and remove the disposable directory after preserving your notes.
