# Optimization assessment key

1. Scalar criterion as function of parameters/data.
2. θₜ₊₁=θₜ−ηₜ∇L(θₜ).
3. Full batch uses all examples; stochastic uses a sample estimate.
4. Smaller batches use less per update but have noisier estimates generally.
5. Overshoot/oscillation/divergence may result.
6. Slow progress.
7. Running gradient/update history used in next step.
8. First and second gradient moments.
9. AdamW applies decay separately rather than embedding it in adaptive gradient moments.
10. Unequal scales worsen conditioning and step-size behavior.
11. Imbalanced sensitivity/curvature across parameter directions.
12. Limit gradient magnitude; does not repair wrong objective/data or guarantee stability.
13. Reveal instability, vanishing/exploding scale and update behavior.
14. Select/stop using validation metric under a defined rule.
15. Future updates depend on optimizer history, step schedule and random sample order.
16. Rule changing step size by training progress/criteria.
17. λw.
18. Could be overfit or distribution mismatch; not proof of either alone.
19. Steps/epochs can have different compute and hardware cost.
20. Stop or safely skip, record diagnostics and mark run; don't silently mask.
21. Quantify run-to-run variability.
22. Deep objectives are generally non-convex and assumptions differ.
23. Project candidate parameter onto feasible set.
24. Library/framework version, defaults and relevant optimizer config.
25. Repeated adaptation contaminates final independent evaluation.
26. Fit to training objective/data, not deployment generalization alone.
27. Gradient descent and momentum behavior/invalid args on one known quadratic.
28. Stochastic sampling, networks, regularization, constraints, accelerator and generalization.
29. Representative leak-free held-out test across seeds/time/groups with uncertainty and relevant metrics.
30. Reproducible optimizer checks plus full training protocol/data/model/compute and held-out evidence. Toy quadratic does not validate a deployed model.
