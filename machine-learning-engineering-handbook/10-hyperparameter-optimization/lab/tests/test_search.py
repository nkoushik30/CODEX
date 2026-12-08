import unittest
from search import run_small_search

class SearchTests(unittest.TestCase):
    def test_search_is_bounded_and_returns_refit_estimator(self):
        params, score, estimator = run_small_search()
        self.assertIn(params['logisticregression__C'], [0.1, 1.0, 10.0])
        self.assertGreaterEqual(score, 0.0)
        self.assertLessEqual(score, 1.0)
        self.assertTrue(hasattr(estimator, 'predict'))
