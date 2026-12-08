import unittest
from reliability import availability,independent_series
class ReliabilityTests(unittest.TestCase):
 def test_fraction(self): self.assertAlmostEqual(availability(999,1000),.999)
 def test_series(self): self.assertAlmostEqual(independent_series(.99,.99),.9801)
 def test_invalid(self):
  with self.assertRaises(ValueError): availability(2,1)
if __name__=='__main__': unittest.main()
