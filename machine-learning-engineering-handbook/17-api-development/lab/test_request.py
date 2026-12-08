import unittest
from request import validate_vector
class RequestTests(unittest.TestCase):
 def test_valid(self): self.assertTrue(validate_vector([0,1],2,0,1))
 def test_dimension(self):
  with self.assertRaises(ValueError): validate_vector([1],2,0,1)
 def test_nonfinite(self):
  with self.assertRaises(ValueError): validate_vector([float('nan')],1,0,1)
if __name__=='__main__': unittest.main()
