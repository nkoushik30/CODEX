import unittest
from embedding_math import cosine,table_bytes
class EmbeddingTests(unittest.TestCase):
    def test_cosine(self): self.assertAlmostEqual(cosine([1,0],[2,0]),1)
    def test_memory(self): self.assertEqual(table_bytes(1000,100,4),400000)
    def test_zero_vector(self):
        with self.assertRaises(ValueError): cosine([0],[1])
if __name__=='__main__': unittest.main()
