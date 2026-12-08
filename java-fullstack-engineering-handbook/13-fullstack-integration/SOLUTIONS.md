# Phase 13 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Return a revision or ETag and send it in the next mutation, using a conditional update. Return 412 for failed HTTP precondition if using `If-Match` under the declared contract. Keep user's pending values, fetch current state, and offer merge or retry. Verify no lost update and test with both an old and new browser bundle.
