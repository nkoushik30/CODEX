# LLM Internals

An autoregressive LLM maps token IDs to embeddings, processes hidden states through Transformer layers, and projects the final state to vocabulary logits. The tokenizer and model weights are coupled artifacts: token IDs have meaning only under their vocabulary/config. Special tokens delimit roles, turns, tools and modality. Context length includes prompt and generated tokens and is bounded by model/runtime configuration.

## Transformer and position

Self-attention combines query/key/value projections; causal masks prevent future-token access. Rotary/relative/absolute positional methods encode order. Layer normalization, residual pathways and feed-forward blocks transform representations. Grouped-query and multi-query attention share keys/values across query heads to reduce KV cache size. Mixture-of-experts routes tokens to subsets of experts; router load balance, capacity overflow and communication affect actual throughput. Dense model parameter count does not fully predict active compute or serving memory.

## Training and inference

Pretraining commonly optimizes next-token cross entropy over large corpora. Data dedup, quality, contamination, sequence packing, curriculum, optimizer, learning-rate schedule, distributed parallelism and checkpointing shape results. Instruction tuning, preference optimization and continued pretraining alter behavior/knowledge. At inference, prefill processes prompt, then decode generates tokens. KV cache stores prior keys/values: memory scales with layers × sequence length × KV heads × head dimension × bytes and batch/concurrent sequences. Quantization lowers weight/cache precision with quality/latency tradeoffs; batching/continuous batching improves utilization but affects latency/fairness. Speculative decoding uses draft/verify work to accelerate compatible workloads.

## Evaluation, cost and limits

Tokenizer changes alter sequence lengths. Measure prefill/decode separately, tokens/sec, time-to-first-token, p50/p95 latency, throughput, memory, quality and cost at target concurrency/context. Benchmark exact serving stack, hardware, quantization, batching and model revision. Model size, parameter counts and benchmark results depend on architecture/checkpoint. No architecture detail alone establishes safety or factuality.

## References

- [Attention Is All You Need](https://arxiv.org/abs/1706.03762)
- [Grouped-query attention](https://arxiv.org/abs/2305.13245)
- [FlashAttention](https://arxiv.org/abs/2205.14135)
- [Hugging Face cache explanation](https://huggingface.co/docs/transformers/cache_explanation)
