import unittest
from estimate import fanout_writes,estimate_storage
class EstimateTests(unittest.TestCase):
 def test_fanout(self): self.assertEqual(fanout_writes(2,100),200)
 def test_storage(self): self.assertEqual(estimate_storage(10,5,2),100)
 def test_invalid(self):
  with self.assertRaises(ValueError): fanout_writes(-1,1)
if __name__=='__main__': unittest.main()
