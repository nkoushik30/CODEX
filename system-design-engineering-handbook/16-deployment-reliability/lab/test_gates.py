import unittest
from gates import promote
class GateTests(unittest.TestCase):
 def test_pass(self): self.assertTrue(promote(.001,100,.9,True,dict(error_rate=.01,latency_ms=200,quality=.8)))
 def test_safety_blocks(self): self.assertFalse(promote(0,1,1,False,dict(error_rate=.01,latency_ms=200,quality=.8)))
 def test_invalid(self):
  with self.assertRaises(ValueError): promote(2,1,1,True,dict(error_rate=.1,latency_ms=1,quality=.5))
if __name__=='__main__': unittest.main()
