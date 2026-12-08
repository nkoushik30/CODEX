# Phase 3 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use `dict[entity] -> (event_time, event_id, value)` and replace when the tuple compares greater. Complexity is expected O(n) time, O(unique entities) state. Fail or spill when that distinct count exceeds the designed state bound. Reject malformed timestamps before comparisons. If event freshness is measured for serving, decide how late events affect the stored result.
