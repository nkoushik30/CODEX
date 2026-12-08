import unittest
from decision_matrix import weighted_score
class MatrixTests(unittest.TestCase):
    def test_weighted_result(self): self.assertEqual(weighted_score(['ops','scale'],{'ops':2,'scale':1},{'ops':4,'scale':1}),3.0)
    def test_invalid_inputs(self):
        with self.assertRaises(ValueError): weighted_score(['a'],{'a':0},{'a':3})
        with self.assertRaises(ValueError): weighted_score(['a'],{'a':1},{'a':6})
if __name__=='__main__': unittest.main()
