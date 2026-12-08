import random
import unittest

from algorithms import breadth_first, lower_bound, merge_sort


class AlgorithmTests(unittest.TestCase):
    def test_sort_matches_reference(self):
        rng = random.Random(913)
        for _ in range(100):
            values = [rng.randrange(-30, 31) for _ in range(rng.randrange(40))]
            self.assertEqual(merge_sort(values), sorted(values))

    def test_lower_bound_duplicates_and_empty(self):
        self.assertEqual(lower_bound([1, 2, 2, 5], 2), 1)
        self.assertEqual(lower_bound([], 1), 0)

    def test_bfs_and_invalid_neighbor(self):
        self.assertEqual(breadth_first([[1], [2], [], [0]], 0), [0, 1, 2])
        with self.assertRaises(ValueError):
            breadth_first([[5]], 0)


if __name__ == "__main__":
    unittest.main()
