import unittest
import numpy as np
from linear_model import fit_line


class LinearModelTests(unittest.TestCase):
    def test_recovers_known_line(self):
        x = np.linspace(-2, 2, 100); y = 3*x + 2
        w, b = fit_line(x, y, learning_rate=0.05, steps=2000)
        self.assertAlmostEqual(w, 3, places=5); self.assertAlmostEqual(b, 2, places=5)

    def test_rejects_nonfinite_or_misaligned_data(self):
        with self.assertRaises(ValueError): fit_line([1, 2], [1])
        with self.assertRaises(ValueError): fit_line([float("nan")], [1])

    def test_rejects_invalid_optimizer_settings(self):
        with self.assertRaises(ValueError): fit_line([1], [2], learning_rate=0)


if __name__ == "__main__": unittest.main()
