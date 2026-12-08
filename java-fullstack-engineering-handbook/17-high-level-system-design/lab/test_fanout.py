import unittest
from fanout import downstream_qps
class FanoutTests(unittest.TestCase):
    def test_fanout(self): self.assertEqual(downstream_qps(100,4,1.2),480)
    def test_invalid(self):
        with self.assertRaises(ValueError): downstream_qps(1,2,0)
if __name__=='__main__': unittest.main()
