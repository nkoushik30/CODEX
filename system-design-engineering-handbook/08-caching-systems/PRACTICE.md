# Phase 8 practice

Read the [phase chapter](README.md).

## Guided exercise

Build a Java access-ordered `LinkedHashMap` with capacity 2. Insert A and B, read A, insert C and verify B is removed. Add a clock-driven TTL check. Test exact expiration and ensure an expired read does not update recency before removal.

## Independent exercise

At 1,000 requests/s with 95% hits, origin sees about 50/s. The cache becomes unavailable and origin capacity is 150/s. Design fallback preserving critical product reads and bound expected origin rate. Identify which reads must fail closed.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
