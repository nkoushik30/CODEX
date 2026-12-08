# LLM Serving and Optimization practical task solutions

1. **Solution:** Measure task quality, p95/p99 latency, throughput, availability, cost/request and error/refusal across workload cohorts.
2. **Solution:** Benchmark dynamic/static batch size, queue wait and memory against latency target and throughput.
3. **Solution:** Estimate context/concurrency footprint, use paging/cache sharing or quantization where supported, then validate quality and tail latency.
4. **Solution:** Compare supported formats and representative prompts for task quality, memory, throughput and hardware compatibility.
5. **Solution:** Use queue depth/age, in-flight work and accelerator utilization with cold-start lead time and saturation guard.
6. **Solution:** Bound queue length and token/context budgets; reject or degrade predictably under overload.
7. **Solution:** Use immutable artifacts, route version/cohort explicitly, shadow then canary and retain rollback.
8. **Solution:** Remove redundant context, constrain output tokens, cache only safely keyed reusable components and measure quality impact.
9. **Solution:** Drain unhealthy worker, fail over within capacity, preserve request idempotency and expose degradation.
10. **Solution:** Authenticate caller, enforce per-tenant quotas, prevent prompt/data leakage and restrict admin/model download.
11. **Solution:** Use representative prompt/output lengths, concurrency, warm/cold paths, cancellation and saturation.
12. **Solution:** Shorten context, queue, switch approved lower-cost model or return bounded unavailable result without unsafe silent change.
