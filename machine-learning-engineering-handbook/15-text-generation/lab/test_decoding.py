import unittest
from decoding import probabilities,greedy,within_context
class DecodeTests(unittest.TestCase):
    def test_softmax(self): self.assertAlmostEqual(sum(probabilities([1,2,3])),1)
    def test_greedy(self): self.assertEqual(greedy([.1,.8,.3]),1)
    def test_budget(self): self.assertFalse(within_context(90,20,100))
if __name__=='__main__': unittest.main()
