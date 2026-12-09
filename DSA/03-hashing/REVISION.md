# Hashing — active recall

Learner checklist; no progress is prechecked.

- [ ] Explain hash code versus bucket versus exact key equality; distinguish expected cost and amortized resize cost.
- [ ] Implement chained replacement/head/middle/tail deletion and trace a capacity change.
- [ ] Prove full coverage for linear/triangular/odd-step routes, then show bad i²/even-step routes.
- [ ] Trace lookup/update through a tombstone; explain live/occupied load and cleanup slack.
- [ ] Choose HashMap, linked collections or TreeMap for membership, first appearance and floor/range queries.
- [ ] State equals/hashCode/comparator contracts and explain immutable record versus array-reference keys.
- [ ] Reproduce query-before-insert for twoSum/pair count and preserve distinct positions in triplets.
- [ ] Derive prefix identities; choose frequency versus earliest-index values and seed the virtual prefix.
- [ ] Prove canonical anagram grouping and demonstrate duplicate/empty members.
- [ ] Charge every distinct consecutive value to one component start; guard both int extremes.
- [ ] Prove LRU recency/eviction and dense-array inverse-index invariants; handle capacity/empty boundaries.

Review after1/3/7/14/30 days: first reproduce a trace, then code without notes, then compare against a simple independent model, then solve an unseen related problem and record the wrong assumption in your mistake journal. Passing local tests is evidence about tested inputs, not a claim of online acceptance or full mastery.

[Problems](PROBLEMS.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
