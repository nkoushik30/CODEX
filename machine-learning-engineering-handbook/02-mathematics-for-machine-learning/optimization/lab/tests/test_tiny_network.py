import unittest
import numpy as np
from tiny_network import binary_cross_entropy, loss_and_gradients, train_xor


class TinyNetworkTests(unittest.TestCase):
    def test_analytic_gradient_matches_finite_difference(self):
        x = np.array([[0.2, -0.4], [0.7, 0.1]])
        y = np.array([0.0, 1.0])
        weights = [np.array([[0.1, -0.2], [0.3, 0.25]]), np.array([[0.0, 0.1]]), np.array([[0.2], [-0.15]]), np.array([[0.05]])]
        _, gradients = loss_and_gradients(x, y, weights)
        epsilon = 1e-6
        for tensor_index, index in ((0, (1, 0)), (2, (0, 0)), (3, (0, 0))):
            original = weights[tensor_index][index]
            weights[tensor_index][index] = original + epsilon
            high = binary_cross_entropy(x, y, weights)
            weights[tensor_index][index] = original - epsilon
            low = binary_cross_entropy(x, y, weights)
            weights[tensor_index][index] = original
            numeric = (high - low) / (2 * epsilon)
            self.assertAlmostEqual(gradients[tensor_index][index], numeric, places=6)

    def test_training_learns_xor_and_restores_best_validation(self):
        result = train_xor(seed=7)
        self.assertLess(result.train_loss, 0.05)
        self.assertLess(result.validation_loss, 0.05)
        self.assertGreater(result.best_epoch, 0)
        self.assertLessEqual(abs(result.train_loss - result.validation_loss), 0.05)

    def test_rejects_invalid_dimensions(self):
        result = train_xor(seed=7, epochs=4, patience=2)
        with self.assertRaises(ValueError):
            binary_cross_entropy([[1, 2, 3]], [1], result.weights)


if __name__ == "__main__":
    unittest.main()
