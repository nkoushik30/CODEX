import unittest
from capacity import n_plus_one_capacity,meets_peak
class CapacityTests(unittest.TestCase):
 def test_n_plus_one(self): self.assertEqual(n_plus_one_capacity(4,100),300)
 def test_peak(self): self.assertTrue(meets_peak(4,100,1,250))
 def test_invalid(self):
  with self.assertRaises(ValueError): n_plus_one_capacity(1,100)
if __name__=='__main__': unittest.main()
