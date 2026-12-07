# Lab 01 — Review and recover a change

## Goal

Create a temporary Git repository. Make a feature branch with a focused change, merge a conflicting change from a second branch, resolve it, inspect the staged diff, and use `git revert` to undo an intentionally bad commit.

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

Clean status; conflict-free final file; reviewable commit history; revert commit that restores the earlier content without rewriting history.

## Reflection

Describe when restore, revert, reset and reflog are appropriate. Keep the exercise local; do not force-push.

## Cleanup

Stop processes started for the lab and remove the disposable directory after preserving your notes.
