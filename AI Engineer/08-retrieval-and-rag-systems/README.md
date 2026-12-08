# Phase 8 — Retrieval and RAG systems

**Focus:** Document ingestion, chunking, embeddings, vector/hybrid search, metadata filters, reranking, citations, access control, freshness and retrieval evaluation.

## Outcomes

Explain the core concepts, implement a small working example, identify likely failure modes, and document operational and ethical limits. Treat a model output as a probabilistic system response, not a guarantee.

## Practical milestone

Build a small corpus QA system and measure retrieval separately from answer quality.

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

[Grounded corpus question answering](../08-retrieval-and-rag-systems/rag-engineering/README.md) · [Lab 01](../08-retrieval-and-rag-systems/rag-engineering/labs/lab-01/README.md)

For retrieval stages, access filtering and recall evaluation, see [retrieval pipeline chapter](chapters/01-retrieval-pipeline-and-evaluation.md).
