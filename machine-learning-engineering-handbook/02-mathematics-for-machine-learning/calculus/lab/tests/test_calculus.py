import math
import unittest

from calculus import central_difference, gradient_descent, quadratic_gradient, quadratic_loss


class CalculusTests(unittest.TestCase):
    def test_analytic_gradient(self):
        self.assertEqual(quadratic_gradient([1.0, -2.0], [3.0, 4.0]), [-2.0, -6.0])

    def test_central_difference_against_analytic(self):
        self.assertTrue(math.isclose(central_difference(lambda x: x * x, 3.0), 6.0, abs_tol=1e-8))

    def test_gradient_descent_reduces_loss_and_converges(self):
        target = [2.0, -4.0]
        result = gradient_descent(target, rate=0.2, steps=70)
        self.assertLess(quadratic_loss(result, target), quadratic_loss([0.0, 0.0], target))
        for actual, expected in zip(result, target, strict=True):
            self.assertAlmostEqual(actual, expected, places=5)

    def test_shape_and_step_validation(self):
        with self.assertRaises(ValueError):
            quadratic_loss([1.0], [1.0, 2.0])
        with self.assertRaises(ValueError):
            central_difference(lambda x: x, 0.0, 0.0)


if __name__ == "__main__":
    unittest.main()
