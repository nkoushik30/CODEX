# Java Collections Framework interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is List? | An ordered collection that can contain duplicates. | Forget the assumptions or boundary. | Give an example. |
| 2 | What is Set? | A collection enforcing uniqueness according to its equality semantics. | Forget the assumptions or boundary. | Give an example. |
| 3 | Is Map a Collection subtype? | No. | Forget the assumptions or boundary. | Give an example. |
| 4 | What does Iterable provide? | An iteration entry point. | Forget the assumptions or boundary. | Give an example. |
| 5 | What does Iterator provide? | Sequential traversal and supported removal. | Forget the assumptions or boundary. | Give an example. |
| 6 | ArrayList indexed read cost? | Constant time. | Forget the assumptions or boundary. | Give an example. |
| 7 | ArrayList middle insert cost? | Linear shifting of subsequent elements. | Forget the assumptions or boundary. | Give an example. |
| 8 | LinkedList indexed lookup cost? | Linear traversal. | Forget the assumptions or boundary. | Give an example. |
| 9 | HashMap key requirement? | Stable equals and hashCode while stored. | Forget the assumptions or boundary. | Give an example. |
| 10 | How resolve hash bucket collision? | Check equality among candidates in bucket structures. | Forget the assumptions or boundary. | Give an example. |
| 11 | What ordering does LinkedHashMap provide? | Insertion or configured access order. | Forget the assumptions or boundary. | Give an example. |
| 12 | What ordering does TreeMap provide? | Comparator or natural key order. | Forget the assumptions or boundary. | Give an example. |
| 13 | Is PriorityQueue iteration sorted? | No. | Forget the assumptions or boundary. | Give an example. |
| 14 | How get PriorityQueue order? | Repeatedly remove or poll its head. | Forget the assumptions or boundary. | Give an example. |
| 15 | What does fail-fast mean? | Best-effort detection of structural modification during iteration. | Forget the assumptions or boundary. | Give an example. |
| 16 | Is fail-fast concurrency control? | No. | Forget the assumptions or boundary. | Give an example. |
| 17 | How remove during iteration? | Use the iterator remove operation when supported. | Forget the assumptions or boundary. | Give an example. |
| 18 | What is ConcurrentHashMap for? | Concurrent access under its documented per-operation guarantees. | Forget the assumptions or boundary. | Give an example. |
| 19 | How atomically update one map key? | Use merge or compute. | Forget the assumptions or boundary. | Give an example. |
| 20 | What is IdentityHashMap semantics? | Key comparison by reference identity. | Forget the assumptions or boundary. | Give an example. |
| 21 | What does WeakHashMap use? | Weak references for keys. | Forget the assumptions or boundary. | Give an example. |
| 22 | What is EnumMap specialized for? | Keys from one enum type. | Forget the assumptions or boundary. | Give an example. |
| 23 | Unmodifiable view vs immutable copy? | A view can reflect backing changes, while a copy detaches the outer collection. | Forget the assumptions or boundary. | Give an example. |
| 24 | How compare HashMap and TreeMap lookup? | Expected near-constant hash lookup versus logarithmic tree navigation. | Forget the assumptions or boundary. | Give an example. |
| 25 | What must equals/hashCode satisfy? | Equal objects have equal hash codes. | Forget the assumptions or boundary. | Give an example. |
