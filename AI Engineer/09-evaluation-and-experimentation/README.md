# Phase 9 — Evaluation and experimentation

**Focus:** Offline datasets, golden sets, metrics, human review, LLM-as-judge limits, statistical tests, online experiments, regression suites and observability.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Create a versioned evaluation set, run a baseline comparison, inspect failures and define release thresholds.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.

For evaluation-set design, metric selection and release gates, see [chapter 01](chapters/01-evaluation-datasets-and-metrics.md).

For controlled comparisons and human rating design, read [experiment design and human review](chapters/02-experiment-design-and-human-review.md).
