# Advanced structures cheat sheet

| Need | Structure | Important condition |
|---|---|---|
| Incremental equivalence | DSU | No ordinary deletions |
| Point add, range sum | Fenwick/BIT | Prefix subtraction needs inverse |
| Mergeable ranges | Segment tree | Associative summary and identity |
| Range add | Lazy segment tree | Tag acts on summary; ordered composition |
| Historical point versions | Persistent sums | Never mutate shared nodes |
| Static min/max/GCD | Sparse table | Idempotence permits overlap |
| Moderate/custom blocks | Sqrt decomposition | Partial boundary blocks |
| Offline add/remove statistics | Mo | Restore original query IDs |
| Ordered neighbors/duplicates | TreeSet/TreeMap counts | Distinct versus multiplicity |
| Randomized split/join | Treap | Expected balance, ordered join ranges |
| Any closed interval overlap | Max-end AVL | Pull metadata after rotations |
| Sorted suffixes/LCP | Suffix array | UTF-16; construction method matters |
| Compressed suffix navigation | Suffix tree | Naive insertion here is quadratic |
| Substring end-position classes | Suffix automaton | Clone count starts at zero |
| Compact miss rejection | Bloom | True is only possible presence |
| Order-preserving ranks | Compression | Distances are not preserved |
| Dynamic tree path sums | HLD | O(log n) chain intervals |
| Incremental nearest active | Centroid decomposition | Original-tree distances, no deletion |

[Lessons](README.md) · [Exercises](EXERCISES.md). New execution checks were skipped.
