# Hashing exercises

Attempt before reading [SOLUTIONS.md](SOLUTIONS.md). For every algorithm state its domain, output contract, invariant, expected/worst complexity, and two tests. Keep your answers separate from these provided solutions.

1. Implement an int dictionary with chaining. Handle replacement and deletion at head/middle/tail; show resizing of keys0,4,8,12 from capacity4.
2. Implement linear, triangular quadratic and odd-step double probing for power-of-two capacities. Preserve search after deleting a displaced key's predecessor slot.
3. Show an update behind a tombstone does not create a duplicate. Verify full probe coverage and demonstrate why i²/step2 fail for capacity8.
4. Track live and occupied load separately. Explain why a gap between growth/cleanup thresholds matters during repeated delete/new-insert operations.
5. Demonstrate HashMap mapped-null versus missing, linked insertion/reinsertion order, sorted TreeMap order, and a comparator inconsistent with equals.
6. Use immutable coordinate keys. Force equal hashes on unequal keys without merging them; explain why array references or mutable keys can represent the wrong relation.
7. Implement Two Sum and count index pairs. Compare[3,3,3] target6 against a unique value-pair interpretation; include long target4294967294 with two MAX_VALUEs.
8. Return canonical unique triplets for[-1,0,1,2,-1,-4], target0, without mutating input. Verify against cubic index enumeration.
9. Count exact-sum subarrays with negatives/zeros. Test[1,−1,1], target1 and[0,0,0], target0; include long-target subtraction overflow.
10. Find longest equal-zero/one range with earliest prefix indices and compare with exhaustive ranges.
11. Group lowercase anagrams preserving group/member order and duplicates. Compare count-vector keys with independently sorted-string keys.
12. Find longest consecutive values with a start-only scan; prove total expansion work and test MIN_VALUE/MAX_VALUE without wraparound.
13. Implement LRU capacity0/1/2, successful/missing reads, and existing-key updates. Verify with an independent map+recency-list model.
14. Implement randomized set with dense array and inverse map. Test deletion from middle/last, duplicates and empty random retrieval; prove index-uniform implies value-uniform.

Full executable answers are in [examples](README.md) with independent [tests](tests/HashTableChecks.java). Judge candidates and unknown official verification/access state are in [PROBLEMS.md](PROBLEMS.md).
