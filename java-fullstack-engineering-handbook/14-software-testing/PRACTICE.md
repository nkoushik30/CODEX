# Phase 14 practice

Read the [phase chapter](README.md).

## Guided exercise

Run the catalog Maven integration tests. Explain which assertions verify token failures, duplicate creation, migration startup and nonnegative stock. Replace one critical test assertion with a faulty behavior path in a scratch copy and verify the real assertion catches it.

## Independent exercise

Design a test pyramid for a checkout flow with a payment simulator and inventory DB. Include timeout-after-commit, malformed request, disallowed user, duplicate retry and UI failure. Label tests by actual dependency.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
