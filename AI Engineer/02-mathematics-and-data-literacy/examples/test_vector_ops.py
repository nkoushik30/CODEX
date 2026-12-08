import unittest

from vector_ops import cosine_similarity, dot, l2_norm


class VectorOpsTests(unittest.TestCase):
    def test_dot(self):
        self.assertEqual(dot([1, 2], [3, 4]), 11)

    def test_l2_norm(self):
        self.assertEqual(l2_norm([3, 4]), 5)

    def test_cosine(self):
        self.assertAlmostEqual(cosine_similarity([1, 0], [1, 1]), 2 ** -0.5)

    def test_mismatched_dimensions_fail(self):
        with self.assertRaises(ValueError):
            dot([1], [1, 2])

    def test_zero_vector_cosine_fails(self):
        with self.assertRaises(ValueError):
            cosine_similarity([0, 0], [1, 0])


if __name__ == "__main__":
    unittest.main()
