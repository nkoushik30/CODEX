import unittest
from forecasting import chronological_split,mae
class ForecastTests(unittest.TestCase):
    def test_split(self): self.assertEqual(chronological_split([1,2,3],2),([1,2],[3]))
    def test_mae(self): self.assertEqual(mae([1,3],[2,1]),1.5)
    def test_bad_cutoff(self):
        with self.assertRaises(ValueError): chronological_split([1],1)
if __name__=='__main__': unittest.main()
