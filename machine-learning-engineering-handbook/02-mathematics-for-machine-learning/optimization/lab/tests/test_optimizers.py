import unittest

from optimizers import gradient_descent, momentum


class OptimizerTests(unittest.TestCase):
    def test_gradient_descent_converges(self):
        self.assertAlmostEqual(gradient_descent(3.0, rate=0.2, steps=60), 3.0, places=5)

    def test_momentum_improves_quadratic_objective(self):
        result = momentum(-2.0, rate=0.1, beta=0.8, steps=120)
        self.assertAlmostEqual(result, -2.0, places=4)

    def test_invalid_optimizer_arguments(self):
        with self.assertRaises(ValueError):
            gradient_descent(1.0, rate=0.0, steps=2)
        with self.assertRaises(ValueError):
            momentum(1.0, rate=0.1, beta=1.0, steps=2)


if __name__ == "__main__":
    unittest.main()
