# Phase 7 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Self invocation can bypass the proxy. Move the transaction boundary to a separate bean exposed through constructor injection or restructure the outer method so the intended behavior is one transaction. Test failure after the inner call and verify durable results against the actual configuration. Keep explicit transaction semantics instead of relying on annotation placement without a behavior test.
