# Phase 3 practice

Read the [phase chapter](README.md).

## Guided exercise

Run the reservation concurrency harness and inspect how its latch creates simultaneous contention. Replace the stock check and decrement with separate synchronized calls in a scratch copy. Reason about an interleaving in which two buyers each observe 1. Use a barrier between observation and mutation to reproduce the error deterministically, and restore one critical section.

## Independent exercise

A service has 100 concurrent request threads and a downstream pool of 12. The service forwards 95 requests/s, with downstream call time 120 ms on average. Estimate downstream occupancy. Set an initial concurrency and queue policy, and specify a shutdown test.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
