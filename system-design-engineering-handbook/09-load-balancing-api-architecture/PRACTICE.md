# Phase 9 practice

Read the [phase chapter](README.md).

## Guided exercise

Simulate a token bucket with capacity 5 and refill 2/s, starting full. At t=0 send 7 requests. Verify 5 accepted. At t=0.5 seconds send 2 and verify 1 accepted. Use an injected monotonic clock rather than wall-clock sleeps.

## Independent exercise

A public API must serve 100 requests/min averaged over tenants, permit a burst of 10 and protect the shared database from global bursts. Define per-tenant and global rules. Include a trusted identity boundary and a test for gateway loss.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
