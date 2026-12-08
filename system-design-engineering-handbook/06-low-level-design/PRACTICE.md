# Phase 6 practice

Read the [phase chapter](README.md).

## Guided exercise

Use the stock/operation abstraction to model one parking slot and check the one-allocation invariant. Create an ADR for how long a hold lasts, a sequence for expiry versus arrival and an assertion for each ordering. Write separate failure states for expired, occupied and already replayed.

## Independent exercise

Design a payment-free meeting room scheduler. For half-open intervals `[start,end)`, two bookings conflict when `a.start < b.end && b.start < a.end`. Implement single-room search with sorted starts and compare an O(n) scan versus checking neighbors in a balanced ordered structure. Handle cancellation and concurrent create.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
