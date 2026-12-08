# Advanced Python scenario solutions

Compare with the [scenario briefs](../scenarios.md).

## PY-01

Use a generator pipeline and accumulate the checksum in one pass. Compare against a materialized variant on a bounded subset and report Python version, row count and tracemalloc limitation.

## PY-02

Benchmark a representative fixture with warm-up, threads and processes, record serialization overhead and interpreter version. Do not generalize the result to native extensions.

## PY-03

Use a local fake and executor or async file library. Assert another coroutine progresses, set limits and cancellation cleanup. Avoid live endpoints.

## PY-04

Use wraps and retry only explicitly classified transient failures. Assert call count, exception passthrough and function metadata.

## PY-05

Place resource acquisition under a context manager and ensure generator close/exhaustion exits it. Test early consumer termination and exception cleanup.
