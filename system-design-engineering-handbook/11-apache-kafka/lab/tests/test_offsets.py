import unittest
from offsets import commit_offset, partition_for

class KafkaHelperTests(unittest.TestCase):
    def test_commit_after_processed_record(self):
        self.assertEqual(commit_offset(4, 6), 7)
        self.assertEqual(commit_offset(7, 3), 7)
    def test_key_partition_is_stable(self):
        self.assertEqual(partition_for(b'customer-3', 8), partition_for(b'customer-3', 8))
        self.assertGreaterEqual(partition_for(b'customer-3', 8), 0)
    def test_rejects_invalid_input(self):
        with self.assertRaises(ValueError): commit_offset(-1, 0)
        with self.assertRaises(ValueError): partition_for(b'', 3)
