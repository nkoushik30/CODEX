# Experiment Tracking

Experiment tracking makes model development comparable, auditable and reproducible. A run should have immutable identity and link exact source revision, data snapshot, transformation, configuration, environment, seed, metrics and artifacts. Missing lineage makes results difficult to trust or recreate.

## Run structure and metrics

Record typed parameters, code/config, metric definitions (denominator, split, aggregation and step), time series, artifacts and status. Group hyperparameter trials and pipeline stages with parent/child relationships and budgets. Compare candidates on matched evaluation data, include baselines and report seed variation/uncertainty. Keep final test access controlled to avoid adaptive leakage.

## Artifacts and governance

Use content-digested immutable artifact references, access control, retention and deletion policy. Separate metadata from large artifact storage when appropriate. Protect credentials and sensitive data from run parameters/logs. Integrate approved runs with model registry and deployment provenance. Tracking outages should not silently reassign identities or corrupt results; buffer/checkpoint intentionally.

## Reproduction and audit

Recreate using stored data/code/config/environment and document nondeterminism. Audit metric definition, split, baseline, seed, artifact, reviewer and approval before promotion. Run dashboards should expose failed/partial runs and missing provenance rather than hiding them.

## References

- [MLflow Tracking](https://mlflow.org/docs/latest/ml/tracking/)
- [Weights & Biases experiments](https://docs.wandb.ai/guides/track/)
- [DVC experiments](https://dvc.org/doc/user-guide/experiment-management)
- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
