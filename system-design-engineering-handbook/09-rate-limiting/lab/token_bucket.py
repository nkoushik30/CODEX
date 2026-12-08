class TokenBucket:
    def __init__(self,capacity,refill_per_second,clock):
        if capacity<1 or refill_per_second<=0: raise ValueError("positive capacity and refill required")
        self.capacity=float(capacity); self.rate=float(refill_per_second); self.clock=clock
        self.tokens=float(capacity); self.updated=clock()
    def allow(self,cost=1):
        if cost<=0 or cost>self.capacity: return False
        now=max(float(self.clock()),self.updated); elapsed=now-self.updated
        self.tokens=min(self.capacity,self.tokens+elapsed*self.rate); self.updated=now
        if self.tokens<cost: return False
        self.tokens-=cost; return True
