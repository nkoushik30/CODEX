import unittest
import numpy as np
from numpy_linear_algebra import batch_linear, cosine_similarity, low_rank_reconstruction, solve_system


class NumpyLinearAlgebraTests(unittest.TestCase):
    def test_solve_and_residual(self):
        matrix = np.array([[3.0, 1.0], [1.0, 2.0]])
        target = np.array([9.0, 8.0])
        solution = solve_system(matrix, target)
        np.testing.assert_allclose(matrix @ solution, target, atol=1e-12)

    def test_solve_rejects_shape_mismatch(self):
        with self.assertRaises(ValueError):
            solve_system([[1, 2, 3], [4, 5, 6]], [1, 2])

    def test_cosine_similarity(self):
        self.assertAlmostEqual(cosine_similarity([1, 0], [4, 0]), 1.0)

    def test_cosine_rejects_zero_norm(self):
        with self.assertRaises(ValueError):
            cosine_similarity([0, 0], [1, 1])

    def test_rank_one_svd_reconstructs_rank_one_matrix(self):
        matrix = np.array([[1.0, 2.0], [2.0, 4.0], [-1.0, -2.0]])
        np.testing.assert_allclose(low_rank_reconstruction(matrix, 1), matrix, atol=1e-12)

    def test_rank_validation(self):
        with self.assertRaises(ValueError):
            low_rank_reconstruction([[1, 2]], 2)

    def test_batched_linear_transform_broadcasts_bias(self):
        result = batch_linear([[1, 2], [3, 4]], [[1, 0, -1], [0, 1, 1]], [10, 20, 30])
        np.testing.assert_allclose(result, [[11, 22, 31], [13, 24, 31]])

    def test_batched_linear_rejects_wrong_feature_axis(self):
        with self.assertRaises(ValueError):
            batch_linear([[1, 2, 3]], [[1, 0], [0, 1]], [0, 0])
