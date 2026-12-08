import unittest
from recommend import cosine,unseen
class RecommendTests(unittest.TestCase):
    def test_similarity(self): self.assertAlmostEqual(cosine([1,2],[2,4]),1)
    def test_filter_rank(self): self.assertEqual(unseen({'a':.8,'b':.9},{'a'}),[('b',.9)])
    def test_shape(self):
        with self.assertRaises(ValueError): cosine([1],[1,2])
if __name__=='__main__': unittest.main()
