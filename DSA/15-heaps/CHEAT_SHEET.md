# Heap revision sheet

| Pattern | Invariant | Cost / policy |
|---|---|---|
| Array heap | complete shape,parent beats children | rootO(1),siftO(log n),growth amortized |
| Build | children heaps before parent | O(n)bottom-up |
| Arbitrary removal | last fills hole;choose up/down | O(log n),index is not rank |
| In-place heap sort | max prefix,sorted suffix | O(nlog n),O(1)workspace |
| Java PQ | comparator-minimum root,ties unspecified unless explicit | iteration unsorted,arbitrary lookupO(n) |
| Kth largest | kbest in MIN heap | O(nlog k),duplicates count |
| Top frequent | mapcounts,worst selected at root | deterministic freqdesc/valueasc |
| K-way merge | one first-unconsumed item per source | O(Nlog H),arraycopy/listownership differ |
| Two heaps | lower≤upper,lower equal-size or+1 | addlog,medianconstant,long before sum |
| Meetings | active ends at next start | half-open expiry≤start |
| Optimal merge | two smallest can be deepest siblings | greedy checked nonnegative costs |
| Lazy versions | mapcurrentidentity validates heap record | prune+fresh-container compaction,amortized |

OptionalInt/OptionalDouble preserve full numeric domains. IntHeap capacity does not shrink;version scheduler deliberately replaces containers under a separate high-water policy. Never mutate live PQ priority fields. Heap versus balanced BST depends on which queries are needed.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
