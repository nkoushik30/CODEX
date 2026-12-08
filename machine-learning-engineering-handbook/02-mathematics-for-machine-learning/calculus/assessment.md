# Calculus assessment

Answer before reading the [key](solutions/assessment.md).

1. Define the derivative as a limit or local approximation.
2. Differentiate x² at x=3.
3. Define a partial derivative.
4. Define the gradient and its shape for a scalar of n parameters.
5. Give a directional derivative formula.
6. What does a Jacobian contain?
7. What does a Hessian describe?
8. State the chain rule for a composition.
9. Define reverse-mode automatic differentiation.
10. Why is backpropagation not itself an optimizer?
11. What is a subgradient?
12. Write the central finite-difference formula.
13. Contrast truncation and cancellation error.
14. Compute ∇L for L=½Σ(wᵢ−tᵢ)².
15. Write one gradient-descent update.
16. What may happen when the learning rate is too high?
17. How does mini-batch sampling affect a gradient estimate?
18. Define convexity and one optimization consequence.
19. Why can feature scale affect convergence?
20. What does a vanishing gradient mean?
21. How does Hessian conditioning influence isotropic updates?
22. What should a numerical gradient check compare?
23. Why sweep finite-difference step size?
24. Distinguish training, validation and test roles.
25. Name two ways to detect non-finite training values.
26. Why can one loss increase without proving a bug?
27. What is stochastic gradient variance and how could you measure it?
28. Give one chain-rule source of computational cost in reverse mode.
29. What does the included quadratic fixture validate?
30. What evidence is required to validate this design?

## Completion check

Run the unit tests. Explain why analytic/numerical gradient agreement is local mathematical evidence and propose separate training and generalization evaluations.
