import unittest
import numpy as np
import pandas as pd
from preprocess import make_model


class PreprocessingTests(unittest.TestCase):
    def setUp(self):
        self.x = pd.DataFrame({"age":[20, 30, np.nan, 40, 50, 60], "amount":[1., 2., 3., 4., 5., 6.], "channel":["web", "store", "web", "store", "new", "web"]})
        self.y = np.array([0, 0, 0, 1, 1, 1])

    def test_pipeline_fits_and_handles_missing_and_unseen_category(self):
        model = make_model()
        model.fit(self.x.iloc[:4], self.y[:4])
        result = model.predict(self.x.iloc[4:])
        self.assertEqual(result.shape, (2,))

    def test_preprocessor_state_comes_from_training_rows(self):
        model = make_model()
        model.fit(self.x.iloc[:4], self.y[:4])
        median = model.named_steps["features"].named_transformers_["numeric"].named_steps["impute"].statistics_[0]
        self.assertEqual(median, 30.0)

    def test_requires_matching_feature_schema(self):
        model = make_model().fit(self.x.iloc[:4], self.y[:4])
        with self.assertRaises((KeyError, ValueError)):
            model.predict(self.x[["age", "channel"]].iloc[4:])


if __name__ == "__main__": unittest.main()
