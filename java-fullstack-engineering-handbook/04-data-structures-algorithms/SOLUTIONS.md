# Phase 4 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Record a parent on first discovery in BFS and enqueue each vertex once. The first visit to target has minimum edge count. Reconstruct by following parents and reversing. Use O(V+E) time and O(V) auxiliary space with adjacency lists. Test a graph where DFS could find a longer path first. When distances are weights rather than unit edges, choose an appropriate weighted algorithm.
