# Deep Learning Forecasting assessment answer key

1. **Expected answer:** Autoregressive probabilistic forecasting model trained across related series.
2. **Expected answer:** Residual fully connected architecture forecasting from backcast/forecast blocks.
3. **Expected answer:** Temporal Fusion Transformer architecture for multi-horizon forecasts with mixed covariates.
4. **Expected answer:** Temporal convolutional network, often using causal/dilated convolutions.
5. **Expected answer:** Convolution that uses no future positions.
6. **Expected answer:** Asymmetric loss estimating conditional quantile.
7. **Expected answer:** Negative log likelihood of observed data under predicted distribution.
8. **Expected answer:** Neural complexity may not beat seasonal naive/statistical methods.
9. **Expected answer:** Historical context length used for forecast.
10. **Expected answer:** Future span predicted from origin.
11. **Expected answer:** It is valid input only if available when forecast is issued.
12. **Expected answer:** Fit scaling parameters on training data, not held-out future.
13. **Expected answer:** Learned vector representing series/entity identity.
14. **Expected answer:** Excludes synthetic pad positions from attention/loss.
15. **Expected answer:** Same splits, target, covariates, compute budget and metrics.
16. **Expected answer:** Quantify variation from stochastic initialization/training.
17. **Expected answer:** Share of observed values inside forecast interval.
18. **Expected answer:** Aggregate can hide series-specific failure.
19. **Expected answer:** Next step conditioned on prior observations/predictions.
20. **Expected answer:** Predicted errors feed subsequent forecast inputs.
21. **Expected answer:** Fraction of compute device active; affects cost/throughput.
22. **Expected answer:** Simpler forecast used when primary model unavailable/invalid.
23. **Expected answer:** Not generally; evaluate breaks and consider domain constraints.
24. **Expected answer:** Timestamp and information cutoff of prediction.
25. **Expected answer:** Not architecture runtime, training or predictive quality.
26. **Expected answer:** Create origin windows with train-only normalization, mask and future-known covariate boundary.
27. **Expected answer:** Compare direct, autoregressive distribution and quantile multi-horizon objectives.
28. **Expected answer:** Use identical split/compute budget and horizon metrics.
29. **Expected answer:** Pad/mask or bucket and ensure loss excludes padding.
30. **Expected answer:** Choose quantile/NLL aligned to interval and decision requirements.
