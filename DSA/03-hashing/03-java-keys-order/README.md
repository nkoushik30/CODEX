# Java map/set choices, ordering and key contracts

## A — Select semantics before performance

HashMap associates keys with values; HashSet stores distinct keys using equality. Neither promises iteration order. LinkedHashMap/LinkedHashSet retain insertion order; reinserting an existing key does not move it in insertion-order mode, while removing then reinserting appends it. A LinkedHashMap can instead use access-order, useful for LRU. TreeMap sorts by natural/comparator order and supports floor/ceiling/range queries.

HashMap permits one null key and null values. Therefore get(key)==null does not distinguish missing from mapped-null; use containsKey or a suitable explicit result type. Natural-order TreeMap cannot compare null keys. Thread safety is separate: these ordinary collections are not synchronized.

## B — Equality, hashing and order proofs

Equals must be reflexive, symmetric, transitive, consistent while relevant state is unchanged, and false for null. Equal objects must have equal hash codes; unequal objects may collide. A bucket search relies on those rules to find the intended entry. Mutating key state used by equals/hashCode while stored breaks the map's contract; an immutable record with immutable int components is a convenient safe key.

TreeMap treats comparator result0 as the same key. To implement ordinary Map equality semantics, that relation must be consistent with equals. Comparing strings only by length makes ab/cd the same tree key despite unequal content. A tie-break by content fixes that particular comparator. Integer subtraction is an unsafe comparator at numeric extremes; use Integer.compare/comparingInt.

## C — Choice table

| Collection | Iteration | Lookup/update | Extra capability |
|---|---|---|---|
| HashMap/HashSet | Unspecified | Expected O(1), qualified by key costs/distribution | Equality lookup |
| LinkedHashMap/LinkedHashSet | Insertion order by default | Expected O(1) | Predictable iteration; optional map access order |
| TreeMap | Comparator-sorted | O(log n) comparisons | floor, ceiling, range views |

HashMap iteration is O(capacity+size); linked iteration is O(size). No relative ordering should be inferred from a convenient observed HashMap run.

## D — Java steps

Use a typed Map/Set interface and choose the implementation deliberately. For custom coordinates use `record Cell(int row,int column)` so equality/hashCode derive from the same immutable components. For grouped mutable collections use computeIfAbsent, not a new unrelated list each time. Remove entries through the active iterator when traversing a fail-fast collection; fail-fast detection is best effort, not a concurrency guarantee.

## E — Code and checks

[HashDesign.java](../examples/HashDesign.java) includes Cell, linked-set/tree demonstrations and access-ordered LRU. [HashDesignChecks.java](../tests/HashDesignChecks.java) tests equal record keys,100 distinct constant-hash keys, nullable mappings, insertion/removal order and comparator inconsistency. Constant-hash keys remain distinct because equality is checked; the test does not claim fast collision performance.

## F — Two dry runs

Normal insertion map: put3→a, put1→b gives order[3,1]; update3→c leaves[3,1]; remove3 then put3→d gives[1,3]. LinkedHashSet of[3,1,3,2] gives[3,1,2]. A TreeMap of keys3,1,2 iterates[1,2,3], and floorKey(2) is2.

Tricky key semantics: put Cell(2,3)→A, then get a newly constructed Cell(2,3) returns A because generated equals/hash agree. Distinct constant-hash keys0/1 share a hash but are separate entries. A TreeMap comparing only String.length sees ab/cd compare0; inserting cd updates the one mapping, leaving size1. A HashMap null→null has get(null)==null and containsKey(null)==true, unlike a genuinely absent key.

## G — Alternatives

A sorted array offers binary-search reads but O(n) insertion. A direct primitive table avoids boxing under a constrained key domain. IdentityHashMap uses reference identity and solves a different problem. ConcurrentHashMap offers a concurrency contract and disallows nulls, so it is not a syntax-only replacement for HashMap. Choose based on requirements rather than assuming one collection is universally best.

## H — Complexity

Expected hash-table O(1) assumes bounded/appropriate hash and equality costs; hashing a fresh long string takes work proportional to its content before caching can help. TreeMap O(log n) comparisons must also include comparison cost. OpenJDK17 HashMap has implementation-specific tree bins/thresholds; these do not justify an unconditional API-level O(log n) for every pathological key/equality implementation. Record equality/hash for two ints is O(1). Copying a collection snapshot costs O(n).

## I — Recognition

Predictable first-seen groups suggest linked maps. Numeric predecessor/range queries suggest a tree. Sparse coordinate visitation suggests immutable tuple keys. Identity tracking of object graphs may need reference equality, which is a different key relation.

## J — Pitfalls

Arrays use identity equality unless wrapped with a content-aware key; record components that are arrays remain shallow references. Do not mutate a list/array used as a content key, depend on observed HashMap order, confuse get-null with absence, or claim synchronization from fail-fast exceptions. Replacing only hashCode without compatible equals cannot implement value keys.

## K — Practice

[49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) (reported Medium), [146. LRU Cache](https://leetcode.com/problems/lru-cache/) (Medium), [219. Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) (Easy). Metadata/access unverified; Must Do49/146, Recommended219;35/45/25 minutes; Not Started. The local coordinate-key exercise tests equality more directly.

## L — Worked task

A robot visits coordinates(2,3),(1,4),(2,3). HashSet<Cell> should have size2, because new record instances with equal components compare equal. Using `int[]` objects without content-aware wrapping would retain all three references, which implements identity distinctness instead of coordinate distinctness. This is a representation bug before algorithm complexity enters the discussion.

## M — Exercises

1. Demonstrate insertion order, reinsertion and comparator0 semantics with the dry-run examples.
2. Store immutable coordinate keys, force harmless hash collisions, and distinguish mapped-null from absence.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Can unequal keys share a hash?** Yes. **Can equal keys have different hashes?** That violates the contract. **Is a record deeply immutable?** Only when its component values are appropriately immutable. **Why TreeMap over HashMap?** Ordered navigation/range queries or guaranteed comparison-count bounds.

## O — Revision and references

Reproduce the three equality/order counterexamples and state the Java collection you would choose. Retrieved2026-12-09: OpenJDK17 HashMap, HashSet, LinkedHashMap, LinkedHashSet, TreeMap and Map source documentation; [exact receipts](../../research/source-checks.json). Explanations and examples here are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [219. Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) | Easy | Array, Hash Table, Sliding Window | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#219) | Not Started |
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Easy | Array, Hash Table | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1) | Not Started |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | Medium | Array, Two Pointers, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#15) | Not Started |

[Previous lesson](../02-open-addressing/README.md) · [Next lesson](../04-frequency-complements/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
