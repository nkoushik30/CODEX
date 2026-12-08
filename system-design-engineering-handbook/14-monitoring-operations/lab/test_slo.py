import unittest
from slo import error_budget,burn_rate
class SLOTests(unittest.TestCase):
 def test_budget(self): self.assertAlmostEqual(error_budget(10000,.999),10)
 def test_burn(self): self.assertAlmostEqual(burn_rate(.01,.999),10)
 def test_invalid(self):
  with self.assertRaises(ValueError): error_budget(100,1.1)
if __name__=='__main__': unittest.main()
