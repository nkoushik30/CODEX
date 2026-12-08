import unittest
from linear_algebra import dot, matvec, transpose
class LinearAlgebraTests(unittest.TestCase):
    def test_dot(self): self.assertEqual(dot((1, 2), (3, 4)), 11)
    def test_matvec(self): self.assertEqual(matvec(((1, 3), (2, -2)), (2, -1)), (-1, 6))
    def test_transpose(self): self.assertEqual(transpose(((1, 2, 3), (4, 5, 6))), ((1, 4), (2, 5), (3, 6)))
    def test_shape_errors(self):
        with self.assertRaises(ValueError): dot((1,), (1, 2))
        with self.assertRaises(ValueError): matvec(((1, 2),), (1,))
        with self.assertRaises(ValueError): transpose(((1,), ()))
if __name__ == "__main__": unittest.main()
