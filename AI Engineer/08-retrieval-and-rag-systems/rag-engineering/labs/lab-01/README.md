# Lab 01 — Grounded corpus question answering

## Goal

Build a small local index over a public corpus with stable source IDs. Evaluate retrieval and answer quality separately. Include a no-answer path and ensure source text is untrusted context.

## Procedure

1. Create a clean repository and record runtime/dependency versions.
2. Define the task, data assumptions and success criteria before implementation.
3. Implement the smallest end-to-end version and add automated checks.
4. Run one controlled failure or boundary case.
5. Review outputs and document limitations, security and cost.

## Success evidence

Report retrieval recall@k on labeled queries, citation/source correctness, latency and failures. Add synthetic user labels and prove that access filters prevent cross-user retrieval.

## Cleanup

Remove temporary data, indexes, credentials and model artifacts that are not intentionally retained. No AWS or paid model API is required for this lab.
