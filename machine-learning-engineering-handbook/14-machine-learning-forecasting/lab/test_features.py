import unittest
from features import lag_features,require_known_future
class FeatureTests(unittest.TestCase):
    def test_origin(self): self.assertEqual(lag_features([10,20,30],3,[1,2]),{'lag_1':30,'lag_2':20})
    def test_future(self): self.assertEqual(require_known_future([1,2,3],1,2),[2,3])
    def test_missing_lag(self):
        with self.assertRaises(ValueError): lag_features([1],1,[2])
if __name__=='__main__': unittest.main()
