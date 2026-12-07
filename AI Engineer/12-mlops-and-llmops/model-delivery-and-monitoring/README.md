# Model delivery and monitoring

**Priority:** P0 · **Goal:** release models and AI applications with traceability, health checks and rollback.

## Versioned artifacts

Track source revision, dependency lock, data version, preprocessing, model weights, prompt/template, retrieval index and evaluation report. A registry records stages and metadata; it does not prove artifact quality. Promotion should require reproducible checks and an authorized approval path. Keep secrets in managed stores and use workload identity where supported.

## Deployment patterns

Batch inference suits scheduled/offline workloads; online endpoints serve synchronous requests; streaming supports incremental response but complicates cancellation and partial failures. Canary/shadow deployments compare behavior under limited exposure. Rollback may need reverting model, prompt, index and schema together. Database/index changes require backward compatibility.

## Monitoring

Track service metrics (latency percentiles, error rate, saturation, token/compute usage), application outcomes (task success, abstention, escalation), input/data drift and model-specific quality signals. Logs should minimize sensitive content; use IDs/hashes and redaction. Drift alerts need an owner and validated response; distribution shift does not automatically mean quality declined.

## Practical tasks

1. Build a release manifest and gate deployment on fixed evaluation results.
2. Run a shadow/canary comparison and define rollback thresholds.
3. Simulate provider timeout, rate limit and malformed output; test fallback and alerting.

## References

MLflow: <https://mlflow.org/docs/latest/> · OpenTelemetry: <https://opentelemetry.io/docs/> · Google SRE workbook: <https://sre.google/workbook/table-of-contents/>
