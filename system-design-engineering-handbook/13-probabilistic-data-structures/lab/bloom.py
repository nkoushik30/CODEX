from hashlib import sha256
def indices(item,m,k):
    raw=sha256(item.encode()).digest(); a=int.from_bytes(raw[:16],'big'); b=int.from_bytes(raw[16:],'big')|1
    return [(a+i*b)%m for i in range(k)]
class Bloom:
    def __init__(self,m,k):
        if m<1 or k<1: raise ValueError('positive dimensions required')
        self.bits=bytearray((m+7)//8); self.m=m; self.k=k
    def add(self,item):
        for i in indices(item,self.m,self.k): self.bits[i//8]|=1<<(i%8)
    def maybe_contains(self,item): return all(self.bits[i//8]&(1<<(i%8)) for i in indices(item,self.m,self.k))
