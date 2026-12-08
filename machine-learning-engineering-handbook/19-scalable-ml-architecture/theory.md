# Scalable ML Architecture

Scaling ML means scaling data ingestion, feature generation, training, evaluation, registry and inference while preserving correctness, quality, privacy and operations. More machines may increase communication, coordination and cost without useful throughput. Define measurable SLOs and test with representative workload.

## Data and training scale

Size event rates/bytes, retention, late-data replay and partition skew. Feature pipelines need schema/version and idempotent backfills. Distributed training chooses data/model parallelism based on model, network, memory and hardware; measure scaling efficiency, all-reduce/data-loading bottlenecks and checkpoint recovery. Evaluation can parallelize slices but must preserve holdout access and deterministic aggregation.

## Serving and tenancy

Inference capacity depends on model weights, KV cache/context, concurrency, input/output token distribution, batching and accelerator availability. Use queue age, p99 and useful throughput for autoscaling/admission. Online feature stores need freshness, partition/hot-key management and safe fallback. Multi-tenant platforms enforce identity, fair scheduling, quotas and data/cache/index isolation.

## Global operations and cost

Regional rollout coordinates compatible model/feature/index versions, capacity, consistency and rollback. Minimize copies/egress while meeting locality/privacy. Include idle headroom, training frequency, storage/network, endpoint warm capacity and human review in total cost. Validate peak, N-1, burst, skew, version migration and degraded quality.

## References

- [Horovod](https://horovod.ai/)
- [PyTorch Distributed](https://pytorch.org/tutorials/beginner/dist_overview.html)
- [vLLM](https://docs.vllm.ai/)
- [Google SRE: Handling Overload](https://sre.google/sre-book/handling-overload/)
