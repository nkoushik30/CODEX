def validate_dag(nodes,edges):
    nodes=set(nodes)
    if not nodes or any(a not in nodes or b not in nodes for a,b in edges): raise ValueError('unknown or empty node set')
    indegree={n:0 for n in nodes}; children={n:[] for n in nodes}
    for a,b in edges: children[a].append(b); indegree[b]+=1
    queue=[n for n,d in indegree.items() if d==0]; seen=0
    while queue:
        n=queue.pop(); seen+=1
        for c in children[n]:
            indegree[c]-=1
            if indegree[c]==0: queue.append(c)
    if seen!=len(nodes): raise ValueError('cycle detected')
    return True
