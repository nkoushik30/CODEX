import threading
import unittest

from ledger import IdempotentLedger


class LedgerTests(unittest.TestCase):
    def test_duplicate_is_idempotent(self):
        ledger = IdempotentLedger()
        self.assertTrue(ledger.apply("op", 5))
        self.assertFalse(ledger.apply("op", 5))
        self.assertEqual(ledger.balance, 5)

    def test_concurrent_unique_operations(self):
        ledger = IdempotentLedger()
        threads = [threading.Thread(target=ledger.apply, args=(f"op-{i}", 1)) for i in range(500)]
        for thread in threads:
            thread.start()
        for thread in threads:
            thread.join(timeout=2)
        self.assertTrue(all(not thread.is_alive() for thread in threads))
        self.assertEqual(ledger.balance, 500)

    def test_empty_operation_rejected(self):
        with self.assertRaises(ValueError):
            IdempotentLedger().apply("", 1)


if __name__ == "__main__":
    unittest.main()
