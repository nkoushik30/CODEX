# Phase 2 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

The new connection example totals 200 ms. Reuse can avoid the DNS, TCP and TLS steps in the specified trace, giving roughly 100 ms. Real traces overlap and differ by connection policy. Persist an authenticated operation key plus outcome atomically, retry with the same key under an overall deadline and verify one state change after deliberately discarding the first response.
