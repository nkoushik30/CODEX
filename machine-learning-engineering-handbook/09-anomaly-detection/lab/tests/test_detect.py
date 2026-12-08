import unittest
import numpy as np
from detect import detector


class AnomalyTests(unittest.TestCase):
    def test_scores_rank_far_point_as_more_anomalous(self):
        x=np.array([[0,0],[.1,0],[0,.1],[-.1,0],[0,-.1],[8,8]],float)
        model=detector().fit(x[:5]); scores=model.decision_function(x)
        self.assertLess(scores[-1],float(np.mean(scores[:-1])))

    def test_invalid_contamination(self):
        with self.assertRaises(ValueError): detector(0)


if __name__ == "__main__": unittest.main()
