# Classical Forecasting

Classical forecasting methods model trend, seasonality, autocorrelation and noise using structured statistical assumptions. Establish naive/seasonal-naive baselines and temporal backtests before choosing ARIMA, exponential smoothing or regression. Fit model only on training history and preserve future horizon semantics.

## Exponential smoothing and decomposition

Simple exponential smoothing handles level; Holt adds trend; Holt-Winters adds seasonal component. Additive seasonality suits roughly constant seasonal amplitude; multiplicative suits amplitude proportional to level and requires positive values. State, trend and season are updated as observations arrive. Damped trend prevents indefinite extrapolation. Choose seasonal period from domain/frequency and validate over multiple cycles.

## ARIMA family

ARIMA(p,d,q) combines autoregressive lags, differencing and moving-average error lags. Seasonal ARIMA adds seasonal terms `(P,D,Q)_s`. Differencing addresses trend/nonstationarity but over-differencing can induce artificial autocorrelation. Identify candidates using domain insight, ACF/PACF diagnostics and information criteria on training only; inspect residual autocorrelation, bias, variance and interval calibration. Regression with ARIMA errors supports exogenous variables, but future exogenous values must be known/forecasted at inference.

## Evaluation and deployment

Use rolling-origin backtesting across horizons, compare against baselines, and report MAE/RMSE/MASE/interval coverage by series and horizon. Avoid random CV and future-derived regressors. Hierarchical/grouped series may require reconciliation so totals are coherent. Intermittent demand may need specialized Croston-like methods or count distributions. Retraining cadence and intervention events should be documented. Residual monitoring catches drift, structural breaks and data pipeline failure.

## References

- [Forecasting: Principles and Practice — ARIMA](https://otexts.com/fpp3/arima.html)
- [Forecasting: Principles and Practice — exponential smoothing](https://otexts.com/fpp3/expsmooth.html)
- [Statsmodels forecasting](https://www.statsmodels.org/stable/forecast.html)
