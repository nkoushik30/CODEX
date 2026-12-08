import asyncio
import unittest
from advanced_features import async_labels, counted, multiplier, parse_feature, positives, running_sum, staged

class AdvancedTests(unittest.TestCase):
    def test_lazy_map_filter(self):
        self.assertEqual(list(positives((-1, 0, 3, 4))), [3, 4])

    def test_generator_prefix_and_return(self):
        stream = running_sum([2, 4, -1])
        self.assertEqual(next(stream), 2)
        self.assertEqual(list(stream), [6, 5])
        empty = running_sum([])
        with self.assertRaises(StopIteration) as stopped:
            next(empty)
        self.assertEqual(stopped.exception.value, 0)

    def test_closure_and_decorator_metadata(self):
        @counted
        def double(value):
            return multiplier(2)(value)
        self.assertEqual(double(3), 6)
        self.assertEqual(double.__name__, "double")

    def test_staging_rolls_back(self):
        values = ["known"]
        with self.assertRaisesRegex(ValueError, "bad"):
            with staged(values) as working:
                working.append("partial")
                raise ValueError("bad")
        self.assertEqual(values, ["known"])

    def test_staging_commits_normally(self):
        values = [1]
        with staged(values) as working:
            working.append(2)
        self.assertEqual(values, [1, 2])

    def test_regex_schema(self):
        self.assertEqual(parse_feature("TEMP=18.5"), ("TEMP", 18.5))
        for invalid in ("temp=4", "TEMP=nan", "TEMP=4\n", "TEMP=4=5"):
            self.assertIsNone(parse_feature(invalid))

    def test_async_coroutines(self):
        self.assertEqual(asyncio.run(async_labels((1, 2))), ["feature-1", "feature-2"])

if __name__ == "__main__":
    unittest.main()
