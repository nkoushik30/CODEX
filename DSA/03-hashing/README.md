# Chapter 03 — Hashing

A hash table maps keys to buckets using a hash function. Collisions are unavoidable because key space is larger than bucket space; implementations resolve them and resize as load factor changes. Java `HashMap`/`HashSet` give expected constant-time operations under well-behaved keys, not a universal worst-case guarantee. Key equality and `hashCode` must agree; never mutate fields participating in either while a key is stored.

## Complement lookup invariant

For each value x, query whether target−x has appeared, then store x. Query-before-insert prevents an item from pairing with itself; using `long` for subtraction avoids overflow and range-checking before narrowing. The expected O(n) algorithm in [HashPatterns.java](examples/HashPatterns.java) keeps the first index so duplicate values work.

## Prefix with hashing

For running prefix sum P, a subarray ending at r sums to target iff an earlier prefix equals `P-target`. Seed frequency map with prefix 0 occurring once, then query before inserting the current prefix. This supports negative values, unlike a monotone sliding window. Expected O(n) time and O(n) extra space.

## Consecutive run

Convert to a set, then begin a run only at x if x−1 is absent. Each value is visited a constant number of times overall, yielding expected O(n). Guard integer boundaries before `x-1`/`x+1`; the included example does. In Java, `HashMap` tree bins/implementation details can improve collision behavior, but never rely on unspecified internal implementation as an API guarantee.

Separate chaining and open-addressed schemes (linear/quadratic probing, double hashing) are useful implementation concepts. Probe sequences must handle clustering and guarantee a reachable empty slot; deletion in open addressing needs tombstones or reorganization. See official Java API documentation in [references](../REFERENCES.md).
