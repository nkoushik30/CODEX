# AI serving patterns and capacity planning

**Priority:** P1 · **Prerequisites:** inference/model selection, APIs and observability. **Goal:** serve AI inference with bounded latency, concurrency and spend while planning for failures.

## Serving patterns

Batch inference processes a known dataset asynchronously; it supports high throughput and retry/reconciliation but returns results later. Synchronous endpoints serve request/response interactions and need strict deadlines. Streaming returns partial tokens earlier but introduces cancellation, partial output, backpressure and moderation concerns. Event-driven jobs decouple request acceptance from expensive computation through queues, but require status tracking and idempotent consumers.

Choose pattern based on user latency, workload shape, failure semantics and compute economics. A queue can absorb bursts but may increase time-to-result and backlog age. Set per-tenant quotas and queue limits. Reject or defer work transparently when capacity is exhausted.

## Concurrency and batching

Accelerators achieve better utilization with batching, but large batches use more memory and may increase wait time. Dynamic batching combines requests within a bounded delay; tune maximum batch/queue time against p95 latency and throughput. Model replicas require memory for weights and KV cache. Concurrency limits should account for prompt length, generated length and model-specific cache growth rather than request count alone.

Scale using workload signals such as queue depth/age, token throughput, GPU utilization/memory and latency. CPU utilization alone may poorly represent accelerator saturation. Cold starts and model loading can dominate response times; warm pools cost more. Autoscaling needs startup/readiness probes and graceful drain to avoid dropping active streams.

## SLO and capacity

Define latency objectives by request class and separate time-to-first-token from completion time. Track p50/p95/p99, queue wait, token throughput, error rate, timeout rate and cost per successful task. Capacity plans need expected arrival distribution, input/output lengths, concurrency, model size, batching, accelerator availability and failure headroom. Load tests should include realistic token-length distributions and rate limits, not only tiny synthetic prompts.

## Reliability and cost controls

Use circuit breakers and provider fallback only when quality/privacy constraints allow. Fallback can create inconsistent outputs and increase spend. Enforce per-request token/output budgets, concurrency caps, rate limits and budget alarms. Cache only when request identity, tenant permissions, model/prompt versions and freshness semantics make reuse safe; never share a cached private result across tenants.

## Practical tasks

1. Load-test a mock/local inference endpoint with short/long prompts and report latency percentiles and throughput.
2. Compare bounded dynamic batching settings using synthetic arrivals; show latency-throughput trade-off.
3. Define scaling triggers from queue age and token throughput; simulate saturation and recovery.
4. Design a cache key including model, prompt/index version and authorization scope; test cross-tenant isolation.

## Assessment

1. When is batch inference preferable to a synchronous endpoint?
2. What does streaming add operationally?
3. Why can batching hurt latency?
4. What signals better represent LLM workload than CPU alone?
5. What inputs affect KV-cache memory?
6. Why include queue age in autoscaling?
7. What should a capacity test include?
8. Why is cross-tenant cache sharing dangerous?
9. What is cost per successful task?
10. How should overload be handled?

## Key notes

- Serving pattern follows latency and failure requirements.
- Streaming has partial output/cancellation/moderation concerns.
- Queues buffer bursts but create backlog delay.
- Batching trades throughput for waiting/memory.
- Request count alone does not describe token workload.
- Capacity depends on model, sequence lengths and KV cache.
- Scale on queue/token/accelerator signals.
- Cold starts trade cost for readiness.
- Drain active streams before terminating replicas.
- Measure p95/p99 and queue time.
- Load test realistic prompt/output lengths.
- Bound tokens, concurrency, retries and tenant budgets.
- Cache keys need version and authorization scope.
- Fallback may violate quality/privacy assumptions.
- Define overload behavior and owner.

## References and research status

[vLLM documentation](https://docs.vllm.ai/), [Kubernetes autoscaling](https://kubernetes.io/docs/tasks/run-application/horizontal-pod-autoscale/), and [AWS Well-Architected Performance Efficiency](https://docs.aws.amazon.com/wellarchitected/latest/performance-efficiency-pillar/welcome.html). External pages returned HTTP tunnel 403; no inference service/load test was run.
