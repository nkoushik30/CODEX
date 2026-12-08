# Phase 12 — MLOps and LLMOps

**Focus:** CI/CD/CT, data/model/prompt versioning, pipelines, registries, deployment gates, drift, feedback, monitoring, incident response and reproducibility.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Build a release pipeline that validates data/model/prompt changes and records lineage, evaluation and rollback state.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.

See [model lineage and release workflow](chapters/01-lineage-and-model-release.md) for gated promotion and rollback.
