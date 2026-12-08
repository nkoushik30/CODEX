# Java Collections Framework practice

Use the verified lab and scratch Java 21 code. Compare with [worked answers](solutions/practical-tasks.md).

1. Preserve first-seen order while removing duplicate job tags.
2. Count occurrences and state why HashMap iteration is unsuitable for stable reporting.
3. Order jobs by priority and then ID with a comparator.
4. Write a key class and verify equals/hashCode consistency using equal distinct instances.
5. Mutate equality-relevant key state after insertion and explain the failed lookup.
6. Compare ArrayList indexed reads and middle insertions with LinkedList traversal costs.
7. Demonstrate that an unmodifiable list view reflects changes to its backing list.
8. Use iterator.remove for a supported removal during iteration.
9. Replace a shared Map read-then-write with ConcurrentHashMap.compute.
10. Inspect PriorityQueue head order and confirm iterator traversal is not sorted.
