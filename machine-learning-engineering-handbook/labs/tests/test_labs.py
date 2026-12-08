import tempfile
import unittest
from pathlib import Path

import numpy as np
import pandas as pd

import ml_labs as lab
from serve import score


class LabChecks(unittest.TestCase):
    def test_gradient_matches_finite_difference(self):
        x, w, y = np.array([[1., 2.], [3., 4.]]), np.array([1., 0.]), np.array([2., 2.])
        loss, grad = lab.mse_gradient(x, w, y)
        self.assertEqual(loss, 1.0)
        np.testing.assert_allclose(grad, [2., 2.])
        for index in range(2):
            delta = np.eye(2)[index] * 1e-6
            numeric = (lab.mse_gradient(x, w + delta, y)[0] - lab.mse_gradient(x, w - delta, y)[0]) / 2e-6
            self.assertAlmostEqual(grad[index], numeric)

    def test_topk(self):
        self.assertEqual(lab.top_k(iter([4, 7, 1, 7, 6, 2]), 3), [7, 7, 6])
        self.assertEqual(lab.top_k([], 3), [])

    def test_join_cardinality(self):
        events = pd.DataFrame({"customer": [1, 1, 3]})
        dim = pd.DataFrame({"customer": [1], "region": ["east"]})
        self.assertEqual(lab.join_customers(events, dim)["_merge"].tolist(), ["both", "both", "left_only"])
        with self.assertRaises(pd.errors.MergeError):
            lab.join_customers(events, pd.concat([dim, dim]))

    def test_point_in_time(self):
        self.assertEqual(lab.latest_features(), [(1, 5), (2, 7), (3, None)])

    def test_preprocessing_train_only(self):
        pipe = lab.preprocessing().fit(lab.training_frame())
        res = pipe.transform(pd.DataFrame({"quantity": [100.], "region": ["unseen"]}))
        self.assertEqual(res.shape, (1, 3))
        self.assertEqual(list(res[0, 1:]), [0., 0.])
        self.assertEqual(pipe.named_transformers_["number"].named_steps["standardscaler"].mean_[0], 2.)

    def test_supervised_known_linear_relation(self):
        baseline, trained, tree = lab.supervised()
        self.assertGreater(baseline, 0)
        self.assertLess(trained, 1e-10)
        self.assertEqual(tree, 1)

    def test_clustering_and_pca(self):
        inertia, explained = lab.unsupervised()
        self.assertAlmostEqual(inertia, 1)
        self.assertGreater(explained, .99)

    def test_binary_metrics(self):
        self.assertEqual(lab.binary_metrics(20, 10, 30, 940)["f1"], .5)
        self.assertEqual(lab.binary_metrics(0, 0, 2, 8)["precision"], 0)

    def test_xor_and_vision(self):
        np.testing.assert_array_equal(lab.xor_network() > 0.5, [False, True, True, False])
        source = np.arange(1, 10).reshape(3, 3)
        np.testing.assert_array_equal(lab.image_filter(source, np.ones((2, 2))), [[12, 16], [24, 28]])

    def test_text_and_forecast(self):
        model = lab.text_classifier()
        self.assertNotIn("unseen", model.named_steps["tfidfvectorizer"].vocabulary_)
        self.assertEqual(model.predict(["invoice billing"])[0], "bill")
        np.testing.assert_allclose(lab.forecast_and_rank(), [2, 2/3, .5])

    def test_scoped_retrieval(self):
        docs = [("blue", "one", "refund policy"), ("red", "two", "expedite immediate refund")]
        self.assertEqual([key for key, _ in lab.authorized_retrieve("refund", "blue", docs)], ["one"])
        self.assertEqual(lab.authorized_retrieve("refund", "none", docs), [])
        self.assertEqual(lab.authorized_retrieve("alien", "blue", docs), [])

    def test_q_update(self):
        self.assertAlmostEqual(lab.q_update(2, 1, 4, terminal=False), 3.3)
        self.assertAlmostEqual(lab.q_update(2, 1, 4, terminal=True), 1.5)

    def test_serving_contract(self):
        self.assertEqual(score({"features": [3, 2]})["score"], 4)
        for invalid in ({"features": [True, 1]}, {"features": [1]}, {"features": [float('nan'), 1]}, {"features": [10**900, 0]}):
            with self.subTest(invalid=str(invalid)[:20]), self.assertRaises(ValueError):
                score(invalid)

    def test_lineage_fails_modified_artifact(self):
        with tempfile.TemporaryDirectory() as directory:
            artifact = Path(directory) / "model.json"
            artifact.write_text('{"weights":[2,-1]}', encoding="utf-8")
            manifest = lab.artifact_manifest(artifact, "v1")
            self.assertTrue(lab.validate_artifact(artifact, manifest))
            artifact.write_text('{"weights":[0,0]}', encoding="utf-8")
            self.assertFalse(lab.validate_artifact(artifact, manifest))
