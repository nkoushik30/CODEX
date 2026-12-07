# Lab 01 — Leakage-safe dataset build

## Goal

Use a small synthetic or licensed public dataset. Validate schema, identify duplicates, choose a grouped or temporal split matching the intended use, and emit a manifest with source/license, transformation version and partition counts.

## Procedure

1. Create a clean repository and record runtime/dependency versions.
2. Define the task, data assumptions and success criteria before implementation.
3. Implement the smallest end-to-end version and add automated checks.
4. Run one controlled failure or boundary case.
5. Review outputs and document limitations, security and cost.

## Success evidence

Demonstrate no group overlap, no learned transform fit on validation/test, reproducible row counts and a documented data card. Do not upload private data.

## Cleanup

Remove temporary data, indexes, credentials and model artifacts that are not intentionally retained. No AWS or paid model API is required for this lab.
