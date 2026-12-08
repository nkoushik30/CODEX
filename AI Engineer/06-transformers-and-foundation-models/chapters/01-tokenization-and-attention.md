# Tokenization, embeddings and attention

**Priority:** P0 · **Prerequisites:** neural networks, linear algebra and probability. **Goal:** explain how text becomes model input and how self-attention mixes token representations.

## Tokenization

A tokenizer maps text to integer token IDs using a model-specific vocabulary and algorithm. A token may be a whole word, subword, punctuation mark, byte sequence or whitespace marker; it is not reliably equal to a word. Tokenization affects context length, latency, cost and representation of rare words/code/multilingual text. Different models can tokenize the same text differently, so never assume token IDs or counts transfer between models.

Subword schemes such as byte-pair encoding build a vocabulary from frequently merged units; unigram schemes select subword pieces under a probabilistic model. Special tokens mark boundaries, roles, tasks or control flow. Treat special token IDs and template formatting as part of the model contract. Incorrect chat-template use can change behavior even when the natural-language prompt appears identical.

## Embeddings and positions

An embedding table maps each token ID to a learned vector. The vector dimension is the model hidden size. Position information is necessary because attention alone is permutation-equivariant: it does not inherently know sequence order. Models encode positions via learned or fixed embeddings, rotary methods or other schemes. Position approaches affect context extension and behavior; model-specific limits must be checked rather than inferred from a generic transformer description.

## Self-attention

For input representation matrix `X`, learned projections create queries `Q`, keys `K` and values `V`. Scaled dot-product attention computes `softmax(QKᵀ/√dₖ)V`. Query-key similarity determines how much each position uses each value. The scale helps keep dot-product magnitudes manageable as key dimension grows. Multi-head attention applies several projections in parallel and combines the resulting representations.

```mermaid
flowchart LR
  T[Token IDs] --> E[Token embeddings]
  P[Position information] --> E
  E --> Q[Query projection]
  E --> K[Key projection]
  E --> V[Value projection]
  Q --> A[Scaled QK transpose and softmax]
  K --> A
  A --> O[Weighted values]
  V --> O
```

For a sequence length `n`, full self-attention forms an `n×n` score matrix, so compute/memory can grow quadratically with sequence length in standard attention. Flash/memory-efficient implementations reduce materialization and improve IO behavior but do not change the model's semantic context capacity. Long-context designs may use sparse/local patterns or other approximations.

## Causal masks and transformer blocks

Autoregressive language models apply a causal mask so position `i` cannot attend to future position `j>i`. Padding masks prevent attention to padding tokens. Incorrect mask broadcast or polarity can silently produce incorrect predictions. Encoder models may use bidirectional attention; encoder-decoder models combine input encoding and causal decoding. Transformer blocks typically include attention, feed-forward layers, residual connections and normalization; exact order varies by architecture.

During generation, the model predicts a distribution for the next token, samples/chooses one, appends it, and repeats until stop criteria. Key/value caching reuses prior attention projections to avoid recomputing the entire prefix each step, trading memory for latency. Batch size, sequence length, output length, quantization and concurrency affect memory and throughput.

## Practical tasks

1. Tokenize representative English, multilingual, code and whitespace-heavy text; compare counts and explain cost/context differences.
2. For a small tensor, annotate batch/head/sequence/hidden dimensions and derive attention score shape.
3. Visualize a causal mask and verify future positions cannot influence earlier logits.
4. Compare cached vs uncached generation conceptually or in an approved local model; record memory/latency trade-offs.

## Troubleshooting

- **Unexpected context overflow:** count tokens with the exact tokenizer/template and include system/tool/output budget.
- **Model sees wrong roles:** inspect serialized chat template and special token boundaries.
- **Attention shape mismatch:** annotate all axes and mask broadcast dimensions.
- **Future leakage in causal model:** inspect mask orientation and test perturbation of later tokens.
- **Long sequences exhaust memory:** inspect batch, sequence, KV cache, dtype and attention implementation.

## Assessment

1. Why is a token not a word?
2. What do Q, K and V represent computationally?
3. Why scale dot products by key dimension?
4. What shape does full attention's score matrix have?
5. Why add positional information?
6. What does a causal mask prevent?
7. How does KV caching trade memory for speed?
8. Why does a chat template affect model behavior?
9. What does tokenizer-specific context length mean?
10. Why can an attention visualization fail to explain model behavior fully?

## Key notes

- Tokenization is model-specific.
- Special tokens and template are part of the interface.
- Embeddings map IDs to vectors.
- Position information encodes order.
- Attention combines values based on query-key compatibility.
- Multi-head attention uses parallel projections.
- Standard full attention has quadratic sequence score size.
- Causal masks block future-token access.
- Padding mask semantics must match implementation.
- Transformer block order varies by architecture.
- Generation predicts tokens iteratively.
- KV cache saves compute but consumes memory.
- Token count includes prompt/template/output budget.
- Quantization and batch size affect resource use/quality.
- Inspect shapes and masks before performance tuning.

## References and research status

[Attention Is All You Need](https://arxiv.org/abs/1706.03762), [Hugging Face tokenizer docs](https://huggingface.co/docs/transformers/tokenizer_summary), [PyTorch scaled dot-product attention](https://pytorch.org/docs/stable/generated/torch.nn.functional.scaled_dot_product_attention.html). Pages could not be fetched due HTTP tunnel 403; implementation specifics remain unverified.
