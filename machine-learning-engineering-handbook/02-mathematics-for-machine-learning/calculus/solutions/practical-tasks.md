# Calculus practical task answers

1. f'(x)=6x−2, so f'(2)=10.
2. ∇L=w−t=(-2,-6).
3. The centered quotient for x² equals 2x exactly in real arithmetic; floating point produces small error dependent on h.
4. Large h approximates a wide secant (truncation); very small h subtracts nearly equal rounded values (cancellation).
5. ∇f·v=(2,-1)·(0,1)=-1.
6. Two outputs by two inputs gives a 2×2 Jacobian under output-rows convention; state the convention.
7. The Hessian is identity; curvature is positive in every direction.
8. Gradient at (1,-2) relative to (3,4) is (-2,-6), yielding (1.2,-1.4).
9. The loss declines geometrically because the gradient is exact and the quadratic has positive curvature; this says nothing about general models.
10. For this unit-curvature quadratic, rate 2 oscillates without contraction and rates above 2 diverge; verify by iterating the scalar recurrence.
11. Multiply the local derivative at each node along the path; in vector form use Jacobian products with consistent orientation.
12. Compare analytic/autodiff gradient to central differences on tiny deterministic inputs with scale-aware tolerance. It checks derivatives locally, not generalization, data quality or convergence.
