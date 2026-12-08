# Optimization assessment

1. Define objective and parameters.
2. Write gradient-descent update.
3. Contrast full batch and stochastic gradient.
4. Explain mini-batch variance/compute tradeoff.
5. What happens with an excessively high rate?
6. What happens with a very low rate?
7. Define momentum and its state.
8. What moments does Adam estimate?
9. Contrast Adam and decoupled weight decay.
10. Why feature scaling can affect convergence?
11. Define conditioning informally.
12. What is gradient clipping and what does it not solve?
13. Why monitor gradient/update norms?
14. What is early stopping and what data informs it?
15. Why preserve optimizer and RNG state for resumption?
16. What is a learning-rate schedule?
17. Define L2 penalty gradient under λ||w||²/2.
18. What does validation worsening imply and not imply?
19. Why compare optimizer results at equal compute budget?
20. What is a nonfinite gradient response?
21. Why use multiple seeds?
22. Why is convex convergence not a deep-net guarantee?
23. What is a constrained optimization projection?
24. How should optimizer versions be recorded?
25. Why not select repeatedly using the test set?
26. What does training loss measure?
27. What does the local quadratic lab validate?
28. Name two omitted training complexities.
29. What evidence would show model generalization?
30. What evidence is required to validate this design?

## Completion check
Run the optimizer unit tests and propose a repeated-seed held-out evaluation at fixed compute with checkpoint-state verification.
