# Mathematics cheat sheet

| Task | Rule | Preconditions |
|---|---|---|
| GCD | gcd(a,b)=gcd(b,a mod b) | Normalize signs; define zero behavior |
| LCM | abs((a/gcd)·b) | Return zero before division if either is zero |
| Prime trial | No divisor through sqrt(n) | n≥2; avoid d*d overflow |
| Sieve | Mark multiples starting at p² | Inclusive bound; state memory cap |
| Power | Square base, consume exponent bits | Exponent nonnegative |
| Inverse | Bézout coefficient modulo m | gcd(a,m)=1 and m≥2 |
| Fermat inverse | a^(p−2) mod p | p prime, a not divisible by p |
| Totient | n product(1−1/p) | Distinct prime factors; phi(1)=1 |
| CRT merge | gcd divides residue difference | Result modulus is LCM |
| Choose | C(n,k)=C(n,k−1)(n−k+1)/k | Exact division, valid range |
| Catalan | C(2n,n)/(n+1) | n≥0 |
| Fast Fibonacci | Pair doubling formulas | Nonnegative index |
| Normal Nim | XOR heaps | Unrestricted reductions, last move wins |
| Orientation | Cross(B−A,C−A) | Widen before subtraction |

Arbitrary-precision arithmetic has bit costs. Exponential subset enumeration and output size still matter. [Lessons](README.md)
