# Phase 17 practice

Read the [phase chapter](README.md).

## Guided exercise

Draw two views for the provided catalog: classes for one reserve command, and deployed browser, service and database. Trace one POST and a concurrent competing call. State which production failure is outside the local test guarantees.

## Independent exercise

Choose a design for peak 300 reads/s and 40 writes/s with one hot product. Compare DB-only lookup, cache-aside and streamed catalog projection. Add a consistency rule for reservation and a rollback test.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
