import unittest
from neuron import loss_and_gradients

class NeuronTests(unittest.TestCase):
    def test_analytic_weight_gradient_matches_finite_difference(self):
        w, b, x, y = [0.2, -0.4], 0.1, [1.5, 0.5], 1
        _, grad, _ = loss_and_gradients(w, b, x, y)
        eps = 1e-6
        for i in range(len(w)):
            left, right = w[:], w[:]
            left[i] -= eps; right[i] += eps
            l1 = loss_and_gradients(left, b, x, y)[0]
            l2 = loss_and_gradients(right, b, x, y)[0]
            self.assertAlmostEqual(grad[i], (l2-l1)/(2*eps), places=5)
    def test_rejects_shape_or_label(self):
        with self.assertRaises(ValueError): loss_and_gradients([1], 0, [1,2], 1)
        with self.assertRaises(ValueError): loss_and_gradients([1], 0, [1], 2)
