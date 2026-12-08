# Optimization interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is an objective? | Scalar criterion to minimize/maximize. | Forgetting regularization terms. | Data loss? |
| 2 | State gradient-descent update. | θ←θ−η∇L. | Sign error. | Step units? |
| 3 | What is SGD? | Gradient estimate from sampled example/batch. | Claiming exact full gradient. | Variance? |
| 4 | Mini-batch tradeoff? | Compute efficiency versus gradient noise. | Assuming larger always better. | Memory? |
| 5 | What does learning rate control? | Update scale. | Treating as optimizer-independent guarantee. | Divergence? |
| 6 | What is momentum? | Accumulated update direction/gradient history. | Forgetting state. | β role? |
| 7 | What does Adam track? | First/second moment estimates with bias correction. | Claiming universal superiority. | Epsilon? |
| 8 | Adam vs AdamW? | AdamW decouples weight decay from adaptive gradient update. | Equating all implementations. | Verify version? |
| 9 | What is weight decay? | Parameter shrinkage/regularization mechanism. | Confusing semantics across optimizers. | L2? |
| 10 | What is conditioning? | Sensitivity/curvature scale imbalance affecting updates. | Diagnosing only from loss curve. | Feature scaling? |
| 11 | Why warm up learning rate? | Stabilize early optimization under chosen schedules. | Applying without evidence. | Schedule state? |
| 12 | What is early stopping? | Stop/select checkpoint by validation criterion. | Monitoring test repeatedly. | Restore which? |
| 13 | Why monitor gradient norm? | Detect vanishing/exploding/nonfinite behavior. | Using as sole quality metric. | Update ratio? |
| 14 | What is gradient clipping? | Bound gradient norm/value before update. | Fixing root cause automatically. | Track frequency? |
| 15 | Convex optimization guarantee? | Conditions can ensure global optimum with suitable algorithms/rates. | Applying to neural nets universally. | Assumptions? |
| 16 | What is projection? | Map update back into feasible set. | Ignoring constraint geometry. | Example? |
| 17 | Why optimize validation separately? | Model selection for generalization, not gradient updates. | Gradient training on validation. | Test? |
| 18 | Why checkpoint optimizer state? | Adaptive/momentum updates depend on history. | Saving weights only. | RNG too? |
| 19 | Why compare compute budget? | Step counts hide different cost/throughput. | Comparing only epochs. | Hardware? |
| 20 | What can nonfinite loss signal? | Overflow, invalid data, unstable update or bug. | Replacing NaN silently. | Diagnostics? |
| 21 | What is stochastic gradient noise? | Difference between sampled and full gradient. | Calling it only error. | Batch size? |
| 22 | Why multiple seeds? | Reveal run variability. | Reporting best run only. | Summary? |
| 23 | What is optimizer state? | Moments, step counters and schedule-related values. | Omit in resume. | Exact resume? |
| 24 | Does training loss determine calibration? | No; objective and post-hoc/validation calibration differ. | Assuming confidence accurate. | Assess? |
| 25 | What does the local fixture prove? | Update rules on one quadratic. | Generalizing to deep model. | What evidence next? |
