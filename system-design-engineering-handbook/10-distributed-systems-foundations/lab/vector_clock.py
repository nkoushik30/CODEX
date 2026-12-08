"""Minimal vector clock operations for illustrating causal partial order."""

def increment(clock, node):
    if not node:
        raise ValueError("node id must be non-empty")
    result = dict(clock)
    result[node] = result.get(node, 0) + 1
    return result


def merge(left, right):
    return {node: max(left.get(node, 0), right.get(node, 0)) for node in left.keys() | right.keys()}


def relation(left, right):
    nodes = left.keys() | right.keys()
    le = all(left.get(node, 0) <= right.get(node, 0) for node in nodes)
    ge = all(left.get(node, 0) >= right.get(node, 0) for node in nodes)
    if le and ge:
        return "equal"
    if le:
        return "before"
    if ge:
        return "after"
    return "concurrent"
