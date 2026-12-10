# Treaps: randomized priorities, rotations, split/merge and ownership

## A — Purpose and contract

BalancedSets.Treap stores unique int keys with seeded64-bit priorities. BST ordering uses keys;heap ordering uses UNSIGNED ascending priority,then key as a deterministic tie breaker. Public set operations mirror AVL,including cached rank/select. partition(p)CONSUMES the source into keys<pandkeys≥p. joinDisjoint consumes two distinct owners whose every lower key is smaller than every upper key;invalid ranges reject before mutation. Nodes are private;outputs expose immutable key lists.

## B — Invariant and correctness

Rotations preserve inorder order and promote the smaller-priority root,restoring heap order. Once priorities are fixed and totally ordered,the minimum-priority node must be root,recursively determining each key-range subtree. Merge of ordered ranges chooses the higher-priority root and recursively merges only the adjoining boundary subtree. Split decides which side contains its root,recurses on one child and reattaches the returned boundary part. Cached sizes/heights are repaired after every link edit. No nodes are shared across returned owners.

## C — Model

```text
seed42 insertion10,20,15 -> roots10,20,15
final:       15
            /             10  20
partition15 -> lower[10],upper[15,20],sourceempty
join -> [10,15,20],bothinputownersempty
```

## D — Steps

Insert a new random-priority leaf along BST comparisons and rotate when its priority outranks its parent. Delete merges the target's children. Split uses direct comparisons(no p±1overflow),returning two roots;wrap them in separate seeded owners and clear the source root. Join first checks owner inequality and max(lower)<min(upper),then merges roots and clears both originals. Rank/select use cached subtree sizes exactly as in AVL.

## E — Complete Java

[BalancedSets.java](../examples/BalancedSets.java):Treap,higher,rotations,merge,split,partition,joinDisjoint. [BalancedSetChecks.java](../tests/BalancedSetChecks.java) compares multiple seeds with TreeSet,checks heap/order/caches,models1000destructive split/join cases and validates error nonmutation. The CP reference uses max-heap priorities and a different inclusive split boundary;the implementation here intentionally follows the stated min-heap/< convention.

## F — Normal and boundary dry runs

Normal seed42insert10→root10;insert20outranks10androtatesleft→root20;insert15outranksbothonitsinsertionroute→root15,left10,right20. The executable main confirms these roots and sorted keys. Split15returns[10]and[15,20],then join restores[10,15,20]and empties both operands.

Boundary duplicate15doesnotaddakey or draw a new leaf priority. Delete15merges its10/20children under their existing priority order. Empty partition yields two empty sets;partition at MIN puts no smaller keys in lower,at MAX retains a MAXkey in upper. Join lower[3]/upper[2]rejects and preserves both;joining an owner with itself rejects. Negative select rejects,oversized select is empty.

## G — Approaches

Random priorities give expected logarithmic height under the usual independent-priority model. AVL/red-black guarantee logarithmic worst-case height. Seeded pseudorandomness makes tests reproducible,not a worst-case or adversary-resistant guarantee. This implementation supports rotations for insertion and split/merge ownership APIs;linear-time sorted construction,implicit sequence treaps and arbitrary union/intersection require separate extensions.

## H — Complexity

ExpectedO(log n)membership/update/rank/select/split/joinunder ordinary random-priority assumptions,worst-caseO(n)height/time. Recursive helpers useO(h)frames and may exhaust the JVM stack on pathological shapes;no universal depth guarantee is claimed. keys/valid O(n),size/height/rootKey O(1),storageO(n). Priority ties are resolved consistently by key,including finite-priority collisions.

## I — Recognition

Use treaps when randomized balancing and simple split/merge are useful. State key/priority ordering and ownership after split/join. A treap is not a priority queue interface:it simultaneously supports key search and heap-structured internal priorities.

## J — Common mistakes

Do not compare long priorities by subtraction,use signed ordering while claiming unsigned ordering,leave old owners pointing at returned roots,merge overlapping key ranges,split via overflowing key±1,or claim expected bounds are worst-case guarantees. Recompute caches after every recursive split/merge attachment.

## K — Practice

Original Must Do:seed42trace,multiple-seed set models,partition/join identities and invalid range preservation. Recommended derive kth/rank from sizes before exploring implicit treaps. Learner status Not Started. No external judge acceptance is claimed.

## L — Worked task

Joining lower[10]andupper[15,20]does not mean concatenate two arbitrary BST roots. The heap-priority comparison selects the new root and recurses only on the ordered boundary;that preserves both invariants. A single-key overlap would violate strict uniqueness and is rejected by the range precheck.

## M — Exercises

1. Trace seeded insertion/deletion and both split paths around15.
2. Prove disjoint ownership and compare all split/join outputs with model headSet/tailSet. [Answers](../SOLUTIONS.md#7-treaps).

## N — Interview checks

Why a unique shape for fixed total priorities? The best-priority key is forced root in each key interval. Why only one recursion path in split? One root side is already wholly on the correct partition. Why consuming APIs? They prevent multiple mutable owners of the same nodes.

## O — Revision and references

Retrieved/read pinned CP-Algorithms treap concepts/split/merge/erase on2026-12-09;[receipt](../../research/source-checks.json). Original unsigned-priority implementation and tests use different explicit conventions. Combined AVL/treap suite217,032assertions passed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#98) | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#230) | Not Started |

[Previous lesson](../06-multiway-btrees/README.md) · [Next lesson](../08-ordered-map-applications/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
