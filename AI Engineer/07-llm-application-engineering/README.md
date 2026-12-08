# Phase 7 — LLM application engineering

**Focus:** Prompt design, structured outputs, tool/function calling, orchestration, state, memory boundaries, retries, caching, routing and human review.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Build a typed application workflow with explicit tool schemas, timeout budgets and a deterministic fallback.

## Engineering habits

- Version code, configuration, dependencies and relevant data/model artifacts.
- Record assumptions, licenses, provenance and evaluation evidence.
- Separate training, validation and test data before tuning; prevent leakage.
- Measure quality and resource use on representative workloads.
- Keep secrets and private data out of source control, prompts, logs and public demos.
- State whether examples were executed, syntax-checked or are illustrative.

## Completion evidence

Submit source and setup instructions, a test or evaluation report, error analysis, known limitations, and a short explanation of trade-offs. Reading alone does not complete this phase.

See [prompt design and structured output](chapters/01-prompt-design-and-structured-output.md) for prompt contracts, validation and injection controls.

See [tool calling and agent workflows](chapters/02-tool-calling-and-agent-workflows.md) for constrained action design.
