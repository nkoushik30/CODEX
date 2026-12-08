import unittest

from examples.feature_collections import Row, copy_demo, deduplicate, freeze_row, label_counts, named_features, project, vocabulary


def sample(sample_id="A-1", label="walk", features=None):
    return {"id": sample_id, "label": label, "features": [1, 2, 3] if features is None else features}


class CollectionChecks(unittest.TestCase):
    def test_frozen_values_not_shared_with_caller(self):
        raw = sample()
        row = freeze_row(raw)
        raw["features"][0] = 42
        self.assertEqual(row, Row("A-1", "walk", (1., 2., 3.)))

    def test_strict_fields_and_types(self):
        for item in ([1, 2], {**sample(), "unknown": True}, sample(sample_id="unknown"), sample(label=" "),
                     sample(features=[]), sample(features=[True]), sample(features=[float("nan")]),
                     sample(features=[float("inf")]), sample(features=[10**500]), sample(features=[0]*65)):
            with self.subTest(item=repr(item)[:60]), self.assertRaises(ValueError):
                freeze_row(item)

    def test_dedup_first_order_and_structural_equality(self):
        rows = deduplicate(iter([sample("B-1"), sample("A-1", "rest"), sample("B-1")]))
        self.assertEqual([row.sample_id for row in rows], ["B-1", "A-1"])
        self.assertEqual([row.label for row in rows], ["walk", "rest"])

    def test_conflicting_duplicates_rejected(self):
        with self.assertRaisesRegex(ValueError, "conflicting sample id"):
            deduplicate([sample(), sample(label="rest")])

    def test_counts_and_vocabulary_sorted(self):
        rows = deduplicate([sample("C-1"), sample("B-1", "rest"), sample("A-1")])
        self.assertEqual(list(label_counts(rows).items()), [("rest", 1), ("walk", 2)])
        self.assertEqual(list(vocabulary(rows).items()), [("rest", 0), ("walk", 1)])
        self.assertEqual(vocabulary([]), {})

    def test_slice_projection_and_empty_rejection(self):
        row = freeze_row(sample())
        self.assertEqual(project(row, slice(None, None, -1)).features, (3., 2., 1.))
        self.assertEqual(project(row, slice(0, None, 2)).features, (1., 3.))
        with self.assertRaisesRegex(ValueError, "selects no features"):
            project(row, slice(99, None))
        with self.assertRaises(ValueError):
            project(row, slice(None, None, 0))

    def test_named_feature_shape_and_duplicate(self):
        self.assertEqual(named_features(["x", "y"], (1.0, 2.0)), {"x": 1.0, "y": 2.0})
        for names, values in ((["x", "y"], [1.]), (["x"], [1., 2.]), (["x", "x"], [1., 2.])):
            with self.subTest(names=names, values=values), self.assertRaises(ValueError):
                named_features(iter(names), iter(values))

    def test_shallow_and_deep_alias_observations(self):
        self.assertEqual(copy_demo(), {"shallow_selected": ["speed", "traction"], "copied_selected": ["speed"],
                                       "deep_preserves_shared_alias": True, "deep_shares_source": False})
