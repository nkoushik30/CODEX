# Mathematics worked answers

These derivations are manual; no new execution results are claimed.

## 1. euclid

48=2·18+12; 18=12+6; 12=2·6, so gcd=6. Substitution gives 6=2·18−30. For −30 use coefficients (1,2). LCM(21,6)=21/3·6=42. gcd(0,0)=0 and LCM with a zero input is zero by contract.

## 2. primes

The interval primes are 11,13,17,19. 360=2^3·3^2·5. Its divisors are 1,2,3,4,5,6,8,9,10,12,15,18,20,24,30,36,40,45,60,72,90,120,180,360. Trial division needs factors only through sqrt(n); the supplied seven-base Miller–Rabin procedure is deterministic for the declared positive signed-long domain, with exact modular products. One is not prime and has empty prime factorization.

## 3. modular

2^10=1024 gives residue 2 modulo 7. Squaring uses powers 2,4,2,4 and the selected exponent bits. 3·5=15=1 mod 7, so inverse is 5. gcd(2,4)=2 means no inverse. Modulus 1 has only residue zero; exponent zero returns 1 reduced modulo the modulus, hence zero when modulus is 1. Fermat inversion additionally requires a prime modulus and nonzero residue.

## 4. totient-crt

phi(36)=36(1−1/2)(1−1/3)=12. For the first CRT pair, gcd(6,9)=3 divides delta=3; write x=2+6t, giving 2t=1 mod 3, hence t=2 and x=14 mod 18. Delta=2 in the contrast is not divisible by 3, so it is inconsistent. The empty system represents all integers, encoded as 0 mod 1.

## 5. combinatorics

P(5,2)=5·4=20; C(5,2)=20/2=10. Pascal rows are [1], [1,1], [1,2,1], [1,3,3,1], [1,4,6,4,1]. Catalan(3)=C(6,3)/4=20/4=5. Empty selections, 0! and Catalan(0) all equal 1. Counts outside a valid selection range are zero. Exact arithmetic is necessary because counts grow quickly.

## 6. inclusion-pigeonhole

Multiples of 2 contribute 5 and of 3 contribute 3; their overlap is floor(10/6)=1, so total=7. Values 8 and 5 share remainder 2 modulo 3. More than m integers force a repeated remainder among m buckets, while at most m integers may or may not collide. Use normalized remainders for negative values. Repeated divisors must be deduplicated before inclusion-exclusion.

## 7. matrix-fibonacci

Q^2=[[2,1],[1,1]], Q^4=[[5,3],[3,2]], and Q^5=[[8,5],[5,3]]. Fast doubling carries (F(k),F(k+1)). Reading binary 1010 updates pairs (0,1)→(1,1)→(1,2)→(5,8)→(55,89). Formulas are F(2k)=a(2b−a), F(2k+1)=a²+b². F(0)=0 and a square matrix to power zero is the identity, reduced modulo m if supplied.

## 8. probability-games

Six of ten unordered two-element subsets have one success, giving 3/5. Nim XOR=3^4^5=2; reduce heap 3 to 1, leaving XOR zero. For removals {1,3}, nimbers 0..5 are 0,1,0,1,0,1. For {1,2}, they are 0,1,2,0,1,2. Terminal states lose in normal play; misère changes the outcome rule and cannot reuse that base condition unchanged.

## 9. geometry

For (0,0),(2,0),(1,1), cross=2, a left turn. Diagonals of a square intersect because each pair of opposite endpoints has opposite orientation. Collinear overlap requires coordinate bounds; disjoint collinear segments fail them. The hull of (0,0),(2,0),(2,2),(0,2),(1,1) contains the four corners in counterclockwise order. The center is popped from the relevant chains. All-collinear input returns only extreme endpoints; a point segment must lie on the other segment to intersect.

[Exercises](EXERCISES.md) · [Chapter](README.md)

## Worked practice adaptations

- **204 Count Primes:** the inclusive sieve receives n−1 because the problem counts primes strictly below n. For n10, primes2,3,5,7give4; n2gives0. Marking starts at p² since earlier multiples already have a smaller prime factor. O(n log log n)time/O(n)storage. [Solution](leetcode-solutions/204/Solution.java).
- **172 Factorial Trailing Zeroes:** count factors of5 by n/5+n/25+…; factors of2are more numerous. n25gives5+1=6; n0gives0. Repeated division avoids power overflow. O(log n)time/O(1)space. [Solution](leetcode-solutions/172/Solution.java).
- **96 Unique Binary Search Trees:** root i splits independent left/right subtrees, C[n]=sum(C[i−1]C[n−i]); Catalan closed form is C(2n,n)/(n+1). n3gives5; n0gives1empty tree. The adapter uses exact binomials then checked int conversion; generic arithmetic bit costs apply. [Solution](leetcode-solutions/96/Solution.java).
- **118 Pascal’s Triangle:** next interior entry is the sum of its two parents, with boundary1. rows3gives[1],[1,1],[1,2,1]; rows0gives[]. Output needs Θ(rows²)entries, BigInteger internally and checked int adaptation. [Solution](leetcode-solutions/118/Solution.java).
- **292 Nim Game:** for one pile allowing1..3removals, multiples of4lose by induction. n4loses and n5wins by removing1; n1wins. This is not a multiheap restricted-move formula. O(1)time/space. [Solution](leetcode-solutions/292/Solution.java).

All traces above are manual; adapters are unexecuted and official metadata/access unverified.
