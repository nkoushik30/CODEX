# Phase 18 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Failures are `0.08×12,000 = 960`. Burn is `0.08/0.001 = 80×`. Budget use depends on actual monthly eligible request volume and time-window traffic. Put p95 in the 50–100 ms bucket and report measurement resolution. Use separate metrics for pool wait and downstream latency plus sampled traces keyed by stable IDs.
