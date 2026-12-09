# Queue/deque revision sheet

| Structure/application | Invariant | Cost |
|---|---|---|
| Linear queue | live FIFO prefix,shift after poll | offerO(1),pollO(n) |
| Linked queue | head oldest,tail newest;both null when empty | O(1)structural edits |
| Fixed ring/deque | logicali at(head+i)%capacity,explicit size | O(1)end operations |
| Two-stack queue | outgoing forward order then incoming reversed | amortizedO(1),one transferO(n) |
| One-queue stack | newest at front after rotation | pushO(n),popO(1) |
| PriorityQueue | comparator-minimum at head;iteration unsorted | offer/removeO(log n),peekO(1) |
| First unique | first-occurrence candidates plus saturated counts | expectedO(n)batch |
| Shortest available | arrived unfinished tasks in duration/arrival/id order | O(nlog n)batch |
| Monotonic window | expire front,dominate back | O(n)time/O(width)workspace |
| Unit/multi-source BFS | FIFO nondecreasing distance layers | O(V+E+S) |

Capacity0 operations avoid modulo. Use OptionalInt for all core int payloads. Same-end push/pop is LIFO;BFS needs addLast/removeFirst. Schedule is nonpreemptive with checked long completion. Grid no-zero/unreachable distance−1. Shared window widths1..n only.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)
