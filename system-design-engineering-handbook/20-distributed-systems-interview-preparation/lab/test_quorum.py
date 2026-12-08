import unittest
from quorum import quorum_intersects
class QuorumTests(unittest.TestCase):
 def test_intersects(self): self.assertTrue(quorum_intersects(3,2,2))
 def test_disjoint_possible(self): self.assertFalse(quorum_intersects(5,2,2))
 def test_invalid(self):
  with self.assertRaises(ValueError): quorum_intersects(3,4,1)
if __name__=='__main__': unittest.main()
