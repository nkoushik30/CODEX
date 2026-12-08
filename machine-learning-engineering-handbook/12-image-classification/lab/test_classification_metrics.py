import unittest
from classification_metrics import confusion_matrix, macro_f1, threshold_decision
class MetricsTests(unittest.TestCase):
    def test_confusion_and_macro_f1(self):
        m=confusion_matrix(['cat','cat','dog'],['cat','dog','dog'],['cat','dog'])
        self.assertEqual(m,[[1,1],[0,1]])
        self.assertAlmostEqual(macro_f1(m),2/3)
    def test_threshold_boundary(self): self.assertTrue(threshold_decision(.7,.7))
    def test_bad_inputs(self):
        with self.assertRaises(ValueError): confusion_matrix(['a'],[],['a'])
        with self.assertRaises(ValueError): macro_f1([[1,0]])
if __name__=='__main__': unittest.main()
