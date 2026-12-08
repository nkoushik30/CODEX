import unittest
from toil import annual_hours
class ToilTests(unittest.TestCase):
 def test_hours(self): self.assertEqual(annual_hours(2,30),52)
 def test_zero(self): self.assertEqual(annual_hours(0,10),0)
 def test_invalid(self):
  with self.assertRaises(ValueError): annual_hours(-1,10)
if __name__=='__main__': unittest.main()
