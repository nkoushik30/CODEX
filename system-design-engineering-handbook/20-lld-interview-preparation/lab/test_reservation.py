import unittest
from reservation import Garage
class GarageTests(unittest.TestCase):
 def test_capacity(self):
  g=Garage(1); self.assertTrue(g.reserve()); self.assertFalse(g.reserve())
 def test_invalid(self):
  with self.assertRaises(ValueError): Garage(0)
 def test_independent(self): self.assertEqual(Garage(2).available,2)
if __name__=='__main__': unittest.main()
