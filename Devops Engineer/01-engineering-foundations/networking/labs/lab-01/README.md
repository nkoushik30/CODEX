# Lab 01 — Local request path

## Goal

Start a local HTTP listener, resolve `localhost`, inspect the route and listener, then compare a successful request with a request to a closed port. Record the observed error at each layer.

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

Resolver output; route; listener address/port; HTTP response for the open port; refusal/timeout behavior for closed/unreachable paths.

## Reflection

Explain why ping success does not establish that an application port is reachable, and why a timeout differs from an immediate refusal.

## Cleanup

Stop processes started for the lab and remove the disposable directory after preserving your notes.
