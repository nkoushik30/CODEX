import unittest

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt

from plots import feature_histogram


class PlotTests(unittest.TestCase):
    def test_histogram_labels_and_bars(self):
        ax = feature_histogram([1, 1, 2, 3], feature_name="latency", bins=3)
        self.assertEqual(ax.get_xlabel(), "latency")
        self.assertEqual(ax.get_ylabel(), "Count")
        self.assertEqual(ax.get_title(), "Distribution of latency")
        self.assertEqual(len(ax.patches), 3)
        plt.close(ax.figure)

    def test_nonfinite_or_empty_data_rejected(self):
        with self.assertRaises(ValueError):
            feature_histogram([], feature_name="x")
        with self.assertRaises(ValueError):
            feature_histogram([float("inf")], feature_name="x")


if __name__ == "__main__":
    unittest.main()
