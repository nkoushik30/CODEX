# Phase 6 — Transformers and foundation models

**Focus:** Tokenization, embeddings, attention, positional encoding, transformer blocks, pretraining, instruction tuning, inference, context windows, quantization and model selection.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Trace tokenization and attention shapes, then compare local and hosted model constraints.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.

See [tokenization, embeddings and attention](chapters/01-tokenization-and-attention.md) for transformer internals.

See [inference and model selection](chapters/02-inference-and-model-selection.md) for generation settings and serving trade-offs.
