import unittest
import numpy as np
from classification import baseline, confusion_counts


class ClassificationTests(unittest.TestCase):
    def test_confusion_counts(self):
        self.assertEqual(confusion_counts([1,1,0,0],[1,0,1,0]), {"tp":1,"fp":1,"tn":1,"fn":1})

    def test_baseline_fits_separable_data(self):
        x=np.array([[-2],[-1],[1],[2]],float); y=np.array([0,0,1,1])
        model=baseline().fit(x,y)
        self.assertEqual(model.predict(x).tolist(), y.tolist())

    def test_rejects_invalid_inputs(self):
        with self.assertRaises(ValueError): confusion_counts([0,2],[0,1])
        with self.assertRaises(ValueError): confusion_counts([0,1],[0])


if __name__ == "__main__": unittest.main()
