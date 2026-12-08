class TtlCache:
    """Single-process bounded example with injected clock; no eviction or concurrency."""
    def __init__(self, clock): self.clock=clock; self.values={}
    def put(self,key,value,ttl):
        if not key or ttl<=0: raise ValueError("key and positive ttl required")
        self.values[key]=(value,self.clock()+ttl)
    def get(self,key):
        row=self.values.get(key)
        if row is None: return None
        value,expiry=row
        if self.clock()>=expiry: self.values.pop(key,None); return None
        return value
