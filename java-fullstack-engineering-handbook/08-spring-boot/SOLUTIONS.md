# Phase 8 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Order by immutable unique key or an immutable `(createdAt,id)` pair. Validate cursor bounds and scope, query rows strictly after the prior ordered key, and fetch one extra row to decide whether another page exists. Return a continuation token when a further page exists. This avoids ordinary offset drift; it does not create snapshot isolation across page requests. Limit page size, return predictable validation errors and test the chosen consistency behavior.
