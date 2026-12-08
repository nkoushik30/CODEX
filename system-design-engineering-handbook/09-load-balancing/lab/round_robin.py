class RoundRobin:
    def __init__(self, backends):
        if not backends or len(set(backends))!=len(backends): raise ValueError("unique backends required")
        self._all=tuple(backends); self._healthy=set(backends); self._index=0
    def set_healthy(self, backend, healthy):
        if backend not in self._all: raise ValueError("unknown backend")
        (self._healthy.add if healthy else self._healthy.discard)(backend)
    def next(self):
        available=[b for b in self._all if b in self._healthy]
        if not available: raise RuntimeError("no healthy backend")
        selected=available[self._index % len(available)]; self._index+=1; return selected
