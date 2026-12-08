# Deep Learning Forecasting

Deep learning forecasting learns temporal representations across windows/series using neural networks. It is most useful when sufficient historical data, shared patterns, nonlinear covariates or probabilistic multi-horizon outputs justify greater compute and complexity. Always compare seasonal-naive, statistical and gradient-boosted baselines.

## Architectures

LSTM/GRU process sequence state recurrently. Temporal convolutional networks use causal/dilated convolutions. N-BEATS uses fully connected residual/backcast-forecast blocks; interpretable variants separate trend/seasonality bases. DeepAR models probabilistic autoregressive forecasts across related series. Temporal Fusion Transformer combines static/known/observed covariates, recurrent local processing and attention; architecture names/implementation details vary. Patch-based Transformers reduce token length by grouping time steps. Inputs include past target, past covariates, known future covariates, static features, missingness and masks.

## Training and evaluation

Construct windows by forecast origin, group/time split, and normalize using train-only statistics. Prevent future target/feature leakage. Choose direct multi-horizon output, autoregressive distribution or quantile loss. Loss includes MSE/MAE/Huber, quantile pinball or distribution NLL; objective aligns with downstream decision. Handle variable series length, padding, missing values, intermittent targets and entity embeddings. Tune with rolling backtests and early stopping on validation. Use fixed compute budget for fair model comparisons, multiple seeds when stochastic variance matters and group-aware uncertainty intervals.

## Deployment and costs

Batch inference across entities can improve accelerator utilization but raises latency/memory; online inference needs state/caching and freshness guarantees. Record lookback, horizon, scaler, covariate cutoff and model version. Track GPU/CPU cost, memory, throughput, p95 latency, drift, missingness, per-entity error and interval coverage. Neural forecasts can fail on distribution shift and extrapolate poorly. Use fallback baseline and human/business override.

## References

- [DeepAR paper](https://arxiv.org/abs/1704.04110)
- [N-BEATS paper](https://arxiv.org/abs/1905.10437)
- [Temporal Fusion Transformers paper](https://arxiv.org/abs/1912.09363)
