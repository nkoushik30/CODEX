# Sequence Modeling

Sequence models predict or label ordered observations where state and context matter. Define sequence boundaries, time order, padding, missingness, target alignment and leakage policy before training. Split by subject/session/document and often by time when predicting future outcomes.

## Classical and neural models

Hidden Markov Models represent latent states with transition/emission probabilities and support filtering, decoding (Viterbi) and sequence likelihood (forward algorithm). Conditional Random Fields predict structured label sequences with transition dependencies and feature scores. RNNs update hidden state sequentially; vanishing/exploding gradients limit long dependencies. LSTM and GRU gates improve gradient/state retention but sequential computation constrains throughput. Teacher forcing trains with true previous tokens and can create exposure bias at generation. Bidirectional models use future context and cannot serve strict causal prediction without redesign.

## Training and evaluation

Sequence padding requires masks so padded positions do not contribute to loss/attention. Truncation/chunking changes dependency horizon. Packed sequences can avoid padded compute where framework supports. Teacher-forced token accuracy differs from autoregressive generation quality; report perplexity, exact match, task-specific sequence metrics and calibration as appropriate. For tagging, evaluate span-level precision/recall/F1 and boundary errors. For forecasting, use rolling-origin backtests and ensure features are available at prediction time. Track length distribution, OOV, missing values, drift and latency.

## Data and deployment

Prevent future leakage in window generation and normalization; fit transforms on train only. Preserve entity/time group splits. Streaming inference needs state reset boundaries, ordering, duplicate/out-of-order handling and late data policy. Batch inference must maintain masks and restore original order. Version tokenizer/feature schema/state format with model. Long sequences increase memory/latency; use truncation, chunking, caching or efficient attention based on measured tradeoffs.

## References

- [PyTorch sequence models](https://pytorch.org/tutorials/beginner/nlp/sequence_models_tutorial.html)
- [HMM tutorial](https://web.stanford.edu/~jurafsky/slp3/)
- [CRF paper](https://repository.upenn.edu/cis_papers/159/)
