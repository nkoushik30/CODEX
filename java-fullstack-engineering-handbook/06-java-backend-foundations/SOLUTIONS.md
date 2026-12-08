# Phase 6 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Borrow a connection, disable autocommit before the first operation and use parameterized statements. `commit()` only on success and `rollback()` on error. Preserve the original exception and suppressed rollback failure when relevant. Use a temporary database and query the result from a new connection. Connection close should return a valid resource to the pool according to its contract.
