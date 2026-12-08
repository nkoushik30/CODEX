# Python feature pipeline scenario solutions

Compare with the [scenarios](../scenarios.md).

## FEATURE-OO-01 · Adopt a feature pipeline

Create the same order of Scale.halve(2) and ClampUnit in both paths. With feature rows (4,−1) and (−4,1) labeled 1/0 during training, the midpoint on feature one is zero after applying the pipeline. Held-out rows (2,0) and (−2,0) yield predicted labels 1 and 0. Verify transforms before classifying and record fixture performance separately from any real estimate.

## FEATURE-OO-02 · Reduce redundant transforms

Adjacent unit clamps on already finite feature values are idempotent. Clamp, scale, clamp can return different values from scale then clamp, such as first coordinate 0.5 instead of 1 for row (4,−1). Remove the premature stage when desired config dictates. Count two stage calls and verify train/serve ordering.

## FEATURE-OO-03 · Reproduce a deployment-only mixin bug

Inspect __mro__, which follows declared base order and C3's hierarchy rules. Rewrite every participant to use compatible signatures and cooperative super, or replace routing of schema/audit actions with an explicit ordered tuple. Build a complete diamond test and a recorded tail assertion.

## FEATURE-OO-04 · Prevent train input mutation

Frozen dataclass protects ordinary field assignment, not mutable member contents. Build FeatureRow with a tuple carrying scalar floats and validate exact allowed data. Compare independent stage outputs and the unchanged original, and reject boolean or list payloads at ingestion.

## FEATURE-OO-05 · Introduce a staged transform upgrade

Bind schema version and ordered stage config to each model artifact. Reject incompatible width during training and serving, retain stable old artifacts, and compare only evaluations made on a declared common cohort with matching label semantics. Verify the rejected transform triggers a contract error on a fixed row and leaves the old version selectable.
