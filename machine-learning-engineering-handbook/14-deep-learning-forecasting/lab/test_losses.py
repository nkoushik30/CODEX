import unittest
from losses import mae,pinball
class LossTests(unittest.TestCase):
    def test_mae(self): self.assertEqual(mae([1,3],[2,1]),1.5)
    def test_pinball(self): self.assertEqual(pinball([2],[1],.5),.5)
    def test_bad_quantile(self):
        with self.assertRaises(ValueError): pinball([1],[1],1)
if __name__=='__main__': unittest.main()
