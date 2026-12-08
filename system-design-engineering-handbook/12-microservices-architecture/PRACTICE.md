# Phase 12 practice

Read the [phase chapter](README.md).

## Guided exercise

Model a checkout with optional email and necessary inventory. Document its synchronous request path and mark the point beyond which a timeout can hide a commit. Then isolate the optional dependency using an asynchronous outbox and a separate worker pool. Exercise a provider outage with retries bounded by age.

## Independent exercise

Inventory times out at 1.5 s but checkout's end-to-end target is 1 s. Each of three nested clients is configured with two attempts. Compute worst upstream fanout and propose a revised policy.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
