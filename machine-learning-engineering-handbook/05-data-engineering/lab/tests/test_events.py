import unittest
from events import summarize_events


class EventTests(unittest.TestCase):
    def test_idempotent_duplicate_and_deterministic_order(self):
        events = [{"event_id":"b","user_id":"u2","amount":3}, {"event_id":"a","user_id":"u1","amount":2}, {"event_id":"b","user_id":"u2","amount":3}]
        self.assertEqual(summarize_events(events), {"u1":2.0,"u2":3.0})

    def test_rejects_bad_contract(self):
        with self.assertRaises(ValueError): summarize_events([{"event_id":"x","user_id":"u"}])

    def test_rejects_missing_identity(self):
        with self.assertRaises(ValueError): summarize_events([{"user_id":"u","amount":1}])


if __name__ == "__main__": unittest.main()
