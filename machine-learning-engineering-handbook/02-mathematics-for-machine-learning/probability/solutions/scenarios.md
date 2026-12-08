# Probability scenario responses

## PROB-01
Use Bayes' rule with deployment prevalence and false-positive rate; compare false-alert and missed-event costs to select a threshold. Report uncertainty and prevalence drift. Sensitivity alone is insufficient.

## PROB-02
Repeated observations share subject-level factors. Split validation by person and model the hierarchy/correlation or aggregate appropriately. Multiplication assumes conditional independence under the specified model.

## PROB-03
Keep a calibration set separate from final test data, fit a method such as isotonic or sigmoid calibration on validation predictions, then evaluate reliability with confidence intervals and subgroup checks. Avoid repeatedly tuning on the final test.

## PROB-04
Sum log probabilities instead of multiplying, handle log(0) as negative infinity with a defined smoothing/model policy, and use stable log-sum-exp for normalization.

## PROB-05
If only prior prevalence changes and class-conditional distributions remain stable, posterior probabilities shift via the new prior. If conditionals shift too, prior adjustment is inadequate. Gather labeled representative samples and monitor both calibration and covariate/label behavior.
