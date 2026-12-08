# Phase 5 practice

Read the [phase chapter](README.md).

## Guided exercise

Use the local Python SQL lab to build examples and events. For each historical prediction, return the latest event with timestamp at or before cutoff. Include another event after cutoff and a prediction with no events. Assert no leakage and correct null output.

## Independent exercise

A data source delivers an event at noon that occurred at 09:00. A prediction was scored at 10:00 the same day. Design an offline backfill that reproduces what online could have known. Introduce duplicate deliveries.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
