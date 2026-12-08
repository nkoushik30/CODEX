import unittest
from pricing import calculate,regular,member_discount
class StrategyTests(unittest.TestCase):
    def test_strategies(self): self.assertEqual(calculate(100,regular),100); self.assertEqual(calculate(100,member_discount),90)
    def test_invalid(self):
        with self.assertRaises(ValueError): calculate(-1,regular)
if __name__=='__main__': unittest.main()
