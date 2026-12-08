import unittest
from gini_split import best_split, gini


class GiniSplitTests(unittest.TestCase):
    def test_perfect_split(self):
        result=best_split([1,2,3,4],[0,0,1,1])
        self.assertEqual(result["threshold"],2.5); self.assertAlmostEqual(result["gain"],0.5)

    def test_constant_feature_has_no_split(self):
        self.assertIsNone(best_split([1,1,1],[0,1,0]))

    def test_rejects_invalid_data(self):
        with self.assertRaises(ValueError): gini([])
        with self.assertRaises(ValueError): best_split([1,float("inf")],[0,1])


if __name__ == "__main__": unittest.main()
