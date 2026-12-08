import unittest
from unittest.mock import Mock, patch
from professional_ml.config import ExperimentConfig
from professional_ml.experiment import run_experiment


class ProjectTests(unittest.TestCase):
    def test_configuration_defaults_and_environment_override(self):
        self.assertEqual(ExperimentConfig.from_environment({}), ExperimentConfig())
        config = ExperimentConfig.from_environment({"ML_DEMO_SEED": "7", "ML_DEMO_SAMPLE_COUNT": "3", "ML_DEMO_DATASET_VERSION": "v2"})
        self.assertEqual(config, ExperimentConfig(7, 3, "v2"))

    def test_rejects_invalid_configuration(self):
        with self.assertRaises(ValueError): ExperimentConfig.from_environment({"ML_DEMO_SAMPLE_COUNT": "zero"})
        with self.assertRaises(ValueError): ExperimentConfig.from_environment({"ML_DEMO_SAMPLE_COUNT": "0"})

    def test_seeded_run_is_reproducible(self):
        config = ExperimentConfig(seed=19, sample_count=20)
        self.assertEqual(run_experiment(config), run_experiment(config))

    def test_data_boundary_can_be_mocked(self):
        source = Mock(return_value=[1.0, 3.0, 5.0])
        result = run_experiment(ExperimentConfig(sample_count=3), source)
        source.assert_called_once_with(3)
        self.assertEqual(result["sample_mean"], 3.0)

    def test_rejects_wrong_data_shape(self):
        with self.assertRaises(ValueError): run_experiment(ExperimentConfig(sample_count=2), lambda _n: [1.0])


if __name__ == "__main__": unittest.main()
