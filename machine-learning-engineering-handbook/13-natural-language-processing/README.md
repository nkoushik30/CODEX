# NLP from token features to attention

Text normalization, tokenization and vocabulary selection determine what a model can express. Bag-of-words counts ignore order, and TF-IDF weights relatively rare informative terms based on the training corpus. Fit vocabularies only on training. Embeddings map tokens or documents to vectors. Static word embeddings share one vector per token, while contextual representations depend on the input. Sequence models handle order through recurrent state, convolution or positions and attention. Attention uses query and key similarity to weight values. In scaled dot-product attention, divide by the square root of key dimension to control score magnitude. Apply padding and causal masks appropriate to the task. Self-attention often uses time and memory quadratic in sequence length in a straightforward implementation.

A transformer layer combines attention, token-wise feed-forward work, residual connections and normalization. Encoder models support understanding and embeddings, decoder models autoregressive generation, and encoder-decoders sequence-to-sequence transformations. Evaluate using held-out documents or groups, inspect error slices for dialect and domain, and choose task metrics. Overlapping documents or near duplicates across splits can inflate performance.

## Interview and revision

Compare token classification and document classification. State which instances and metrics each evaluation should count.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [PyTorch 2.8 autograd mechanics](https://raw.githubusercontent.com/pytorch/pytorch/v2.8.0/docs/source/notes/autograd.rst)
