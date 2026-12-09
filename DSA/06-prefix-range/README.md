# Chapter 06 — Prefix Sums and Range Techniques

Define prefix `P[0]=0` and `P[i+1]=P[i]+a[i]`; then half-open `[l,r)` sums are `P[r]-P[l]`. Build O(n), answer each static range query O(1), and store O(n). Use `long` if the maximum absolute sum may exceed int range. The implementation validates its boundary contract.

Prefix hashing counts subarrays with target sum in one pass: after adding a[i] to running sum S, add frequency of `S-target`, then increment frequency of S. This handles negative values. Difference arrays encode range additions: update D[l]+=x and D[r]-=x for half-open [l,r), then prefix-scan once; for inclusive ranges, the endpoint convention changes and needs a guard at n. Multi-dimensional prefix tables use inclusion-exclusion over corners. Sweep line processes sorted event coordinates and must define tie ordering (e.g. starts before ends for closed intervals).
