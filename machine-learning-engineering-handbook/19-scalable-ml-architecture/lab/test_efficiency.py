import unittest
from efficiency import scaling_efficiency,cost_per_useful
class ScaleTests(unittest.TestCase):
 def test_efficiency(self): self.assertEqual(scaling_efficiency(100,25,4),1)
 def test_cost(self): self.assertEqual(cost_per_useful([True,False,True],10),5)
 def test_invalid(self):
  with self.assertRaises(ValueError): scaling_efficiency(1,0,2)
if __name__=='__main__': unittest.main()
