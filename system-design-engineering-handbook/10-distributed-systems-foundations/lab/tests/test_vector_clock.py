import unittest
from vector_clock import increment, merge, relation

class VectorClockTests(unittest.TestCase):
    def test_increment_and_causality(self):
        a = increment({}, 'a')
        b = increment(a, 'a')
        self.assertEqual(relation(a, b), 'before')
        self.assertEqual(relation(b, a), 'after')
    def test_independent_events_are_concurrent_and_merge(self):
        a, b = increment({}, 'a'), increment({}, 'b')
        self.assertEqual(relation(a, b), 'concurrent')
        joined = merge(a, b)
        self.assertEqual(joined, {'a': 1, 'b': 1})
        self.assertEqual(relation(a, joined), 'before')
    def test_equal_missing_components_and_invalid_node(self):
        self.assertEqual(relation({'a': 1}, {'a': 1, 'b': 0}), 'equal')
        with self.assertRaises(ValueError): increment({}, '')
