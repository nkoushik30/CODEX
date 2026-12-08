class OrderStore:
    def __init__(self): self.orders={}; self.keys={}
    def create(self,key,order):
        if key in self.keys: return self.orders[self.keys[key]],False
        if order.get('quantity',0)<1: raise ValueError('quantity must be positive')
        oid=order['id']
        if oid in self.orders: raise ValueError('duplicate order id')
        self.orders[oid]=dict(order); self.keys[key]=oid; return self.orders[oid],True
