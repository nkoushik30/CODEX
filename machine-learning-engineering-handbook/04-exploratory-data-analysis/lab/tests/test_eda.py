import unittest

import pandas as pd

from eda import profile


class EdaTests(unittest.TestCase):
    def test_profile_reports_quality_and_range(self):
        frame = pd.DataFrame({"id": [1, 1, 2], "value": [2.0, None, 8.0], "label": [0, 1, 1]})
        result = profile(frame, key="id")
        self.assertEqual(result["rows"], 3)
        self.assertEqual(result["duplicate_keys"], 1)
        self.assertEqual(result["missing"]["value"], 1)
        self.assertEqual(result["numeric_ranges"]["value"], (2.0, 8.0))

    def test_missing_key_column_rejected(self):
        with self.assertRaises(ValueError):
            profile(pd.DataFrame({"value": [1]}), key="id")

    def test_all_missing_numeric_is_omitted_from_range(self):
        result = profile(pd.DataFrame({"id": [1], "value": [None]}), key="id")
        self.assertNotIn("value", result["numeric_ranges"])


if __name__ == "__main__":
    unittest.main()
