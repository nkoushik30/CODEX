import unittest
from sklearn.datasets import make_classification
from sklearn.model_selection import cross_val_score, StratifiedKFold
from compare import candidates


class ComparisonTests(unittest.TestCase):
    def test_candidates_fit_on_same_cv(self):
        x,y=make_classification(n_samples=90,n_features=6,n_informative=3,random_state=5)
        cv=StratifiedKFold(3,shuffle=True,random_state=5)
        scores={name:cross_val_score(model,x,y,cv=cv,scoring="roc_auc") for name,model in candidates().items()}
        self.assertEqual(set(scores),{"logistic","forest","hist_gradient","rbf_svm"})
        self.assertTrue(all(len(v)==3 for v in scores.values()))

    def test_candidate_factory_is_repeatable(self):
        self.assertEqual(set(candidates()),set(candidates()))


if __name__ == "__main__": unittest.main()
