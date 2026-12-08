# Phase 3 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use a concurrent atomic per-key merge or local maps combined after joining. The latter can reduce contention for skewed keys at the cost of duplicate key storage. Check overflow inside a merge if required. Bound work submission and preserve exceptions from futures. A whole cross-key invariant needs an additional transaction or lock; atomic `merge` handles each key only.
