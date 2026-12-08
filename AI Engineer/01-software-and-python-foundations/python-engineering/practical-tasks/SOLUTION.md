# Provider adapter — solution approach

Create a small `Protocol` or abstract interface such as `generate(request) -> ProviderResponse`, then implement provider-specific adapters that normalize wire responses into a typed result. Normalize errors into a finite set such as `Timeout`, `RateLimited`, `Unauthorized`, `Unavailable` and `InvalidResponse`; preserve provider detail only in restricted diagnostics.

The orchestration layer owns total deadline and retry policy. Use an injected sleep/clock for deterministic tests, exponential backoff with jitter in production, and a strict attempt cap. Do not retry authorization errors or malformed output by default. Validate the normalized result against a schema before returning it. Emit request ID, provider/version, elapsed time, attempt count and outcome category; never emit prompt, token or response body by default. Test each branch with fake adapters and assert the retry count and captured logs.

An alternative design uses a third-party orchestration library, but the same ownership boundaries, timeout/cost guardrails and output validation still need tests. Do not infer that two providers have identical privacy terms, capabilities, context limits or retry semantics.
