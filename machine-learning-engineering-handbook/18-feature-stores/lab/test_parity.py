import unittest
from parity import compare_features
class ParityTests(unittest.TestCase):
 def test_equal(self): self.assertTrue(all(compare_features({'x':1},{'x':1}).values()))
 def test_skew(self): self.assertFalse(compare_features({'x':1},{'x':2})['x'])
 def test_schema(self):
  with self.assertRaises(ValueError): compare_features({'x':1},{'y':1})
if __name__=='__main__': unittest.main()
