# Model Monitoring

Model monitoring spans input/data quality, prediction behavior, task outcomes, safety/fairness and serving reliability. A shift in input or prediction distribution is a signal, not proof that performance fell. Outcome labels may arrive late or be biased; state when quality is unknown.

## Signals and attribution

Monitor schema, missingness, range, freshness and distribution against appropriate baselines. Track score/output distributions, calibration, confidence/abstention and label-based task metrics. Join outcomes to prediction IDs/time and use mature cohorts; account for delayed/censored labels. Analyze performance by relevant language, customer and protected cohorts with privacy/sample safeguards. Separate seasonal/population mix, upstream change, concept drift, serving skew and label-pipeline failure.

## Alert and response

Choose sustained thresholds based on false alarm/missed harm trade-off and business impact. Telemetry/label pipeline completeness is itself a health signal. Alerts need owner, runbook, impact and action. Model rollback should target known-good artifact/baseline with compatible features. Retraining trigger initiates investigation/validation; promotion still requires data, quality, safety and approval gates.

## Governance

Minimize sensitive monitoring data, protect identity linkage and retention, audit access. Record incidents with impact, versions, affected cohorts, detection/mitigation time and follow-up. Update model documentation when deployment context or known limitations change.

## References

- [Evidently AI monitoring guide](https://docs.evidentlyai.com/)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)
- [Google Rules of ML](https://developers.google.com/machine-learning/guides/rules-of-ml)
- [WhyLabs monitoring concepts](https://docs.whylabs.ai/)
