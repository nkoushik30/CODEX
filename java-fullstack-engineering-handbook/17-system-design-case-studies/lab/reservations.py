class Inventory:
    def __init__(self,available):
        if available<0: raise ValueError('available must be nonnegative')
        self.available=available; self.keys={}
    def reserve(self,key,quantity):
        if quantity<1: raise ValueError('quantity must be positive')
        if key in self.keys: return self.keys[key],False
        if quantity>self.available: return False,True
        self.available-=quantity; self.keys[key]=True; return True,True
