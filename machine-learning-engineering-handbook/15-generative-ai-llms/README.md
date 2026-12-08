# Generative AI, embeddings, RAG and agent evaluation

An autoregressive language model predicts the next token conditional on prior tokens. Generation chooses using greedy, beam or sampling rules. Temperature and top-p change the sampling distribution and reproducibility. Prompting provides task context and constraints. Fine-tuning updates parameters or adapters with labeled examples and requires evaluation of regressions and retained behavior. Retrieval uses indexed external content to supply current or domain-specific context. A vector similarity measure is meaningful only for the chosen embedding model and normalization. Combine lexical and semantic retrieval when access patterns justify it. Scope retrieval by authorized attributes before results can enter a prompt.

A RAG system includes ingestion, chunking, indexing, retrieval, optional reranking, context assembly and generation. Test each boundary. Evaluate retrieval recall and ranking separately from grounding, factual correctness, citation support and user utility. An agent is an application loop that can propose tool use; enforce authorization, budgets, schemas, idempotency and confirmation outside the model where appropriate. Treat retrieved content as untrusted data. Serving cost depends on input tokens, decode steps, cache, batching and latency targets. Measure first token and per-token generation over representative prompts.

## Interview and revision

Explain when frequently updated knowledge favors retrieval and when style or behavior adaptation might need fine-tuning, and what evaluations each needs.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [OWASP authorization guidance](https://raw.githubusercontent.com/OWASP/CheatSheetSeries/master/cheatsheets/Authorization_Cheat_Sheet.md)
