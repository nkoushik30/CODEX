# Text Generation

Autoregressive text generation repeatedly selects a token from a conditional next-token distribution until a stop condition. Prompt construction, tokenizer, decoding, output constraints and post-processing define the deployed behavior. A response can be incomplete, malformed or unsupported even when fluent.

## Decoding strategies

Greedy decoding chooses highest-probability token; beam search tracks multiple candidates and may favor generic/high-probability phrasing. Sampling uses temperature, top-k or nucleus (top-p) truncation to trade diversity and repeatability. Repetition/frequency/presence penalties alter logits and may damage valid repeated structure. Constrained decoding restricts token sequences to grammar/schema/choice set where supported. Stop sequences, EOS, max-new-tokens, minimum length and streaming behavior need explicit contracts. Seed helps repeatability in some stacks but kernels/batching/provider changes can vary outputs.

## Prompt and context

Messages may include system/developer/user/assistant/tool roles; exact serialization and special tokens matter. Fit instructions, examples, retrieved context and query within context budget. Truncation strategy should preserve critical instructions/evidence and report dropped text. Use prompt templates with typed variables and escaping; don't concatenate untrusted content into control structure. Tool-call output must be schema-validated and authorization checked outside model. Streaming clients handle partial output, cancellation, disconnect, timeout and refusal.

## Quality and safety

Evaluate with representative fixed prompts and task-specific rubric/automatic metric plus human review. Track helpfulness, factuality/grounding, format validity, refusals, harmful outputs, latency, cost and variance by subgroup/language. Avoid using one reference metric as truth. Red-team injection, jailbreak, data exfiltration, toxic/biased completion and long-context edge cases. Apply output encoding/sanitization for display; model generation is not HTML-safe. High-impact outputs need clear uncertainty and escalation.

## References

- [Hugging Face generation strategies](https://huggingface.co/docs/transformers/generation_strategies)
- [OpenAI text generation guide](https://platform.openai.com/docs/guides/text)
- [OWASP LLM Top 10](https://owasp.org/www-project-top-10-for-large-language-model-applications/)
