# Classical Forecasting interview questions and answers

1. **Question:** What is ARIMA?
   **Answer:** Autoregressive integrated moving average model.

2. **Question:** What are p,d,q?
   **Answer:** AR, differencing and MA orders.

3. **Question:** What is SARIMA?
   **Answer:** ARIMA extended with seasonal orders/period.

4. **Question:** What is differencing?
   **Answer:** Subtract lagged values to remove trend/nonstationarity.

5. **Question:** What is over-differencing?
   **Answer:** Differencing more than needed, inducing artificial dependence.

6. **Question:** What is ACF?
   **Answer:** Autocorrelation by lag.

7. **Question:** What is PACF?
   **Answer:** Partial autocorrelation by lag.

8. **Question:** What is SES?
   **Answer:** Simple exponential smoothing for level-only series.

9. **Question:** What is Holt method?
   **Answer:** Exponential smoothing with level and trend.

10. **Question:** What is Holt-Winters?
   **Answer:** Smoothing with level, trend and seasonality.

11. **Question:** Additive versus multiplicative seasonality?
   **Answer:** Constant versus level-proportional seasonal amplitude.

12. **Question:** What is damped trend?
   **Answer:** Trend extrapolation that decays over forecast horizon.

13. **Question:** What is residual?
   **Answer:** Observed minus fitted/forecast value.

14. **Question:** Why residual diagnostics?
   **Answer:** Check unmodeled pattern and invalid assumptions.

15. **Question:** What is exogenous variable?
   **Answer:** External predictor used in forecasting.

16. **Question:** Why future covariate availability?
   **Answer:** Predictor must be known/forecasted at issue time.

17. **Question:** What is rolling-origin backtest?
   **Answer:** Repeated training cutoffs followed by future horizon evaluation.

18. **Question:** What is MASE?
   **Answer:** Error scaled relative to naive benchmark.

19. **Question:** What is Croston method?
   **Answer:** Forecasting approach for intermittent demand magnitude/interval.

20. **Question:** What is hierarchical reconciliation?
   **Answer:** Adjust forecasts to satisfy aggregation coherence.

21. **Question:** Why prediction intervals?
   **Answer:** Represent forecast uncertainty, not only point estimate.

22. **Question:** What is structural break?
   **Answer:** Regime shift changing data-generating process.

23. **Question:** Why seasonal naive?
   **Answer:** Strong simple baseline repeating last observed season.

24. **Question:** What is information criterion?
   **Answer:** Fit/complexity tradeoff metric such as AIC.

25. **Question:** What does toy lab not prove?
   **Answer:** Forecast accuracy or model assumptions.
