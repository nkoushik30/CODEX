# Phase 18 practice

Read the [phase chapter](README.md).

## Guided exercise

For buckets ≤50 ms: 900, ≤100 ms: 990, ≤500 ms: 1,000, determine the bucket containing p95. Then add traces for two slow requests, distinguish enqueue vs execution, and propose bounded labels.

## Independent exercise

Baseline service objective allows 0.1% failed requests. A 10-minute incident saw 8% failures among 12,000. Compute failure count and burn rate, and evaluate why 80× burn over 10 minutes is insufficient by itself to estimate monthly budget usage.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
