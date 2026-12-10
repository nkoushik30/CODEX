# Java 17 collections, types and ordering for DSA

## A — Select representations by operations

DSA programs need indexed access, membership, ordering, endpoints or repeated extrema. Java offers several distinct contracts. Choose based on the operations and scale, then derive their cost; an interface name such as List does not promise array-like access. Prerequisites are references, loops and method calls. This lesson focuses on problem-solving consequences rather than a full Java syntax tutorial.

## B — Internal behavior and type invariants

| Type | Relevant internal model | Common operations and costs | Pitfall / alternative |
|---|---|---|---|
| int[] | Fixed contiguous primitive slots | get/set O(1); shifts O(n) | Fixed length; ArrayList adds growth. |
| ArrayList<E> | Resizable reference array | get O(1); append amortized O(1); middle update O(n) | Boxing/node payloads still cost memory. |
| LinkedList<E> | Doubly linked nodes | endpoint O(1), indexed get O(n) | Repeated get in a loop can become quadratic. |
| HashMap/HashSet | Hashing and equality | expected O(1) basic lookup | No sorted-order guarantee; keys must be stable. |
| LinkedHashMap/LinkedHashSet | Hash table plus encounter-order links | expected O(1), more memory | Order is insertion/access policy, not numeric sorting. |
| TreeMap/TreeSet | Balanced ordered search tree | O(log n) key operations | Comparator equality defines key equivalence. |
| ArrayDeque | Resizable endpoint buffer | amortized O(1) push/pop/offer/poll | Null prohibited; arbitrary search/removal is linear. |
| PriorityQueue | Binary heap | peek O(1), offer/poll O(log n), contains O(n) | Iteration is not sorted order. |

### Comparable versus Comparator

`Comparable<T>` defines a natural ordering through compareTo. `Comparator<T>` supplies an external ordering, useful for alternate priorities or multi-key rules. Return a negative/zero/positive sign, not necessarily−1/0/1. Ordering must be transitive and sign-consistent. `Integer.compare(a,b)` avoids overflow; `a-b` can reverse order at extremes. Tree-based sets/maps treat compare(a,b)==0 as the same key even if equals differs; design this intentionally.

### Generics and custom pairs

`Pair<L,R>` in the lab gives compile-time payload types. A `Pair<String,Integer>` stores a string and an Integer reference, not a primitive int generic argument. Java generics cannot use primitive type parameters directly. `List<Integer>` is not a subtype of `List<Number>`; otherwise a Number-accepting operation could put a Double into the integer list. Wildcards express producer/consumer constraints when needed; do not use raw collections to suppress type checking.

### Primitive versus wrapper

`int` is a value in a 32-bit range; `Integer` is a reference that can be null and is boxed/unboxed at collection boundaries. Unboxing null throws NullPointerException. `==` on wrappers can compare references, and cache behavior makes identity tests misleading; use equals for same-type value equality or explicit primitive comparisons. Different wrapper types need not be equals even when their printed numbers agree. Large boxed collections carry allocation/reference costs that a primitive array avoids.

### Overflow

Integer arithmetic wraps unless a checked operation is used. `(long)a*b` promotes before multiplication, while `(long)(a*b)` casts after overflow. For counting/sums, derive maximum intermediate values, including temporary products; long also has limits. Use `Math.addExact`/`multiplyExact` to reject unsupported overflow, or BigInteger if arbitrary precision is part of the contract.

## C — Representation sketch

```text
int[]:       [ 7 | 9 | 12 ]
ArrayList:   [ ref | ref | ref | spare ] -> boxed objects
LinkedList:  head <-> node(7) <-> node(9) <-> node(12) <-> tail
Heap array:  root is minimum; siblings/iteration are not fully sorted
```

The sketch is a conceptual cost model, not a specification of JVM object headers or physical addresses.

## D — Safe implementation procedure

Choose collection; state key/value and null rules; supply correct equality/order; estimate memory; use the appropriate endpoint or lookup method; test extreme values and duplicates. For mutable keys, never change fields used by hashing/equality while stored. For comparator-dependent heaps/trees, do not mutate ordering fields without removing/reinserting or rebuilding under a supported API.

## E — Runnable Java

[FoundationsLab.java](../examples/FoundationsLab.java) declares generic `Pair<L,R>`, a `Job` record implementing Comparable, and a sort method that copies input then returns an immutable list. Job compares priority first and name second, so compareTo equality agrees with record equality. [The shared Java reference](../../JAVA_DSA_REFERENCE.md) provides collection templates and utilities.

## F — Two dry runs

### Safe comparator at numeric extremes

| Comparison | a | b | Safe result sign | Risk with a−b |
|---|---:|---:|---|---|
| low vs high | −2147483648 | 2147483647 | negative | subtraction wraps positive |
| high vs low | 2147483647 | −2147483648 | positive | subtraction wraps negative |
| equal priority, names a/z | 4 | 4 | name comparison negative | priority-only would equate distinct jobs |

The lab sorts Job(MIN,"a") before Job(MAX,"z"). The input list remains in its original order because sortJobs copies it.

### Wrapper/null and promotion boundary

Two `Pair<>("x",1)` values compare equal by record value equality. A null Integer cannot be unboxed; choose explicit null rejection/handling. With a=b=50,000, the exact product2,500,000,000 exceeds int; `(long)a*b` preserves it while int multiplication wraps before any later cast. The lesson's code uses safe compare methods and long arithmetic where needed; identity/cache behavior is not used as a correctness condition.

## G — Alternatives

Use int[] when indices and primitive memory matter, ArrayList when growth and generic objects matter, ArrayDeque for general stack/queue operations, TreeMap for ordered navigation, and HashMap for expected constant-time equality lookup. Sorting a copied list gives full order at O(n log n); a heap gives repeated minima with O(log n) updates and does not make the entire collection sorted. Do not invent an intermediate data structure merely to label three approaches.

## H — Complexity

Compare and hash costs depend on the key. An integer comparison is O(1); comparing two strings can cost O(L), so sorting n strings can require O(n log n · L) character work in a worst-case length model. HashMap expected O(1) table operations are not free if computing a key hash is itself expensive. Collection storage includes backing arrays/nodes and payloads; exact byte counts depend on JVM layout and are not asserted here.

## I — Pattern recognition

Sorted/range navigation→TreeMap or sorted array; repeated min/max→heap; FIFO/LIFO→ArrayDeque; frequency/membership→HashMap/HashSet; dense integer indexing→arrays. These are candidates: an immutable sorted array can beat a tree when updates are absent, and adversarial hashing or strict worst-case requirements can change the choice.

## J — Mistakes

Subtracting comparator keys can overflow. Heap iteration does not repeatedly poll minima. Null is not accepted by ArrayDeque. List.remove overloads differ for Integer values versus int indices. HashMap iteration order must not encode algorithm correctness. TreeSet comparator ties can discard records; include the intended identity fields or store a multiset count. A raw type bypasses safety and introduces ClassCastException risks.

## K — Practice

Implement the tasks below before using these contracts inside [the curated problem candidates](../../PROBLEM_INDEX.md). The original Java exercises do not depend on external site access.

## L — Worked ordering task

Order jobs by priority then name, including Integer.MIN_VALUE/MAX_VALUE. A naive subtraction comparator is incorrect at the extremes shown in F. Use Integer.compare, then String.compareTo on a tie. The lab’s record implementation is complete and tested for sign symmetry and deterministic output. For a descending variant, reverse a safe comparator rather than negate a potentially extreme comparison result carelessly.

## M — Exercises

1. Sort three jobs with equal priority and names c,a,b; expect a,b,c. Explain why a priority-only TreeSet would retain only one of them.
2. Compute a large pair product safely and demonstrate checked overflow on Long.MAX_VALUE+1. Include a primitive/wrapper null-policy explanation.

Separate answers are in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Why prefer ArrayDeque over Stack?** It is the standard general endpoint API and avoids legacy Stack's design; choose based on required semantics. **Why can equals/hashCode matter to an algorithm?** Incorrect key equivalence corrupts membership/frequency counts. **When O(log n) may beat expected O(1)?** Ordered queries, guarantees, hashing/key costs and memory/locality can matter. **Follow-up:** design a multiset using TreeMap<value,count> and define total versus distinct size.

## O — Revision

Memorize each operation contract, not a single complexity per class. Five checks: choose a queue, explain comparator overflow, distinguish generic/wrapper types, handle null unboxing, and derive costs when keys are long strings.

References: [OpenJDK17 ArrayDeque source](https://github.com/openjdk/jdk17u/blob/fc0500fdcd9a31d4c7292a2fc98a5e68ade21e4a/src/java.base/share/classes/java/util/ArrayDeque.java) was retrieved/read on 2026-12-09; other APIs are compiler/runtime checked by Java17 tests where used, not all individually web-verified. [Research receipts](../../research/source-checks.json).

[Previous: analysis](../01-analysis/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: fast I/O](../03-fast-io/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../01-analysis/README.md) · [Next lesson](../03-fast-io/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
