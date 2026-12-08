import unittest
import numpy as np
from sklearn.datasets import make_classification
from ensembles import candidate_models


class EnsembleTests(unittest.TestCase):
    def test_candidates_fit_and_predict(self):
        x,y=make_classification(n_samples=100,n_features=6,n_informative=3,random_state=4)
        for model in candidate_models().values():
            model.fit(x[:80],y[:80]); pred=model.predict(x[80:])
            self.assertEqual(pred.shape,(20,))
            self.assertTrue(set(np.unique(pred)).issubset({0,1}))

    def test_candidate_names_stable(self):
        self.assertEqual(set(candidate_models()),{"forest","boosting"})


if __name__ == "__main__": unittest.main()
