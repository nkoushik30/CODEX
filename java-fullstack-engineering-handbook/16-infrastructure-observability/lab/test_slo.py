import unittest
from slo import allowed_failures,burn_rate
class SLOTests(unittest.TestCase):
    def test_budget(self): self.assertAlmostEqual(allowed_failures(10000,.999),10)
    def test_burn(self): self.assertEqual(burn_rate(.01,.001),10)
    def test_invalid(self):
        with self.assertRaises(ValueError): allowed_failures(-1,.99)
if __name__=='__main__': unittest.main()
