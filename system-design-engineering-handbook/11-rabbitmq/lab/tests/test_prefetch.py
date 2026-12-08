import unittest
from prefetch import DeliveryWindow

class PrefetchTests(unittest.TestCase):
    def test_enforces_window_until_ack(self):
        window = DeliveryWindow(2)
        self.assertTrue(window.deliver(1)); self.assertTrue(window.deliver(2))
        self.assertFalse(window.deliver(3))
        self.assertTrue(window.acknowledge(1)); self.assertTrue(window.deliver(3))
    def test_duplicate_and_unknown_ack(self):
        window = DeliveryWindow(1)
        self.assertTrue(window.deliver('a')); self.assertFalse(window.deliver('a'))
        self.assertFalse(window.acknowledge('b'))
    def test_rejects_invalid_prefetch(self):
        with self.assertRaises(ValueError): DeliveryWindow(0)
