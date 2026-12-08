# Linear algebra scenario solutions

## LA-01
Reject the seven-feature input before scoring. Compare ordered feature names and model metadata, not width alone.

## LA-02
Linearly dependent columns reduce rank. SVD or rank-revealing factorization can expose redundant directions. Predictive utility also depends on labels, regularization, noise and validation split.

## LA-03
Explicit inverse can amplify numerical error. Use a suitable QR or SVD least-squares solve, inspect condition estimates and compare residuals on a stable synthetic fixture and held-out data.

## LA-04
For nonzero u, projection of x onto u is ((x·u)/(u·u))u. The residual x−proj has dot product zero with u up to rounding.

## LA-05
For row batches X shape (32,10), weights W shape (10,4), bias b shape (4), compute XW+b to get (32,4). Assert dimensions and verify one row by explicit dot products.
