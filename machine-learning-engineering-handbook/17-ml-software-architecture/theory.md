# Machine Learning Software Architecture

A model system is a versioned data/software product, not just a serialized weight file. Define contracts among data ingestion, feature transformations, training, evaluation, registry, deployment and consumers. Make model, preprocessing, tokenizer, schema and runtime versions observable and rollbackable.

## Serving boundaries

Expose typed prediction interfaces with authentication, authorization, input bounds, timeouts, backpressure and explicit errors. Separate online and batch paths when latency/volume constraints differ; share feature semantics and reconcile outputs. Validate schema by name/type and define missing/unknown behavior. Keep preprocessing deterministic and test training-serving parity with golden examples.

## Artifact and lifecycle

A model registry should connect immutable artifacts to code, data snapshot, config, environment, metrics, approvals and intended use. Mutable aliases may aid routing but cannot replace immutable artifact identity in logs. Promotion includes quality/safety gates, resource benchmark, staged canary, monitoring and rollback. Keep model card, lineage and deprecation policy.

## Reliability and governance

Control concurrency, batch size, queue, input shape, memory and deadlines. Isolate tenants and model versions where risk/capacity requires. Capture minimal safe lineage: request/correlation ID, model/runtime/feature versions and outcome, with privacy/access/retention policy. Architecture tests cover schema compatibility, golden feature parity, artifact provenance, rollback and multi-tenant boundaries.

## References

- [MLflow Model Registry](https://mlflow.org/docs/latest/ml/model-registry/)
- [Triton Inference Server](https://github.com/triton-inference-server/server)
- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [Model Cards](https://arxiv.org/abs/1810.03993)
