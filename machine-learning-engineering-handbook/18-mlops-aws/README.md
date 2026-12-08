# MLOps, lineage, monitoring and AWS choices

MLOps connects source code, dataset snapshots, features, training runs, evaluation, artifact registration, promotion and rollback. A lineage manifest should include artifact digest, code revision, feature contract and data identity, versions, target and metrics. Preserve independent test data and record gates by model objective and slice. Experiment tracking addresses runs and evidence, while data versioning controls retrieval of exact inputs. A scheduled pipeline must be idempotent with partial failure recovery. A feature store can support reusable definitions, offline point-in-time training and low-latency online serving, but adds parity and retention obligations.

Monitor feature missingness, drift, service errors, latency and model quality separately. Label delay can conceal degradation. A drift alert indicates change, not necessarily loss of quality. AWS managed orchestration, object storage, SageMaker AI training or endpoints and Bedrock model access solve different parts of the system. Verify current service capabilities, pricing, regions and IAM policy before use. Estimate hosting, storage, data movement, logs and accelerator time. Prefer local synthetic labs when cloud behavior is not the target and never assume cleanup by deleting a single endpoint.

## Interview and revision

Explain which changes can be rolled back by switching artifacts and which require restoring or recomputing features.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)
- [Docker multi-stage builds](https://raw.githubusercontent.com/docker/docs/main/content/manuals/build/building/multi-stage.md)
- [OpenTelemetry signal overview](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/overview.md)
