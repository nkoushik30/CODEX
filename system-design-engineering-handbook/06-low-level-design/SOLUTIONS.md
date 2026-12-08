# Phase 6 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Adjacent intervals can touch without conflict. A balanced ordered map can check predecessor and successor in O(log n) when existing intervals are nonoverlapping. Use a synchronization or transaction scope between check and insert. Add tests for equal endpoints, complete containment, empty ranges and two competing inserts. A multi-room scheduler adds room ownership and search policy. Reuse the overlap invariant rather than sharing one lock for every room without evidence.
