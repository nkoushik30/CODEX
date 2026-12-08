import unittest
import numpy as np
from activations import sigmoid, tanh, relu, softmax

class ActivationTests(unittest.TestCase):
    def test_scalar_functions(self):
        np.testing.assert_allclose(sigmoid([0]), [0.5])
        np.testing.assert_allclose(tanh([0]), [0.0])
        np.testing.assert_allclose(relu([-2, 0, 3]), [0, 0, 3])
    def test_softmax_stable_and_normalized(self):
        result = softmax([[1000, 1001], [0, 0]])
        np.testing.assert_allclose(result.sum(axis=1), [1, 1])
        self.assertTrue(np.isfinite(result).all())
    def test_rejects_invalid_logits(self):
        with self.assertRaises(ValueError): softmax([float('nan')])
