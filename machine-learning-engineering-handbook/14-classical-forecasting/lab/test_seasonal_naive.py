import unittest
from seasonal_naive import forecast
class SeasonalTests(unittest.TestCase):
    def test_repeat(self): self.assertEqual(forecast([1,2,3,4],2,5),[3,4,3,4,3])
    def test_short(self):
        with self.assertRaises(ValueError): forecast([1],2,1)
if __name__=='__main__': unittest.main()
