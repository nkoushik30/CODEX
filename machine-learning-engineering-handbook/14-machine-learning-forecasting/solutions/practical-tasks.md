# Machine Learning Forecasting practical task solutions

1. **Solution:** Use features available at origin and target strictly future horizon.
2. **Solution:** Compare error propagation, data needs and horizon coupling.
3. **Solution:** Split chronological origins and add gap where target windows overlap.
4. **Solution:** Compare cross-series sharing against heterogeneity/data volume using per-entity backtests.
5. **Solution:** Ensure it is known/planned or forecasted at issue time and version the source.
6. **Solution:** Shift windows and verify timestamp cutoff with unit tests.
7. **Solution:** Evaluate pinball loss and empirical interval coverage by horizon.
8. **Solution:** Apply method preserving aggregate totals and report adjustment.
9. **Solution:** Track feature freshness, residual bias, per-entity error and coverage as labels arrive.
10. **Solution:** Use seasonal/statistical baseline if model artifact/input unavailable.
11. **Solution:** Persist entity, origin, target time, horizon, model/features version.
12. **Solution:** Explain how forecast-triggered decisions can change future observations.
