# Phase 2 — Mathematics and data literacy

**Focus:** Linear algebra, probability, statistics, calculus intuition, optimization, numerical stability, experimental design and data visualization.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Implement vector operations, sampling and confidence intervals; explain assumptions and failure modes rather than relying on formulas alone.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.


Start with [linear algebra for machine learning](chapters/01-linear-algebra-for-ml.md) and the [vector operations example](examples/vector_ops.py).

Probability, uncertainty and experiment interpretation are covered in [chapter 02](chapters/02-probability-and-statistics.md) and the `examples/` directory.
