# Amazon SageMaker AI

Amazon SageMaker AI provides managed capabilities for notebooks/studio, processing, training, feature management, model registry, endpoints and pipelines. Managed infrastructure changes operational burden but does not remove responsibilities for data access, artifact provenance, network, cost, model validity and recovery. Confirm current service feature/instance availability in target region.

## Build and train

Use controlled environments and execution roles. Processing jobs validate/transform data; training jobs consume versioned S3 inputs, write checkpoints/artifacts and may use distributed/spot compute. Pin image digest, code, data and configuration. VPC configuration, S3/KMS endpoint, bucket and execution role policies must align. SageMaker Pipelines can orchestrate processing, training, evaluation, registry and condition-based approval.

## Registry, features and deployment

Model Registry stores versions/lineage/approval. Feature Store separates offline and online access with event-time semantics. Hosting choices include real-time, async, serverless, multi-model and batch transform; compare latency, traffic, model size, idle cost and quotas. Use deployment guardrails, variants/canary, autoscaling and rollback. Model Monitor/data capture requires deliberate sensitive-data minimization and retention.

## Operations and cost

Track endpoint invocation/latency/errors, worker capacity, job completion, data/model quality and drift. Model notebook and endpoint idle cost, storage, data transfer, failed retries and logs. Use lifecycle controls, quotas and budgets. Test interruption recovery, VPC path, registry approval and endpoint rollback.

## References

- [SageMaker Developer Guide](https://docs.aws.amazon.com/sagemaker/latest/dg/whatis.html)
- [SageMaker Pipelines](https://docs.aws.amazon.com/sagemaker/latest/dg/pipelines.html)
- [SageMaker Model Registry](https://docs.aws.amazon.com/sagemaker/latest/dg/model-registry.html)
- [SageMaker deployment options](https://docs.aws.amazon.com/sagemaker/latest/dg/deploy-model-options.html)
