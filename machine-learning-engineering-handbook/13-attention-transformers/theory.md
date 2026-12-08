# Attention and Transformers

Scaled dot-product attention computes `softmax(QKᵀ / sqrt(d_k)) V`, where queries, keys and values are learned projections. Scaling limits dot-product magnitude and softmax saturation. Masks block padded or future positions. Multi-head attention runs multiple projections and combines them, allowing different relation subspaces. Attention is content-dependent mixing, not automatically an explanation of model reasoning.

## Transformer blocks

An encoder block typically applies multi-head self-attention and feed-forward network with residual connections, normalization and dropout. A decoder adds causal masking and optionally cross-attention to encoder outputs. Positional information is needed because self-attention alone is permutation equivariant; absolute, relative, rotary or other encodings inject order differently. Pre-norm/post-norm and activation choices affect optimization. Causal language models train next-token prediction; encoder models use bidirectional contextualization; encoder-decoder models support conditional generation.

## Complexity and limits

Standard dense self-attention has quadratic sequence-length attention compute/memory (roughly O(n²d) compute and O(n²) attention matrix) plus projections/feed-forward. KV caching reduces repeated autoregressive computation at inference but grows memory with sequence length/layers/heads. Flash/efficient attention improves memory traffic without eliminating all quadratic pair interactions for standard dense attention. Long-context approaches use sparse, linear, recurrent or retrieval mechanisms with changed tradeoffs. Padding wastes compute; batching by length and masks help. Positional scheme/context window and tokenizer are part of model compatibility.

## Training and evaluation

Set causal/padding masks correctly; test no future leakage and padded positions do not affect outputs. Track tokenization, sequence truncation, learning rate, warmup, weight decay, dropout, gradient clipping, mixed precision and checkpoint provenance. Evaluate with task-specific metrics and leakage-safe splits. Attention weights alone are not faithful explanations. Test robustness to sequence length, prompt, domain, position and distribution shift.

## References

- [Attention Is All You Need](https://arxiv.org/abs/1706.03762)
- [PyTorch scaled dot product attention](https://pytorch.org/docs/stable/generated/torch.nn.functional.scaled_dot_product_attention.html)
- [The Illustrated Transformer](https://jalammar.github.io/illustrated-transformer/)
