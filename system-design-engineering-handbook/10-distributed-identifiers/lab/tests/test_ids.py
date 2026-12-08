import unittest
from ids import IdGenerator

class IdTests(unittest.TestCase):
    def test_unique_and_increasing_within_generator(self):
        gen = IdGenerator(3, worker_bits=3, sequence_bits=2)
        values = [gen.next_id(10) for _ in range(4)] + [gen.next_id(11)]
        self.assertEqual(len(set(values)), len(values))
        self.assertEqual(values, sorted(values))
    def test_sequence_overflow_and_clock_rollback(self):
        gen = IdGenerator(1, worker_bits=2, sequence_bits=1)
        gen.next_id(5); gen.next_id(5)
        with self.assertRaises(OverflowError): gen.next_id(5)
        with self.assertRaises(ValueError): gen.next_id(4)
    def test_worker_range(self):
        with self.assertRaises(ValueError): IdGenerator(4, worker_bits=2)
