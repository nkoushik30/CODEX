# Phase 14 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

TTL-only can satisfy a bounded stale window only if every cache, browser and fallback policy obey the limit. Push invalidation improves normal speed but needs retry, lag monitoring and a max stale guard. Revalidate permission-sensitive status at authority or refuse if freshness cannot be established. Use timed probes after deletion across both routes, including an edge isolated from the invalidation stream, and verify safe response semantics.
