import unittest
from metrics import recall_at_k,cosine
class RetrievalTests(unittest.TestCase):
 def test_recall(self): self.assertEqual(recall_at_k(['a','x','b'],{'a','b'},2),.5)
 def test_cosine(self): self.assertAlmostEqual(cosine([1,0],[1,1]),2**-.5)
 def test_invalid(self):
  with self.assertRaises(ValueError): recall_at_k([],set(),1)
if __name__=='__main__': unittest.main()
