# Word Embeddings

Word embeddings map discrete tokens to dense vectors. Distributional methods learn from co-occurrence: skip-gram with negative sampling predicts context tokens from a center token; CBOW predicts center from context. GloVe uses global co-occurrence statistics. Static embeddings assign one vector per token and cannot distinguish polysemy without contextual composition. Subword methods can represent rare/morphological forms but tokenizer and corpus choices matter.

## Training and geometry

Define tokenization, vocabulary cutoff, window, dynamic context policy, negative sampling distribution, dimension, subsampling, epochs, optimizer and seed. These choices shape neighborhoods. Cosine similarity compares vector direction but can be biased by anisotropy/frequency. Nearest neighbors are qualitative probes, not proof of semantics. Analogy arithmetic is unstable and can expose social bias. Intrinsic benchmarks may not predict downstream utility; evaluate on task splits and report confidence.

Word2Vec skip-gram objective increases probability of observed context under sigmoid dot products and contrasts sampled negatives. Embedding tables consume roughly `vocabulary_size × dimension × bytes_per_value`, excluding gradients/optimizer state. Training is sensitive to corpus composition, token frequency, leakage and random initialization. Pretrained embeddings require license/provenance and domain fit. OOV policy includes subword, unknown vector or retraining. Do not assume vector similarity implies causal/ethical correctness.

## Evaluation and risks

Check nearest neighbors across frequency bands, intrinsic similarity with caveats, downstream classification/sequence tasks, and bias association with careful interpretation. Compare static embedding baseline to one-hot/TF-IDF and contextual models. Freeze/test split boundaries before vocabulary fitting. Track vocabulary coverage and OOV rate in deployment; version vectors with tokenizer and corpus metadata.

## References

- [Mikolov et al. Word2Vec](https://arxiv.org/abs/1301.3781)
- [GloVe](https://nlp.stanford.edu/projects/glove/)
- [fastText](https://fasttext.cc/)
