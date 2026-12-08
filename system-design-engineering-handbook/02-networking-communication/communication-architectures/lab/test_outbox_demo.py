import sqlite3
import tempfile
import unittest
from pathlib import Path
from outbox_demo import apply_once, create_order, dispatch_one, initialize, pending_events, read_projection


class OutboxTests(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.path = str(Path(self.temp.name) / "events.db")
        initialize(self.path)

    def tearDown(self): self.temp.cleanup()

    def test_order_and_event_commit_together(self):
        with sqlite3.connect(self.path) as db:
            db.execute("CREATE TRIGGER reject_event BEFORE INSERT ON outbox BEGIN SELECT RAISE(ABORT, 'blocked'); END")
        with self.assertRaises(sqlite3.IntegrityError): create_order(self.path, "o-1", 1250)
        with sqlite3.connect(self.path) as db:
            self.assertEqual(db.execute("SELECT count(*) FROM orders").fetchone()[0], 0)
            self.assertEqual(db.execute("SELECT count(*) FROM outbox").fetchone()[0], 0)

    def test_dispatch_and_duplicate_delivery_apply_once(self):
        event_id = create_order(self.path, "o-2", 500)
        [(pending_id, payload)] = pending_events(self.path)
        self.assertEqual(event_id, pending_id)
        self.assertTrue(dispatch_one(self.path, event_id, payload))
        self.assertFalse(dispatch_one(self.path, event_id, payload))
        self.assertEqual(read_projection(self.path), [("o-2", 500)])
        self.assertEqual(pending_events(self.path), [])

    def test_crash_before_mark_is_safe_to_redeliver(self):
        event_id = create_order(self.path, "o-3", 750)
        [(pending_id, payload)] = pending_events(self.path)
        self.assertTrue(dispatch_one(self.path, pending_id, payload, mark=False))
        self.assertEqual(len(pending_events(self.path)), 1)
        self.assertFalse(dispatch_one(self.path, event_id, payload))
        self.assertEqual(read_projection(self.path), [("o-3", 750)])

    def test_failed_consumer_transaction_rolls_back_deduplication(self):
        event_id = create_order(self.path, "o-4", 900)
        [(pending_id, payload)] = pending_events(self.path)
        with self.assertRaises(RuntimeError): apply_once(self.path, pending_id, payload, fail_after_inbox=True)
        self.assertTrue(apply_once(self.path, event_id, payload))
        self.assertEqual(read_projection(self.path), [("o-4", 900)])

    def test_invalid_order_rejected_before_write(self):
        with self.assertRaises(ValueError): create_order(self.path, "", 10)
        self.assertEqual(pending_events(self.path), [])


if __name__ == "__main__": unittest.main()
