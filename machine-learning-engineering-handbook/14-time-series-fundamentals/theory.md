# Time Series Fundamentals

A time series is ordered observations indexed by time. Define frequency, timezone, timestamp meaning, duplicate/late/missing observations, aggregation and forecast horizon. Splits must preserve temporal order; random shuffle usually leaks future distribution into past evaluation.

## Components and diagnostics

Trend is long-term level change; seasonality repeats at known periods; cycles vary in duration; residuals capture remaining variation/noise. Decomposition can be additive (`y = trend + season + residual`) or multiplicative (`y = trend × season × residual`) depending scale interaction. Inspect plots, rolling statistics, autocorrelation (ACF), partial autocorrelation (PACF), seasonal lags, outliers and missingness. Stationarity concerns distributional properties over time; differencing/detrending can help some classical methods but may remove useful signal. Unit-root tests have assumptions and should not be treated as proof.

## Features and evaluation

Calendar, lag and rolling features must be computed only from information available at prediction timestamp. Rolling windows should shift to avoid including target. Use expanding or rolling-origin validation with horizon matching deployment. Baselines include naive last value and seasonal naive. Metrics MAE, RMSE, MAPE and sMAPE have distinct behavior: MAPE undefined/unstable near zero; RMSE penalizes large errors more; scale-dependent metrics need comparison context. Report horizon, series segments, prediction intervals/coverage and aggregation weighting.

## Data and deployment

Handle irregular sampling/resampling explicitly and distinguish missing observation from true zero. Prevent leakage in imputation, scaling, decomposition and feature selection. Forecasts need cutoff, model version, frequency, horizon, retraining cadence, backfill policy and monitoring. Track residual bias, drift, missing input, interval coverage and errors by horizon/segment. Forecast error does not account for intervention/structural breaks automatically.

## References

- [Forecasting: Principles and Practice](https://otexts.com/fpp3/)
- [Statsmodels time series](https://www.statsmodels.org/stable/tsa.html)
- [scikit-learn TimeSeriesSplit](https://scikit-learn.org/stable/modules/generated/sklearn.model_selection.TimeSeriesSplit.html)
