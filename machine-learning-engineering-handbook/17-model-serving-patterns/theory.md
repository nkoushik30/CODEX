# Model-Serving Patterns

Serving pattern should match prediction freshness, latency, throughput, privacy and operational requirements. Raw throughput is not enough; account for model quality, feature correctness and cost per useful prediction.

## Common patterns

Online serving computes per request under tight deadlines; it needs low-latency feature retrieval, bounded queues and explicit overload behavior. Batch inference processes a snapshot or stream with checkpointing, idempotent writes and replay. Async serving accepts a durable job and exposes status/result with expiry, cancellation and failure semantics. Edge inference trades central control for locality, privacy/offline operation and device constraints. Serverless may fit intermittent small workloads but model size, cold starts, quotas and accelerator support matter.

Model multiplexing/ensembles share resources but add memory, loading, latency and dependency constraints. Design per-model/version/tenant quotas and define behavior when ensemble members fail. Fallbacks need compatible semantics and calibration; never silently return a materially different output contract.

## Features and rollout

Use point-in-time-correct, versioned features and define freshness. Online/batch paths must share feature semantics and reconcile results. Canary routing should be deterministic and preserve model/version/cohort identity. Account for old/new artifact overlap, warmup, accelerator capacity and readiness. Batch replays use stable keys and checkpoints.

## Selection and operations

Compare request shape, data locality, quality, latency, cold start, throughput, cost, failure modes and team capability. Monitor queue age, feature freshness, model load, version distribution, fallback, useful throughput and quality. Define rollback, artifact updates and drift response.

## References

- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [AWS SageMaker inference options](https://docs.aws.amazon.com/sagemaker/latest/dg/deploy-model-options.html)
- [KServe](https://kserve.github.io/website/)
- [NVIDIA Triton](https://github.com/triton-inference-server/server)
