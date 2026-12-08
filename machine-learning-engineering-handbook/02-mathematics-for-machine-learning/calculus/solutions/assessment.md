# Calculus assessment key

1. Limit of difference quotients, equivalently slope of best local linear approximation when differentiable.
2. 6.
3. Derivative in one coordinate while other coordinates are fixed.
4. Vector of partial derivatives; shape n (or 1×n by row convention).
5. ∇f(x)·v, with unit v for change per unit distance.
6. Output-coordinate derivatives against input coordinates.
7. Second derivatives/local curvature.
8. Multiply/combine derivatives of outer and inner maps.
9. Efficient reverse traversal accumulating derivatives from outputs to inputs.
10. It computes derivatives; an optimizer applies parameter updates.
11. A generalized slope for a nonsmooth function under suitable conditions.
12. (f(x+h)-f(x-h))/(2h).
13. Finite-step approximation error versus floating-point subtraction/rounding error.
14. w−t.
15. θ←θ−η∇L(θ).
16. Oscillation, overshoot, unstable growth or divergence.
17. It introduces sampling noise; size and composition affect variance.
18. A function lies below chords between its points; a local minimum is global under standard convex optimization assumptions.
19. Unequal scales can worsen conditioning and make a single step size inefficient.
20. Derivative magnitudes become very small along paths.
21. Different curvature eigen-scales challenge one isotropic learning rate.
22. Analytic/autodiff against finite differences on small deterministic smooth inputs.
23. Larger h adds truncation error; smaller h increases cancellation sensitivity.
24. Train fits parameters; validation selects/tunes; test is held for final unbiased evaluation.
25. Check `isfinite` on loss, gradients and parameters; monitor overflow/NaN counters.
26. A stochastic batch or non-monotone optimizer can increase one observed step; inspect repeated controlled evidence.
27. Variation of stochastic gradients across samples/batches; estimate coordinate variance on fixed sampled batches.
28. Storing/recomputing intermediates and traversing supported operations costs memory and compute.
29. Its declared helper results, errors and convergence on a small convex target.
30. Reproducible tests plus numerical checks; model claims additionally require data, training protocol, held-out evaluation and resource evidence. The fixture itself is not model evidence.
