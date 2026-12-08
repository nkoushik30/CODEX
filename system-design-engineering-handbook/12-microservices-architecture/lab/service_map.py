def validate_data_owners(owners):
    if not owners or any(not k or not v for k,v in owners.items()): raise ValueError('each data set needs one owner')
    return True

def longest_sync_path(graph, start, end):
    visiting=set()
    def walk(node):
        if node==end: return 0
        if node in visiting: raise ValueError('cycle in synchronous dependency path')
        visiting.add(node); best=None
        for nxt,latency in graph.get(node,[]):
            if latency<0: raise ValueError('latency must be nonnegative')
            tail=walk(nxt); best=latency+tail if best is None else max(best,latency+tail)
        visiting.remove(node)
        if best is None: raise ValueError(f'no path from {node} to {end}')
        return best
    return walk(start)
