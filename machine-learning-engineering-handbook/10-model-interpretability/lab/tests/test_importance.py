import unittest
from sklearn.datasets import make_classification
from sklearn.ensemble import RandomForestClassifier
from importance import permutation_scores

class ImportanceTests(unittest.TestCase):
    def test_signal_feature_has_positive_importance_on_fixture(self):
        x, y = make_classification(n_samples=180, n_features=5, n_informative=2,
                                   n_redundant=0, random_state=4, shuffle=False)
        model = RandomForestClassifier(n_estimators=40, random_state=4).fit(x, y)
        means, stds = permutation_scores(model, x, y, repeats=3)
        self.assertEqual(len(means), 5)
        self.assertEqual(len(stds), 5)
        self.assertGreater(max(means), 0)
    def test_rejects_nonpositive_repeats(self):
        with self.assertRaises(ValueError): permutation_scores(None, [], [], repeats=0)
