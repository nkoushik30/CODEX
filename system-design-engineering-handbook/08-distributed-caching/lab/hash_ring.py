"""Minimal deterministic consistent-hash ring with virtual nodes."""
import hashlib


class HashRing:
    def __init__(self,nodes,replicas=32):
        if not nodes or len(set(nodes))!=len(nodes) or replicas<1: raise ValueError("unique nodes and positive replicas required")
        self._ring=[]
        for node in sorted(nodes):
            for i in range(replicas):
                point=self._hash(f"{node}:{i}"); self._ring.append((point,node))
        self._ring.sort()
    @staticmethod
    def _hash(value): return int.from_bytes(hashlib.sha256(value.encode()).digest()[:8],"big")
    def node_for(self,key):
        if not key: raise ValueError("key required")
        point=self._hash(key)
        for vnode,node in self._ring:
            if vnode>=point: return node
        return self._ring[0][1]
