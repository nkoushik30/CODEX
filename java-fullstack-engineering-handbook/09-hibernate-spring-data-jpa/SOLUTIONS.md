# Phase 9 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use a FK from line to order and make aggregate ownership explicit. Page order summary projections without collections and fetch a detail view with only required lines. To include lines in a page, fetch parent IDs first and batch by IDs while maintaining order. Add a version column for mutable order state. Stale update returns a clear conflict under API policy. Verify query count as well as returned results.
