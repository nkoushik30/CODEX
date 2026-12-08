import unittest

import pandas as pd

from data_pipeline import attach_segments, user_totals, validate_events


class PandasPipelineTests(unittest.TestCase):
    def setUp(self):
        self.events = pd.DataFrame({"event_id": [1, 2, 3], "user_id": ["a", "a", "b"], "amount": [2.0, 3.0, 4.0]})

    def test_schema_copy_and_grouped_totals(self):
        clean = validate_events(self.events)
        self.assertEqual(list(clean.columns), ["event_id", "user_id", "amount"])
        self.assertEqual(self.events.shape[1], 3)
        totals = user_totals(self.events).set_index("user_id")["amount"].to_dict()
        self.assertEqual(totals, {"a": 5.0, "b": 4.0})

    def test_many_to_one_join_preserves_rows(self):
        users = pd.DataFrame({"user_id": ["a", "b"], "segment": ["x", "y"]})
        merged = attach_segments(self.events, users)
        self.assertEqual(len(merged), len(self.events))

    def test_invalid_duplicate_and_negative_rejected(self):
        duplicate = pd.concat([self.events, self.events.iloc[[0]]], ignore_index=True)
        with self.assertRaises(ValueError):
            validate_events(duplicate)
        bad = self.events.copy()
        bad.loc[0, "amount"] = -1
        with self.assertRaises(ValueError):
            validate_events(bad)


if __name__ == "__main__":
    unittest.main()
