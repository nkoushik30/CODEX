# Transformer and foundation model fundamentals

**Priority:** P0 · **Goal:** reason about tokenization, attention, context, inference and model choice.

## Tokens and embeddings

Tokenizers map text into model-specific token IDs; a token is not necessarily a word. Tokenization affects context use, cost and behavior across languages/code. Embeddings map token IDs into vectors. Positional information lets attention distinguish order.

Self-attention computes relationships among token representations using queries, keys and values. Multi-head attention learns several relationship projections; feed-forward layers transform each position; residual paths and normalization support deep optimization. Causal models mask future positions during generation. Encoder-style and encoder-decoder models have different input/output patterns.

## Foundation model lifecycle

Pretraining learns broad statistical structure from large corpora. Instruction tuning and preference/alignment methods shape responses, but do not guarantee factuality, safety or task fitness. Context windows, supported modalities, tool capabilities, latency, data handling terms, license and cost all affect model selection.

Inference cost depends on model, input/output tokens, batching, hardware, context/cache behavior and provider pricing. Quantization can reduce memory/latency with potential quality effects. Model outputs are probabilistic; version or backend changes can alter behavior.

## Practical tasks

1. Inspect token counts for representative multilingual/code inputs using the model's tokenizer.
2. Trace tensor shapes through a small attention example.
3. Compare two candidate models on a fixed task set for quality, latency, context and price, recording versions.

## References

Attention Is All You Need: <https://arxiv.org/abs/1706.03762> · Transformers docs: <https://huggingface.co/docs/transformers/> · model cards: <https://arxiv.org/abs/1810.03993>
