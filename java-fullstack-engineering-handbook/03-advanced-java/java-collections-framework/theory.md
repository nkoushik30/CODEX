# Java Collections Framework

This chapter follows [exception handling](../exception-handling/theory.md) and focuses on data structure contracts, complexity, iteration and implementation trade-offs using Java 21. Run `./verify.sh` to compile the local queue, map and ordered-distinct fixture. A collection choice should follow required order, uniqueness, lookup, mutation and concurrency guarantees.

## Interface hierarchy and behavior

`Iterable` supplies iteration. `Collection` adds general bulk and query operations. `List` preserves positional order and permits duplicates. `Set` enforces uniqueness under its equality semantics. `Queue` and `Deque` represent different insertion and removal policies. `Map` associates keys with values but is not a subtype of Collection. `Iterator` traverses; `ListIterator` also supports bidirectional list traversal and indexed mutation. Prefer the narrowest interface required by a caller and choose the concrete class at the ownership boundary.

| Type | Typical implementation | Important behavior |
|---|---|---|
| List | ArrayList | Backed by a resizable array. Indexed reads are constant time. Insertion in the middle shifts later elements. |
| Deque | ArrayDeque | Resizable circular array supporting either end. Usually preferred to legacy Stack for stack use. |
| Set | HashSet / LinkedHashSet / TreeSet | Hash-based membership, insertion order, or sorted order respectively. |
| Map | HashMap / LinkedHashMap / TreeMap | Hash lookup, insertion order, or key order. |
| Queue | PriorityQueue | Heap ordered by natural ordering or comparator, not a fully sorted iterator. |
| Concurrent maps | ConcurrentHashMap | Concurrent operations with their own iteration and atomicity contracts. |

A LinkedList stores nodes and has traversal cost for distant indexes. Vector and Stack are older synchronized classes. Hashtable is legacy. WeakHashMap uses weak keys subject to garbage collection. IdentityHashMap compares key references rather than equals and is appropriate only for identity-based algorithms. EnumMap exploits enum keys. Immutable factories and unmodifiable wrappers are different. An unmodifiable view may still reflect mutation of its backing collection.

## Hashes, ordering and iteration

HashMap uses hash codes to find candidate buckets and equality to distinguish keys. Collisions are handled within bucket structures, and resizing redistributes entries as capacity thresholds are reached. Its expected lookup is approximately constant under suitable hash distribution. Pathological collisions, resizing and allocation affect cost. Keys must maintain equals/hashCode consistency while stored. Mutating equality-relevant key state can make lookup unreliable. LinkedHashMap maintains an additional linked ordering, useful for insertion order or access-order eviction. TreeMap uses a balanced tree and comparator ordering with logarithmic navigation. PriorityQueue uses a heap, so its head is minimal or maximal according to its comparator, while iteration is not sorted.

Fail-fast iterators may throw ConcurrentModificationException when they detect unsupported structural changes. This is a best-effort bug signal, not a concurrency-control guarantee. Use the iterator's supported removal, explicit synchronization or an appropriate concurrent structure. ConcurrentHashMap supports thread-safe operations, but compound read/modify/write logic still needs atomic methods such as compute or a wider coordination mechanism. Weakly consistent iteration does not represent a locked snapshot.

## Worked fixture

The fixture removes duplicate values while preserving first-seen order, counts frequencies, and sorts scheduled jobs with a priority queue using a tie-breaker. A HashMap iteration order must not be used as a stable report order. The priority queue returns one minimum at a time. Include a comparator tie-breaker when deterministic results matter. `List.copyOf` returns an unmodifiable result list but doesn't deep-copy mutable elements.

Compile with `javac --release 21 -Xlint:all -Werror` and add table-driven tests for empty input, duplicates, comparator ties and equal-but-distinct keys. The lab source is a teaching fixture, not a benchmark of the JDK implementation. For production sizing, inspect the selected JDK release and benchmark representative data distributions. [OpenJDK ArrayList](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/ArrayList.java) · [OpenJDK HashMap](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/HashMap.java) · [OpenJDK PriorityQueue](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/PriorityQueue.java)
