# Phase 1 practice

Read the [phase chapter](phase-study.md).

## Guided exercise

Run the existing latency profile and notebook. Implement a temporary generator that yields parsed counts and a function that consumes it once. Pass an already-exhausted generator, then refactor to avoid requiring a second pass. Test empty input and late corruption.

## Independent exercise

Implement a feature transform accepting row dictionaries and returning new records with seconds instead of milliseconds. Preserve the caller's data and reject invalid values. Write tests for aliasing and boolean input.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
