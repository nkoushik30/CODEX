# Phase 8 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Use `prediction=X@w`, `residual=prediction−y`, `grad=2*X.T@residual/n` and update `w -= rate*grad`. Include intercept explicitly or center data. Compare predictions under a documented tolerance. Large feature norm increases curvature and makes the same step unstable. Fit scaling on training data and keep the held-out transform fixed.
