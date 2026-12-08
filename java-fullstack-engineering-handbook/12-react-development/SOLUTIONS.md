# Phase 12 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Keep a cache entry keyed by item, write a pending update with a request generation and reconcile with the server revision. Roll back only the still-current optimistic mutation. If writes can race, choose a server contract such as conditional revision and an idempotent desired-state operation. Show server error without removing unrelated user edits.
