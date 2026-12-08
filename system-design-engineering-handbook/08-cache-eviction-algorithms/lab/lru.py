from collections import OrderedDict


class LruCache:
    def __init__(self, capacity):
        if capacity < 1: raise ValueError("capacity must be positive")
        self.capacity=capacity; self._values=OrderedDict(); self.evictions=0
    def get(self,key):
        if key not in self._values: return None
        self._values.move_to_end(key); return self._values[key]
    def put(self,key,value):
        if key in self._values: self._values.move_to_end(key)
        self._values[key]=value
        if len(self._values)>self.capacity:
            self._values.popitem(last=False); self.evictions+=1
