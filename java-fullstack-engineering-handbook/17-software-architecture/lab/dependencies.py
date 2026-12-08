def has_cycle(graph):
    visiting=set(); done=set()
    def visit(node):
        if node in visiting: return True
        if node in done: return False
        visiting.add(node)
        if any(visit(n) for n in graph.get(node,[])): return True
        visiting.remove(node); done.add(node); return False
    return any(visit(n) for n in graph)
