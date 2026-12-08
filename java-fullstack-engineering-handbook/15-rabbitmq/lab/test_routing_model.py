import unittest
from routing_model import topic_matches, Delivery
class RoutingTests(unittest.TestCase):
    def test_topic_wildcards(self):
        self.assertTrue(topic_matches('orders.*.created','orders.eu.created'))
        self.assertTrue(topic_matches('orders.#','orders.created'))
        self.assertFalse(topic_matches('orders.*.created','orders.created'))
    def test_ack_boundary(self):
        d=Delivery(); d.deliver(); self.assertTrue(d.redeliver()); d.ack(); self.assertFalse(d.redeliver())
if __name__=='__main__': unittest.main()
