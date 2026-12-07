# Lab 01 — Safe inventory automation

## Goal

Write a script that accepts one directory, validates it, lists regular files including names with spaces, and returns documented exit codes. Add malformed-input and nonexistent-directory checks.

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

Script source; sample output; exit status for valid, missing and invalid inputs; no shell word-splitting for paths with spaces.

## Reflection

Explain how the implementation avoids unsafe interpolation and what should change before using it against remote infrastructure.

## Cleanup

Stop processes started for the lab and remove the disposable directory after preserving your notes.
