import unittest
from queue import InMemoryQueue

class QueueTests(unittest.TestCase):
    def test_unacked_delivery_can_repeat(self):
        q = InMemoryQueue(); mid = q.publish({'x': 1})
        self.assertEqual(q.deliver(mid), q.deliver(mid))
    def test_ack_removes_message(self):
        q = InMemoryQueue(); mid = q.publish('event')
        self.assertTrue(q.acknowledge(mid))
        self.assertFalse(q.acknowledge(mid))
        with self.assertRaises(KeyError): q.deliver(mid)
    def test_ids_increase(self):
        q = InMemoryQueue()
        self.assertLess(q.publish(1), q.publish(2))
