# Deep Learning Forecasting interview questions and answers

1. **Question:** What is DeepAR?
   **Answer:** Autoregressive probabilistic forecasting model trained across related series.

2. **Question:** What is N-BEATS?
   **Answer:** Residual fully connected architecture forecasting from backcast/forecast blocks.

3. **Question:** What is TFT?
   **Answer:** Temporal Fusion Transformer architecture for multi-horizon forecasts with mixed covariates.

4. **Question:** What is TCN?
   **Answer:** Temporal convolutional network, often using causal/dilated convolutions.

5. **Question:** What is causal convolution?
   **Answer:** Convolution that uses no future positions.

6. **Question:** What is quantile loss?
   **Answer:** Asymmetric loss estimating conditional quantile.

7. **Question:** What is NLL?
   **Answer:** Negative log likelihood of observed data under predicted distribution.

8. **Question:** Why baseline?
   **Answer:** Neural complexity may not beat seasonal naive/statistical methods.

9. **Question:** What is lookback window?
   **Answer:** Historical context length used for forecast.

10. **Question:** What is forecast horizon?
   **Answer:** Future span predicted from origin.

11. **Question:** Why known future covariate?
   **Answer:** It is valid input only if available when forecast is issued.

12. **Question:** What is train-only normalization?
   **Answer:** Fit scaling parameters on training data, not held-out future.

13. **Question:** What is entity embedding?
   **Answer:** Learned vector representing series/entity identity.

14. **Question:** What is padding mask?
   **Answer:** Excludes synthetic pad positions from attention/loss.

15. **Question:** How compare model fairly?
   **Answer:** Same splits, target, covariates, compute budget and metrics.

16. **Question:** Why multiple seeds?
   **Answer:** Quantify variation from stochastic initialization/training.

17. **Question:** What is interval coverage?
   **Answer:** Share of observed values inside forecast interval.

18. **Question:** Why group metrics?
   **Answer:** Aggregate can hide series-specific failure.

19. **Question:** What is autoregressive forecast?
   **Answer:** Next step conditioned on prior observations/predictions.

20. **Question:** What is recursive error propagation?
   **Answer:** Predicted errors feed subsequent forecast inputs.

21. **Question:** What is accelerator utilization?
   **Answer:** Fraction of compute device active; affects cost/throughput.

22. **Question:** What is fallback baseline?
   **Answer:** Simpler forecast used when primary model unavailable/invalid.

23. **Question:** Can deep model extrapolate trend reliably?
   **Answer:** Not generally; evaluate breaks and consider domain constraints.

24. **Question:** What is forecast origin?
   **Answer:** Timestamp and information cutoff of prediction.

25. **Question:** What does syntax check prove?
   **Answer:** Not architecture runtime, training or predictive quality.
