# Lab 01 — Testable preprocessing package

## Goal

Implement a text preprocessing function and CLI with schema/input validation, at least five unit tests, structured error output and a fake inference provider. Use a virtual environment and lock dependencies.

## Procedure

1. Create a clean repository and record runtime/dependency versions.
2. Define the task, data assumptions and success criteria before implementation.
3. Implement the smallest end-to-end version and add automated checks.
4. Run one controlled failure or boundary case.
5. Review outputs and document limitations, security and cost.

## Success evidence

Test output on normal, empty, malformed and Unicode input. Confirm timeout behavior through the fake provider. Verify logs contain neither keys nor raw sensitive fixtures.

## Cleanup

Remove temporary data, indexes, credentials and model artifacts that are not intentionally retained. No AWS or paid model API is required for this lab.
