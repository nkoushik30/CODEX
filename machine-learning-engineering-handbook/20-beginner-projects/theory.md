# Beginner ML Projects

Beginner projects should demonstrate sound reasoning before framework complexity. Each project states a question, target and intended decision; validates data rights/quality; establishes a simple baseline; uses leakage-safe evaluation; and documents limitations. A high score on a small notebook is not production readiness.

## Project options

- **Tabular:** classification/regression with train-only preprocessing pipeline, dummy baseline, metrics matched to error costs and subgroup checks.
- **Text:** small licensed text dataset, clear taxonomy, TF-IDF baseline, class-level precision/recall and uncertainty/abstention.
- **Image:** permitted dataset, group/stratified split, train-only augmentation, confusion analysis and model card.
- **Recommendation:** popularity/content baseline, chronological split, cold-start coverage, diversity and ranking metric.
- **Forecasting:** naive/seasonal baseline, rolling origins, horizon metrics and uncertainty.
- **API/monitoring extension:** typed input validation, immutable artifact, local service, schema/score monitoring and stable errors.

## Minimum project deliverables

README with objective, data source/license, setup, split, baseline, metric, results, uncertainty, limitations and evidence tier. Include reproducible environment/config/seed, tests for key behavior, artifact identity, privacy review and safe intended-use statement. Mark prototype versus benchmark versus deployed evidence honestly.

## References

- [scikit-learn MOOC](https://inria.github.io/scikit-learn-mooc/)
- [UCI Machine Learning Repository](https://archive.ics.uci.edu/)
- [Hugging Face Datasets](https://huggingface.co/docs/datasets/)
- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
