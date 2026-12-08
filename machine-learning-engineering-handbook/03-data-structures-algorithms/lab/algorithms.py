"""Small pure-Python algorithm examples for ML pipeline engineering."""

from collections import deque
from collections.abc import Sequence


def merge_sort(values: Sequence[int]) -> list[int]:
    if len(values) < 2:
        return list(values)
    middle = len(values) // 2
    left = merge_sort(values[:middle])
    right = merge_sort(values[middle:])
    result: list[int] = []
    i = j = 0
    while i < len(left) and j < len(right):
        if left[i] <= right[j]:
            result.append(left[i]); i += 1
        else:
            result.append(right[j]); j += 1
    return result + left[i:] + right[j:]


def lower_bound(values: Sequence[int], target: int) -> int:
    low, high = 0, len(values)
    while low < high:
        middle = low + (high - low) // 2
        if values[middle] < target:
            low = middle + 1
        else:
            high = middle
    return low


def breadth_first(graph: Sequence[Sequence[int]], start: int) -> list[int]:
    if not 0 <= start < len(graph):
        raise ValueError("start outside graph")
    visited = {start}
    queue = deque([start])
    order = []
    while queue:
        node = queue.popleft()
        order.append(node)
        for neighbor in graph[node]:
            if not 0 <= neighbor < len(graph):
                raise ValueError("neighbor outside graph")
            if neighbor not in visited:
                visited.add(neighbor)
                queue.append(neighbor)
    return order
