import unittest
from validation import forward_folds

class ForwardFoldTests(unittest.TestCase):
    def test_train_precedes_validation_and_expands(self):
        folds = forward_folds(range(12), n_splits=3)
        self.assertEqual(len(folds), 3)
        for train, valid in folds:
            self.assertLess(max(train), min(valid))
        self.assertLess(len(folds[0][0]), len(folds[-1][0]))
    def test_gap_excludes_rows(self):
        for train, valid in forward_folds(range(10), n_splits=2, gap=2):
            self.assertEqual(min(valid) - max(train), 3)
    def test_invalid_inputs(self):
        with self.assertRaises(ValueError): forward_folds([1, 3, 2], n_splits=2)
        with self.assertRaises(ValueError): forward_folds(range(5), n_splits=1)
