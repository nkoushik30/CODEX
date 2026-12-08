import json
import unittest
from dataclasses import asdict
from decimal import Decimal

from examples.numeric_feature_batch import Batch, InvalidValue, Rejection, classify, demo, numeric_feature


class NumericFeatureTests(unittest.TestCase):
    def test_valid_builtin_values_and_exact_boundaries(self):
        for source, expected in ((0, 0.), (-1, -1.), (1.25, 1.25), (1_000_000, 1_000_000.), ("-1000000.0000", -1_000_000.)):
            with self.subTest(source=source):
                self.assertEqual(numeric_feature(source), expected)

    def test_decimal_grammar(self):
        self.assertEqual(numeric_feature("+00012.5000"), 12.5)
        for source in ("1e2", "3_000", " 5", "5.", ".5", "٣", "1.00001", "NaN", ""):
            with self.subTest(source=source), self.assertRaisesRegex(InvalidValue, "^invalid_decimal_text$"):
                numeric_feature(source)

    def test_unsupported_type(self):
        for source in (True, False, None, Decimal("2.0"), [1.0]):
            with self.subTest(source=source), self.assertRaisesRegex(InvalidValue, "^invalid_type$"):
                numeric_feature(source)

    def test_range_validated_before_float_conversion(self):
        for source in (10**500, "1000000.0001", -1_000_001., 1_000_001):
            with self.subTest(source=source), self.assertRaisesRegex(InvalidValue, "^out_of_range$"):
                numeric_feature(source)

    def test_nonfinite(self):
        for source in (float("nan"), float("inf"), -float("inf")):
            with self.subTest(source=source), self.assertRaisesRegex(InvalidValue, "^not_finite$"):
                numeric_feature(source)

    def test_order_and_indexing_through_generator(self):
        rows = iter(["bad", {"kind": "measurement", "value": 0}, {"kind": "heartbeat"},
                     {"kind": "measurement"}, {"kind": "unsupported", "value": 7},
                     {"kind": "measurement", "value": "-2.25"}, {"kind": "heartbeat", "value": 2}])
        self.assertEqual(classify(rows), Batch((0., -2.25), 1, (
            Rejection(1, "invalid_row"), Rejection(4, "invalid_fields"), Rejection(5, "unsupported_kind"),
            Rejection(7, "invalid_fields"),
        )))

    def test_empty_and_one_shot_input(self):
        rows = iter([{"kind": "heartbeat"}])
        self.assertEqual(classify(rows), Batch((), 1, ()))
        self.assertEqual(classify(rows), Batch((), 0, ()))

    def test_demo_conserves_rows_and_serializes_json(self):
        result = demo()
        self.assertEqual(len(result.samples) + len(result.rejected) + result.skipped_heartbeats, 5)
        self.assertEqual(json.loads(json.dumps(asdict(result), allow_nan=False))["samples"], [12.5, 0.0])
        self.assertEqual(result.rejected, (Rejection(4, "invalid_type"), Rejection(5, "not_finite")))
