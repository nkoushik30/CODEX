# EDA scenario responses

## EDA-01
Segment missing rate by source/time/version, determine upstream change and feature availability. Alert on schema/data-quality SLI; fallback/retrain only with validation.

## EDA-02
Measure entity overlap and performance shift; group split users so no identity crosses partitions. Refit transformations within folds.

## EDA-03
Retain rare but operationally costly cases or use robust/weighted objective justified by domain; report sensitivity and tail metric, not only aggregate score.

## EDA-04
Enforce point-in-time joins using event/availability timestamp and cutoff; remove leakage feature and rerun temporal validation.

## EDA-05
Show group n, interval and multiple-comparison context; collect more data or replicate, avoid dismissing or declaring bias from unstable point estimate.
