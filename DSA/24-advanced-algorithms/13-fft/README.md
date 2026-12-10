# FFT fundamentals and approximate convolution

## A — Purpose and contract

Convolve finite real coefficient arrays using an iterative radix-two complex FFT. Output is approximate double arithmetic. Empty input gives empty convolution. Transform size is the next power of two≥a.length+b.length−1, capped at2^20. Finite inputs can still overflow intermediates; visible nonfinite results reject, but finite output alone is no accuracy guarantee.

## B — Invariant and correctness

Evaluate polynomials at N roots of unity. Splitting even and odd coefficients gives A(w)=E(w²)+wO(w²) and A(−w)=E(w²)−wO(w²), the butterfly. The forward transform computes those evaluations; pointwise multiplication evaluates the product. The inverse transform uses opposite-sign roots and divides by N to recover coefficients. Padding prevents high-degree coefficients wrapping modulo x^N−1. Floating rounding perturbs every arithmetic step.

## C — State diagram

```text
coefficients -> complex evaluations -> products -> inverse / N
```

## D — Algorithm steps

Bit-reverse indices, then combine length2,4,…,N blocks using twiddle factors. Transform both padded polynomials, multiply complex evaluations, inverse-transform and trim to the true output length. Do not round to integers without a separately justified error bound.

## E — Java implementation

[Complete Java implementation](../examples/FourierTransforms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Normal [1,2]*[3,4] represents(1+2x)(3+4x)=3+10x+8x², so output approximates[3,10,8]. [1,−1]*[1,1] approximates[1,0,−1]. Boundary: empty input returns[]; singleton[2]*[3] gives approximately[6] with N1. Without padding, a degree2 product at N2 would wrap its x² coefficient into the constant term.

## G — Baseline and optimized approaches

Schoolbook convolution uses O(ab) exact or approximate operations. FFT is faster for large dense polynomials but has constants and numeric error. Sparse multiplication or NTT may be better for sparse/exact modular tasks.

## H — Complexity

O(N log N) floating operations and O(N) memory across four real/imaginary arrays. Iterative transforms use O(1) additional stack. Error depends on coefficient magnitudes, N and implementation rounding; no universal exact-integer range is asserted.

## I — Recognition

Dense polynomial products, correlation and all-pair sum frequencies can become convolution after careful index mapping. Coefficient recovery and numeric bounds remain part of the problem.

## J — Mistakes and failures

Do not omit inverse division, mix sign conventions inconsistently, pad only to max input length, or promise exact integer coefficients because a few examples round cleanly. Finite input is not a proof of finite/accurate intermediates.

## K — Practice

Original polynomial and circular-aliasing exercises below. No floating FFT is substituted for an exact modular requirement. Not Started.

## L — Worked reasoning

Evaluate polynomials at N roots of unity. Splitting even and odd coefficients gives A(w)=E(w²)+wO(w²) and A(−w)=E(w²)−wO(w²), the butterfly. The forward transform computes those evaluations; pointwise multiplication evaluates the product. The inverse transform uses opposite-sign roots and divides by N to recover coefficients. Padding prevents high-degree coefficients wrapping modulo x^N−1. Floating rounding perturbs every arithmetic step.

Normal [1,2]*[3,4] represents(1+2x)(3+4x)=3+10x+8x², so output approximates[3,10,8]. [1,−1]*[1,1] approximates[1,0,−1]. 

## M — Exercises

13. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#13-fft).

## N — Interview checks

Why is padding required? N-point transforms represent cyclic convolution modulo x^N−1. Choosing N above the product degree makes cyclic and ordinary coefficients coincide. Why use inverse roots? Root orthogonality cancels all unequal frequency contributions.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../12-geometry/README.md) · [Next lesson](../14-ntt/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
