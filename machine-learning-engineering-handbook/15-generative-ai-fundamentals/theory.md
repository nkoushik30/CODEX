# Generative AI Fundamentals

Generative AI models learn distributions over sequences or structured outputs and produce content conditioned on input. Large language models tokenize text, process token sequences and produce next-token distributions; image/audio/video models use modality-specific representations and objectives. Fluent output is probabilistic generation, not a guarantee of factuality.

## Model lifecycle and methods

Pretraining learns broad representations; instruction tuning adapts behavior to instruction examples; preference optimization (RLHF/DPO families) steers output under particular data/objectives. Fine-tuning updates weights; retrieval-augmented generation provides external context at inference; prompting shapes one request without parameter update. Choose based on knowledge freshness, data sensitivity, compute, latency, behavior and maintenance. Multimodal models have modality-specific tokenization and cost.

## Generation controls

Context limits include instructions, user input, retrieved passages, tool messages and completion. Token count is tokenizer-specific and differs from words/characters. Temperature rescales logits; top-k/top-p restrict candidates; greedy/beam decoding are alternatives. These affect diversity/repeatability, not truth. Bound output tokens/time/cost, use stop conditions, validate structured output and handle truncation/refusal distinctly. Tool calls need typed schemas and deterministic authorization outside model output.

## Failure and risk

Hallucinations, prompt injection, sensitive data exposure, bias, harmful output, copyright/provenance, tool misuse and overreliance need threat modeling and evaluation. Treat retrieved/user content as untrusted; instruction wording alone is not a security boundary. Retrieval can be stale or irrelevant, and generation may ignore evidence. Use allowlisted tools, least privilege, schema validation, human review/abstention and redacted logs according to risk.

## Cost, evaluation and operations

Estimate input/output tokens, requests, retries, context, cache and model rates plus retrieval, GPU hosting, logging and evaluation. Evaluate representative held-out prompts, task/rubric metrics, factual grounding, safety slices, latency and cost. Record model/provider/version, tokenizer, prompt, decoding, retrieved sources and tool versions. Monitor drift and regressions. Benchmarks apply only to tested protocols/distributions.

## References

- [NIST AI Risk Management Framework](https://www.nist.gov/itl/ai-risk-management-framework)
- [Hugging Face generation strategies](https://huggingface.co/docs/transformers/generation_strategies)
- [OWASP Top 10 for LLM Applications](https://owasp.org/www-project-top-10-for-large-language-model-applications/)
