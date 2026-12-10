# NTT fundamentals and exact modular convolution

## A — Purpose and contract

Convolve integer arrays exactly modulo p=998244353 with primitive root3. Normalize negative int coefficients modulo p. The source caps power-of-two transform size at2^20, within p−1=119·2^23. This is modular convolution, not arbitrary-precision integer reconstruction.

## B — Invariant and correctness

Finite-field roots of order N replace complex roots. Because N divides p−1, root=3^((p−1)/N) exists with exact required order. Butterflies use field addition/multiplication. Inverse roots and N^(p−2) undo the transform because N is nonzero modulo p. The same evaluation/product/interpolation argument as FFT proves exact coefficients in the field; long products of residues fit because(p−1)²<Long.MAX_VALUE.

## C — State diagram

```text
coefficients mod p -> roots in field -> products -> inverse mod p
```

## D — Algorithm steps

Normalize inputs, zero-pad, bit-reverse and apply staged modular butterflies. Invert stage roots for inverse transforms and multiply every output by the modular inverse of N. Multiply transformed coefficients pointwise and trim the inverse result.

## E — Java implementation

[Complete Java implementation](../examples/FourierTransforms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Normal [1,2]*[3,4] gives exactly[3,10,8]. [−1,1]*[1,1] gives[p−1,0,1], representing−1+x². Boundary: empty convolution returns[]; singleton products reduce modulo p. A true integer coefficient p would return0, so one modulus does not recover arbitrary integer results.

## G — Baseline and optimized approaches

Schoolbook modular multiplication costs O(ab). NTT gives exact field arithmetic at O(N log N). Multiple suitable primes plus CRT can reconstruct bounded integer coefficients only when the combined modulus exceeds the proved coefficient range (twice the magnitude bound for signed centered reconstruction). That reconstruction is not included here.

## H — Complexity

O(N log N) modular operations and O(N) memory. Modular exponentiation for stage roots adds O(log p) per stage, negligible relative to large butterfly work but still real. Fixed-modulus residue products safely use long.

## I — Recognition

Exact modular polynomial products, combinatorial generating functions and bounded convolution counts suggest NTT when a suitable root-of-unity modulus is available.

## J — Mistakes and failures

Do not use an arbitrary modulus/root pair, allow transform length beyond available root order, forget negative normalization, or interpret residues as unbounded integer coefficients. CRT needs explicit coefficient bounds and enough primes.

## K — Practice

Original modular polynomial and wraparound exercises below; compare FFT’s rounding with NTT’s modular wrap. Not Started.

## L — Worked reasoning

Finite-field roots of order N replace complex roots. Because N divides p−1, root=3^((p−1)/N) exists with exact required order. Butterflies use field addition/multiplication. Inverse roots and N^(p−2) undo the transform because N is nonzero modulo p. The same evaluation/product/interpolation argument as FFT proves exact coefficients in the field; long products of residues fit because(p−1)²<Long.MAX_VALUE.

Normal [1,2]*[3,4] gives exactly[3,10,8]. [−1,1]*[1,1] gives[p−1,0,1], representing−1+x². 

## M — Exercises

14. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#14-ntt).

## N — Interview checks

Why must N divide p−1? The nonzero field elements form a group of size p−1, and a root of exact order N must belong to it. Why is division by N legal? N is nonzero modulo the prime and therefore invertible.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../13-fft/README.md) · [Next lesson](../../25-interview-preparation/01-pattern-recognition/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
