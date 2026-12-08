import unittest
import numpy as np
from regression import regression_metrics, regression_models


class RegressionTests(unittest.TestCase):
    def test_metrics_known_values(self):
        self.assertEqual(regression_metrics([1, 3], [2, 1]), {"mae":1.5, "rmse":float(np.sqrt(2.5))})

    def test_models_fit_known_signal(self):
        x = np.arange(20, dtype=float).reshape(-1, 1); y = 2*x[:, 0] + 1
        model = regression_models()["ols"].fit(x, y)
        self.assertTrue(np.allclose(model.predict(x), y, atol=1e-9))

    def test_rejects_bad_metrics_and_alpha(self):
        with self.assertRaises(ValueError): regression_metrics([1, 2], [1])
        with self.assertRaises(ValueError): regression_models(-1)


if __name__ == "__main__": unittest.main()
