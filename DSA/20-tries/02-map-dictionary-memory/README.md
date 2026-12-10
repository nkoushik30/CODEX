# HashMap trie dictionaries, Unicode and memory tradeoffs

## A — Purpose and contract

MapTrie stores a multiset of valid Unicode-scalar words; unpaired surrogate input rejects. Each node maps integer code points to children and stores passing/ending counts. Empty word is supported. This differs from CountingTrie’s dense26-child lowercase alphabet and RadixDictionary’s raw UTF-16 contract. Equality is exact code-point sequence, without normalization; visually similar composed/decomposed text can be distinct.

## B — State and correctness

A node represents exactly one root-to-node prefix. passing equals occurrences whose words extend that prefix; ending equals occurrences equal to it. Insertion increments every visited prefix and terminal. Successful deletion decrements the same path and removes only zero-passing suffix nodes, preserving shared prefixes. Root passing bounds every descendant count, so checking root increment before mutation prevents ordinary count overflow. HashMap child existence implements dictionary transitions without reserving an alphabet-wide array.

## C — State diagram

```text
car,cart,cat → c→a branches r(ending1) and t(ending1)
r→t represents cart; delete car leaves its r→t path
root empty-word count is independent of child edges
```

## D — Algorithm steps

Validate scalar encoding, convert to code points, walk/create map edges and update counts. Deletion first confirms the full terminal before edits. Autocomplete uses an explicit stack and reverse-sorted pushed keys, yielding code-point lexical order. Outputs are immutable snapshots, while dictionary updates remain mutable/single-threaded.

## E — Executable Java

[MapTrie.java](../examples/MapTrie.java) and the previously authored [CountingTrie.java](../examples/CountingTrie.java). New map code was not executed under the user waiver.

## F — Normal and boundary dry runs

Normal insertcat twice andcap once gives prefixca count3 and wordcat2; deletecat once leaves prefixca2/wordcat1 andcap intact. Boundary empty dictionary has prefix count0, while inserting empty increments root ending/passing. A supplementary symbol is one map edge; an unpaired surrogate rejects before edits.

Autocomplete normal a/ap/app/appl/apple/apply underapp,limit3 returnsapp,appl,apple. Boundary limit0 returns[],negative limit rejects, missing prefix returns[]. Duplicate words produce one suggestion despite frequency>1.

## G — Approaches

Dense arrays offer direct constant-alphabet slots but waste null references on sparse alphabets. Hash maps allocate only present children but add maps/buckets/boxing/object overhead. Exact-key HashMap lookup is expectedO(length) for hashing a new key, but prefix/autocomplete would require extra indexing or scanning. A trie shares prefixes and supports ordered traversal. Compression reduces node count at additional edge-label complexity.

## H — Complexity

Lookup/update expectedO(codePointLength) hash transitions; hash performance and allocation are separate costs. Dense storage O(alphabet·nodes), map storage O(nodes+presentEdges) entries with JVM-dependent overhead. Autocomplete pays visited nodes, sorting child keys and materializing path/output strings; it is not merelyO(prefixLength). No exact bytes-per-node claim is made.

## I — Recognition

Use a trie when prefix structure matters, not merely because keys are strings. Specify alphabet/normalization and multiset/set semantics. Dictionary iteration order is not HashMap order; sorting keys makes the public suggestion policy explicit.

## J — Mistakes and failures

Do not index scalar values into26 slots, split surrogate pairs in the Unicode map implementation, claim byte-constant nodes, delete a shared prefix still used by other words, or treat frequency as number of distinct suggestions.

## K — Practice

LC208/211/1268 provide dictionary/wildcard/suggestion practice, reported Medium;30/40/40minutes. Official metadata/access unknown. CountingTrie’s dot matcher means exactly one lowercase unit, not a star regex.

## L — Worked reasoning

Prefixca is shared by three occurrences but only two distinct words in the example. This is why passing3, terminalcat2 and suggestioncount2 can all be correct at once.

## M — Exercises

2. Draw updates, compare dense/map memory and explain Unicode equality. [Answers](../SOLUTIONS.md#2-map-dictionary).

## N — Interview checks

Why keep ending separate? A prefix may not be a word. Why sort map keys? Hash iteration is not a lexical contract. Is Java String order the same as code-point order? Not for every supplementary/BMP combination.

## O — Revision and references

Original implementations/proofs and manually derived traces. Further execution/testing was explicitly waived on2026-12-10. [Historical research receipts](../../research/source-checks.json) are not a claim of new source/online verification. See [validation policy](../../VALIDATION_REPORT.md); all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1268. Search Suggestions System](https://leetcode.com/problems/search-suggestions-system/) | Medium | Trie, Array, String, Binary Search, Sorting, Heap (Priority Queue) | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1268) | Not Started |
| [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Design, Trie, Hash Table, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#208) | Not Started |
| [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Depth-First Search, Design, Trie, String | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#211) | Not Started |

[Previous lesson](../01-counting-trie/README.md) · [Next lesson](../03-prefix-word-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
