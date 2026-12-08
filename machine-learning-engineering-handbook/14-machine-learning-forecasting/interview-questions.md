# Machine Learning Forecasting interview questions and answers

1. **Question:** What is forecast origin?
   **Answer:** Timestamp at which forecast is issued using available information.

2. **Question:** What is direct forecasting?
   **Answer:** Separate model/output for each horizon.

3. **Question:** What is recursive forecasting?
   **Answer:** Feed earlier predictions into later forecast steps.

4. **Question:** What is multi-output forecast?
   **Answer:** Predict several future horizons jointly.

5. **Question:** What is global model?
   **Answer:** Model trained across multiple related time series.

6. **Question:** What is local model?
   **Answer:** Separate model fitted to one series/entity.

7. **Question:** What is leakage in lag feature?
   **Answer:** Feature uses target/future observations unavailable at origin.

8. **Question:** Why use gap/embargo?
   **Answer:** Prevent overlapping target windows or information contamination across split.

9. **Question:** What is future-known covariate?
   **Answer:** Predictor value available at forecast issue time.

10. **Question:** What is pinball loss?
   **Answer:** Quantile regression loss penalizing errors asymmetrically.

11. **Question:** What is prediction interval coverage?
   **Answer:** Fraction of targets inside forecast interval.

12. **Question:** What is conformal prediction?
   **Answer:** Calibration method using held-out residuals for coverage under assumptions.

13. **Question:** What is MASE?
   **Answer:** Error scaled versus naive forecast.

14. **Question:** What is feature freshness?
   **Answer:** Recency/completeness of predictor data relative to forecast origin.

15. **Question:** Why persist forecast origin?
   **Answer:** Identify information cutoff and evaluate/reproduce forecast.

16. **Question:** What is hierarchical reconciliation?
   **Answer:** Adjust predictions to be coherent across aggregate levels.

17. **Question:** How compare entity fairness?
   **Answer:** Report metrics by group and define weighting/quality thresholds.

18. **Question:** What is recursive error compounding?
   **Answer:** Prediction errors feed subsequent steps and can grow with horizon.

19. **Question:** Why baseline?
   **Answer:** Show value beyond seasonal/statistical naive method.

20. **Question:** When can feature be used?
   **Answer:** Only when known or credibly forecasted at inference origin.

21. **Question:** What is model rollback?
   **Answer:** Restore prior model+feature/preprocessing version.

22. **Question:** Why track outcomes late?
   **Answer:** Forecast correctness is measured when target events arrive.

23. **Question:** What is feedback loop?
   **Answer:** Predictions influence actions/data that alter future targets.

24. **Question:** How evaluate model uncertainty?
   **Answer:** Coverage/width and calibration by horizon/regime.

25. **Question:** What does toy lab not establish?
   **Answer:** Forecast accuracy or future-data availability.
