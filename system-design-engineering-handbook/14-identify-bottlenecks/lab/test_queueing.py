import unittest
from queueing import net_backlog_rate,drain_seconds
class QueueTests(unittest.TestCase):
    def test_growth_and_drain(self): self.assertEqual(net_backlog_rate(12,10),2); self.assertEqual(drain_seconds(100,8,10),50)
    def test_no_drain(self):
        with self.assertRaises(ValueError): drain_seconds(10,10,10)
if __name__=='__main__': unittest.main()
