# Phase 3 practice

Read the [phase chapter](README.md).

## Guided exercise

Use `Files.newBufferedReader(path, UTF_8)` in a try-with-resources block and read records with line numbers. Parse a count per line, distinguish invalid integer from file failure, and verify a failed final record produces an observable failure. Use an injected reader in a unit test before interacting with files.

## Independent exercise

Aggregate counts per key with several worker threads. Compare a shared mutable `HashMap` to `ConcurrentHashMap.merge` and to per-worker aggregation. Define overflow, malformed input and shutdown semantics.

Check the result against the [worked solution](SOLUTIONS.md) after trying it.
