import unittest
import numpy as np
from losses import binary_cross_entropy_logits, huber

class LossTests(unittest.TestCase):
    def test_bce_logits_known_values_and_extremes(self):
        values = binary_cross_entropy_logits([0, 1000, -1000], [1, 1, 0])
        self.assertAlmostEqual(values[0], np.log(2))
        self.assertTrue(np.isfinite(values).all())
    def test_huber_quadratic_and_linear_regions(self):
        np.testing.assert_allclose(huber([0.5, 2], [0, 0], delta=1), [0.125, 1.5])
    def test_rejects_bad_shapes_or_delta(self):
        with self.assertRaises(ValueError): binary_cross_entropy_logits([0], [0, 1])
        with self.assertRaises(ValueError): huber([0], [0], delta=0)
