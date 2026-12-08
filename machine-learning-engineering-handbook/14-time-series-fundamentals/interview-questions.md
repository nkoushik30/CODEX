# Time Series Fundamentals interview questions and answers

1. **Question:** What is trend?
   **Answer:** Longer-term systematic level/direction change.

2. **Question:** What is seasonality?
   **Answer:** Pattern recurring at regular calendar/time interval.

3. **Question:** What is cycle?
   **Answer:** Repeated variation without fixed regular period.

4. **Question:** What is residual?
   **Answer:** Variation remaining after modeled components.

5. **Question:** What is stationarity?
   **Answer:** Stable distributional properties over time under definition.

6. **Question:** What is differencing?
   **Answer:** Subtracting prior/seasonal observations to reduce trend/seasonality.

7. **Question:** What is ACF?
   **Answer:** Autocorrelation across lags.

8. **Question:** What is PACF?
   **Answer:** Correlation at lag conditional on shorter lags.

9. **Question:** What is seasonal naive?
   **Answer:** Forecast repeats value from previous seasonal period.

10. **Question:** What is rolling-origin evaluation?
   **Answer:** Repeated temporal cutoffs forecasting future windows.

11. **Question:** Why random split leaks?
   **Answer:** Training can include future observations relative to test.

12. **Question:** What is MAE?
   **Answer:** Mean absolute error.

13. **Question:** What is RMSE?
   **Answer:** Square root of mean squared error; emphasizes large errors.

14. **Question:** Why MAPE unstable?
   **Answer:** Divides by actual value, undefined/large near zero.

15. **Question:** What is MASE?
   **Answer:** Error scaled against naive forecast baseline.

16. **Question:** What is leakage in rolling mean?
   **Answer:** Target/future value included in feature window.

17. **Question:** What is forecast horizon?
   **Answer:** How far ahead a forecast is issued.

18. **Question:** What is time zone handling?
   **Answer:** Consistent mapping of timestamps to source/business clock and DST policy.

19. **Question:** What is prediction interval coverage?
   **Answer:** Fraction of actuals falling within forecast interval.

20. **Question:** What is structural break?
   **Answer:** Change in data-generating process/regime.

21. **Question:** Why distinguish missing from zero?
   **Answer:** They carry different measurement and business meanings.

22. **Question:** What is resampling?
   **Answer:** Aggregate/interpolate observations to regular time frequency.

23. **Question:** What should forecast contract specify?
   **Answer:** Cutoff, frequency, horizon, timezone, version and update policy.

24. **Question:** What is backtesting?
   **Answer:** Historical simulation of forecast procedure across cutoffs.

25. **Question:** What does lab not establish?
   **Answer:** Forecast model quality or statistical stationarity.
