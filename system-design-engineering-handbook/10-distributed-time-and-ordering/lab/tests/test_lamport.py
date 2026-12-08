import unittest
from lamport import LamportClock

class LamportTests(unittest.TestCase):
    def test_tick_and_receive_preserve_causal_order(self):
        a = LamportClock('a'); sent = a.tick()
        b = LamportClock('b'); received = b.receive(sent)
        self.assertGreater(received, sent)
    def test_tie_break_is_deterministic(self):
        a, b = LamportClock('a'), LamportClock('b')
        a.tick(); b.tick()
        self.assertLess(a.order_key(), b.order_key())
    def test_rejects_invalid_input(self):
        with self.assertRaises(ValueError): LamportClock('')
        with self.assertRaises(ValueError): LamportClock('x').receive(-1)
