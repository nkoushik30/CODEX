import unittest
from round_robin import RoundRobin


class RoundRobinTests(unittest.TestCase):
    def test_balances_and_skips_unhealthy(self):
        lb=RoundRobin(["a","b"]); self.assertEqual([lb.next(),lb.next(),lb.next()], ["a","b","a"])
        lb.set_healthy("a",False); self.assertEqual(lb.next(),"b")
    def test_no_healthy_backend(self):
        lb=RoundRobin(["a"]); lb.set_healthy("a",False)
        with self.assertRaises(RuntimeError): lb.next()
    def test_unknown_node(self):
        with self.assertRaises(ValueError): RoundRobin([])


if __name__ == "__main__": unittest.main()
