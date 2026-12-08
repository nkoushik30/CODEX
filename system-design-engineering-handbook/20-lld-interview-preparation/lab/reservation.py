class Garage:
 def __init__(self,spots):
  if spots<=0: raise ValueError('spots must be positive')
  self.available=spots
 def reserve(self):
  if self.available==0: return False
  self.available-=1; return True
