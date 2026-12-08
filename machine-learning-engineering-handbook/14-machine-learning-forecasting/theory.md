# Machine Learning Forecasting

Machine learning forecasting uses supervised features or learned sequence models to predict future values. Construct each training example from a forecast origin: features only include values known then, target spans the future horizon. Random row split leaks overlapping windows; split by time and, for multi-entity data, entity/group as the generalization goal requires.

## Feature and model strategies

Lag, rolling, calendar, holiday, price, promotion, weather and static entity features may improve prediction when available at forecast time. Shift rolling features; fit imputation/scaling/encoding on training history. Direct strategy trains one model per horizon; recursive strategy feeds predictions as later lags; multi-output predicts horizons jointly. Recursive errors compound; direct models need more data/parameters; multi-output shares horizon structure. Global models train across series with entity embeddings/static features; local models fit per series; hybrid approaches cluster/partial-pool. Tree boosters handle tabular lag features; neural temporal models can represent shared nonlinear patterns but require careful backtesting and compute.

## Validation and uncertainty

Use rolling-origin backtests with horizon, retrain cadence, gap/embargo where needed and future covariate availability matching production. Compare seasonal-naive/statistical baselines. Report MAE/RMSE/MASE, weighted business metric, quantile/prediction interval coverage and error by series/horizon. Select model/threshold using validation only. Quantile losses estimate conditional quantiles; conformal methods need exchangeability/coverage caveats under drift. Hierarchical forecast reconciliation preserves totals.

## Deployment

Forecast store must record entity, origin, horizon, target timestamp, model and feature version. Backfill inputs with event-time cutoffs; prevent target leakage in late data. Monitor feature freshness, missingness, drift, bias, coverage and forecast error when outcomes arrive. Define retraining trigger, rollback and fallback baseline. Forecast decisions can affect future observations; account for feedback loops and scenario planning.

## References

- [Forecasting: Principles and Practice — dynamic regression](https://otexts.com/fpp3/dynamic.html)
- [scikit-learn lagged features example](https://scikit-learn.org/stable/auto_examples/applications/plot_time_series_lagged_features.html)
- [MAPIE forecasting](https://mapie.readthedocs.io/en/stable/examples_regression/2-advanced-analysis/plot_timeseries.html)
