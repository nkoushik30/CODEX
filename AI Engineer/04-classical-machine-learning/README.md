# Phase 4 — Classical machine learning

**Focus:** Supervised/unsupervised learning, regression, classification, trees/ensembles, clustering, feature engineering, leakage, validation, metrics, calibration and interpretability.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Compare a baseline with a tuned model using leakage-safe splits and an error analysis.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.

## Topic guide

[Baseline and error analysis](../04-classical-machine-learning/model-validation-and-metrics/README.md) · [Lab 01](../04-classical-machine-learning/model-validation-and-metrics/labs/lab-01/README.md)


Start with [supervised learning fundamentals](chapters/01-supervised-learning.md).


Common model families and preprocessing choices are covered in [chapter 02](chapters/02-regression-and-classification-models.md).


Metric choice, calibration, uncertainty and split design are explained in [chapter 03](chapters/03-metrics-and-cross-validation.md).


Unsupervised methods and feature engineering are covered in [chapter 04](chapters/04-unsupervised-learning-and-feature-engineering.md).
