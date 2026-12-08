import unittest

import numpy as np

from array_ops import center_features, row_norms


class ArrayOpsTests(unittest.TestCase):
    def test_broadcast_centering_by_feature(self):
        centered, mean = center_features(np.array([[1.0, 10.0], [3.0, 14.0]]))
        np.testing.assert_allclose(mean, [[2.0, 12.0]])
        np.testing.assert_allclose(centered, [[-1.0, -2.0], [1.0, 2.0]])

    def test_row_axis_and_view_copy_behavior(self):
        values = np.arange(6).reshape(2, 3)
        self.assertEqual(row_norms(values).shape, (2,))
        view = values[:, :1]
        copy = values[:, [0]]
        self.assertTrue(np.shares_memory(values, view))
        self.assertFalse(np.shares_memory(values, copy))

    def test_invalid_shape_and_nonfinite(self):
        with self.assertRaises(ValueError):
            center_features(np.array([1.0, 2.0]))
        with self.assertRaises(ValueError):
            center_features(np.array([[float("nan")]]))


if __name__ == "__main__":
    unittest.main()
