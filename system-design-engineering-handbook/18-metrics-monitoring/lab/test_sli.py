import unittest
from sli import success_ratio,burn_rate
class SLITests(unittest.TestCase):
 def test_ratio(self): self.assertEqual(success_ratio(99,100),.99)
 def test_burn(self): self.assertAlmostEqual(burn_rate(.01,.99),1)
 def test_invalid(self):
  with self.assertRaises(ValueError): success_ratio(101,100)
if __name__=='__main__': unittest.main()
