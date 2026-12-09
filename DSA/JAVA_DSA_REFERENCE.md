# Java 17 DSA Reference

## Collections at a glance

| Type | Core behavior | Typical costs | Use when |
|---|---|---|---|
| `ArrayList<E>` | Resizable contiguous array | get O(1), append amortized O(1), middle insert/remove O(n) | Indexed sequence and append-heavy work. |
| `LinkedList<E>` | Doubly linked list; also `Deque` | endpoint operations O(1), indexed access O(n) | Usually avoid when array locality matters; use only when its node semantics fit. |
| `HashMap<K,V>` / `HashSet<E>` | Hash table | expected O(1), collision-dependent worst cases | Membership, frequency and key-value lookup without order. |
| `LinkedHashMap` / `LinkedHashSet` | Hash table plus encounter order | expected O(1), extra links/memory | Stable insertion/access iteration. |
| `TreeMap` / `TreeSet` | Balanced ordered tree | O(log n) | Ordered keys, floor/ceiling and range views. |
| `ArrayDeque<E>` | Resizable circular array deque | amortized O(1) at ends | Stack (`push/pop`) and FIFO queue (`offer/poll`); rejects null. |
| `PriorityQueue<E>` | Binary heap | peek O(1), offer/poll O(log n) | Repeated extremum; iteration is not sorted. |
| `StringBuilder` | Mutable character buffer | append amortized O(1) | Build strings in loops. |

Prefer `ArrayDeque` to legacy `Stack` for normal stack use. `PriorityQueue` is a min-heap by natural ordering; reverse a comparator for max-first. Use `Integer.compare(a,b)`, not `a-b`, to avoid comparator overflow. `Comparable` defines natural ordering; `Comparator` supplies external/custom ordering. Keep `equals` and `hashCode` consistent for hash keys.

## Templates

```java
int mid = left + (right - left) / 2; // avoids left + right overflow
Deque<Integer> stack = new ArrayDeque<>();
Queue<Integer> queue = new ArrayDeque<>();
PriorityQueue<int[]> minHeap = new PriorityQueue<>(
    (a, b) -> Integer.compare(a[0], b[0]));
Map<Integer, Integer> frequency = new HashMap<>();
frequency.merge(value, 1, Integer::sum);
```

### Fast scanner sketch

For ordinary constraints, buffered input is enough. For very large input, implement a byte-buffer scanner and parse sign/digits carefully; do not assume whitespace is a single space. Use `StringBuilder` plus `BufferedWriter` for batched output.

### Integer safety

Java `int` is signed 32-bit and overflow wraps. Promote before multiplication: `(long) a * b`, not `(long) (a * b)`. For sums/prefix products, bound the maximum intermediate value from constraints and choose `long` or checked arithmetic. Java `long` also overflows; use `Math.addExact` when wraparound is not acceptable.
