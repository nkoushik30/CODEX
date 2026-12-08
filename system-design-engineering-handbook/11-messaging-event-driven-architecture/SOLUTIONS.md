# Phase 11 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Backlog is `(130−80)×20 = 1,000` and net drain is `80−50 = 30/s`, about 33.33 s. Track oldest unprocessed age plus inflow and completion. Bound retries with backoff and place persistent failures in a managed dead-letter path with original identity. Replaying after repair should remain deduplicated.
