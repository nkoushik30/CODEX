import unittest
from dataclasses import FrozenInstanceError

from feature_pipeline import (
    AuditedSchema, Auditable, ClampUnit, FeatureRow, Pipeline, Scale, SchemaChecked, Trace, Transform,
)


class PipelineTests(unittest.TestCase):
    def test_composed_transform_preserves_original(self):
        row = FeatureRow((4, -1))
        self.assertEqual(Pipeline((Scale.halve(2), ClampUnit())).apply(row), FeatureRow((1, -0.5)))
        self.assertEqual(row.values, (4.0, -1.0))

    def test_order_is_observable(self):
        row = FeatureRow((4, -1))
        self.assertEqual(Pipeline((ClampUnit(), Scale.halve(2))).apply(row).values, (0.5, -0.5))

    def test_valid_immutable_feature_value(self):
        row = FeatureRow((2, 3.5))
        self.assertEqual(len(row), 2)
        self.assertTrue(all(type(value) is float for value in row.values))
        with self.assertRaises(FrozenInstanceError):
            row.values = (1.0,)

    def test_invalid_feature_value(self):
        for values in ((), (True,), (float("inf"),), (float("nan"),), ([1],), (1_000_001,)):
            with self.subTest(values=values), self.assertRaises(ValueError):
                FeatureRow(values)

    def test_class_factory_and_policy_configuration(self):
        class SpecializedScale(Scale):
            pass

        selected = SpecializedScale.halve(2)
        self.assertIsInstance(selected, SpecializedScale)
        self.assertEqual(selected.api_version, 1)
        with self.assertRaisesRegex(ValueError, "width"):
            selected.apply(FeatureRow((1,)))
        for width, factor in ((0, 1), (True, 1), (2, True), (2, 1.5)):
            with self.subTest(width=width, factor=factor), self.assertRaises(ValueError):
                Scale(width, factor)

    def test_abc_and_stage_contract(self):
        class WidthBreakingStage(Transform):
            def apply(self, row):
                return FeatureRow((0,))

        with self.assertRaises(TypeError):
            Transform()
        with self.assertRaisesRegex(ValueError, "contract"):
            Pipeline((WidthBreakingStage(),)).apply(FeatureRow((1, 2)))

    def test_diamond_mro_and_cooperative_super(self):
        self.assertEqual(AuditedSchema.__mro__, (AuditedSchema, Auditable, SchemaChecked, Trace, object))
        self.assertEqual(AuditedSchema().steps(), ("audit", "schema"))

    def test_no_stage_pipeline_and_configuration(self):
        row = FeatureRow((1,))
        self.assertIs(Pipeline(()).apply(row), row)
        with self.assertRaises(ValueError):
            Pipeline((object(),))


if __name__ == "__main__":
    unittest.main()
