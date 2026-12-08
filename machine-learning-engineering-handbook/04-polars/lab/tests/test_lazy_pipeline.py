import unittest

try:
    import polars as pl
except ImportError:
    pl = None

if pl is not None:
    from lazy_pipeline import totals_by_user
else:
    totals_by_user = None


@unittest.skipIf(pl is None, "Install the course-pinned Polars dependency to run this suite")
class PolarsPipelineTests(unittest.TestCase):
    def test_lazy_grouped_pipeline(self):
        frame = pl.DataFrame({"event_id": [1, 2, 3], "user_id": ["b", "a", "a"], "amount": [4, 2, 3]})
        result = totals_by_user(frame)
        self.assertEqual(result.to_dict(as_series=False), {"user_id": ["a", "b"], "total_amount": [5, 4]})

    def test_duplicate_key_rejected(self):
        frame = pl.DataFrame({"event_id": [1, 1], "user_id": ["a", "a"], "amount": [2, 3]})
        with self.assertRaises(ValueError):
            totals_by_user(frame)


if __name__ == "__main__":
    unittest.main()
