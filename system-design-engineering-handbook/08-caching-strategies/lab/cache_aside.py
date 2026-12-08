class CacheAside:
    def __init__(self, loader): self._loader=loader; self._cache={}; self.hits=0; self.misses=0
    def get(self,key):
        if key in self._cache: self.hits+=1; return self._cache[key]
        self.misses+=1; value=self._loader(key); self._cache[key]=value; return value
    def invalidate(self,key): self._cache.pop(key,None)
