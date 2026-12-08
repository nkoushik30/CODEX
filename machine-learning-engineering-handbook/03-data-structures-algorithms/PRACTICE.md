# Phase 3 practice

Read the [phase chapter](README.md).

## Guided exercise

Use a fixed heap for top 3 anomaly scores among numbers `4,7,1,7,6,2`. Decide tie behavior and verify output with a full sort. Add an empty stream and fewer than k values.

## Independent exercise

A batch groups features per entity and needs the most recent event. Read events in arbitrary arrival order and retain at most one per entity. Handle equal timestamps with a stable ID and compute memory growth.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
