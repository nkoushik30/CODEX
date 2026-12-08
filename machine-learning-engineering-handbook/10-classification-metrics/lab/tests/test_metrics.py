import unittest
from metrics import classification_metrics


class ClassificationMetricTests(unittest.TestCase):
    def test_known_confusion(self):
        m=classification_metrics([1,1,0,0],[1,0,1,0])
        self.assertEqual([m[k] for k in ("tp","fp","tn","fn")],[1,1,1,1])
        self.assertEqual(m["precision"],0.5); self.assertEqual(m["recall"],0.5); self.assertEqual(m["balanced_accuracy"],0.5)
    def test_no_predicted_positives(self):
        m=classification_metrics([1,0],[0,0]); self.assertEqual(m["precision"],0); self.assertEqual(m["recall"],0)
    def test_rejects_bad_input(self):
        with self.assertRaises(ValueError): classification_metrics([0,2],[0,1])


if __name__ == "__main__": unittest.main()
