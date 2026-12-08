import unittest
from metrics import regression_metrics,pinball_loss


class MetricTests(unittest.TestCase):
    def test_known_values(self):
        m=regression_metrics([1,3],[2,1]); self.assertEqual(m["mae"],1.5); self.assertAlmostEqual(m["rmse"],(2.5)**0.5); self.assertAlmostEqual(m["r2"],-1.5)
    def test_pinball_loss(self): self.assertAlmostEqual(pinball_loss([0,2],[1,1],0.5),0.5)
    def test_constant_target_and_invalid_vectors(self):
        self.assertEqual(regression_metrics([2,2],[2,2])["r2"],1.0)
        with self.assertRaises(ValueError): regression_metrics([1],[float("nan")])
        with self.assertRaises(ValueError): pinball_loss([1],[1],1)


if __name__ == "__main__": unittest.main()
