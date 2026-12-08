import unittest
from cost import monthly_cost
class CostTests(unittest.TestCase):
 def test_total(self): self.assertEqual(monthly_cost([('compute',10,2),('storage',5,1)]),25)
 def test_invalid(self):
  with self.assertRaises(ValueError): monthly_cost([('x',-1,2)])
 def test_empty(self):
  with self.assertRaises(ValueError): monthly_cost([])
if __name__=='__main__': unittest.main()
