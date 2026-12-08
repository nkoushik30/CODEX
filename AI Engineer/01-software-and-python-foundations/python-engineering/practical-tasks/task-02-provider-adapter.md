# Independent task 02 — Provider adapter

## Problem

An AI product team is moving from one text-generation provider to two. Application behavior must remain stable across providers, including timeout, rate limit, malformed output and authorization failure. The team must be able to test without credentials or paid API calls.

## Requirements

- Define a typed provider interface and normalized result/error types.
- Implement two fakes with different response shapes.
- Apply finite request and overall workflow deadlines.
- Retry only selected transient failures with bounded attempts.
- Validate the returned output schema and record duration/attempt count without logging prompt text or credentials.
- Write tests for success, malformed output, timeout, rate limit, permanent auth error and retry exhaustion.

## Constraints and deliverables

No real API key or network call. Use only synthetic text. Deliver code, tests, a short architecture diagram, and a paragraph explaining cost/security trade-offs. Acceptance requires deterministic tests, a maximum retry count, stable caller-facing errors and no secrets/raw prompt in captured logs. Hints: inject a clock/sleeper and fake provider; keep provider-specific parsing in adapters.

Full solution approach: [SOLUTION.md](SOLUTION.md).
