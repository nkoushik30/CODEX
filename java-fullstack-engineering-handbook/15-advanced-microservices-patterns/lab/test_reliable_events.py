import unittest
from reliable_events import LocalStore
class EventTests(unittest.TestCase):
    def test_atomic_intent_and_idempotency(self):
        s=LocalStore(); self.assertTrue(s.create('o1','paid','e1')); self.assertFalse(s.create('o1','paid','e2'))
        e=s.relay('e1'); self.assertTrue(s.consume(e)); self.assertFalse(s.consume(e)); self.assertEqual(s.effects,['paid'])
    def test_crash_before_mark_can_duplicate_publish(self):
        s=LocalStore(); s.create('o','x','e'); self.assertEqual(s.relay('e'),s.relay('e'))
if __name__=='__main__': unittest.main()
