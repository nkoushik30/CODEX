# Lab 01 — Baseline and error analysis

## Goal

Train a simple baseline and one candidate model on a fixed dataset. Define the target metric and split protocol before tuning. Compare metrics and inspect false positives/negatives or largest residuals.

## Procedure

1. Create a clean repository and record runtime/dependency versions.
2. Define the task, data assumptions and success criteria before implementation.
3. Implement the smallest end-to-end version and add automated checks.
4. Run one controlled failure or boundary case.
5. Review outputs and document limitations, security and cost.

## Success evidence

Record dataset hash, split, random seed, metric definitions and confidence/variation. Show one leakage test and explain why the test partition was not used for model selection.

## Cleanup

Remove temporary data, indexes, credentials and model artifacts that are not intentionally retained. No AWS or paid model API is required for this lab.
