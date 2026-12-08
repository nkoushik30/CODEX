import unittest
from metrics import checked_silhouette

class SilhouetteTests(unittest.TestCase):
    def test_separated_blobs_score_high(self):
        x = [[0.0,0.0],[0.1,0.0],[0.0,0.1],[5.0,5.0],[5.1,5.0],[5.0,5.1]]
        self.assertGreater(checked_silhouette(x, [0,0,0,1,1,1]), 0.9)
    def test_rejects_single_cluster_or_singletons(self):
        with self.assertRaises(ValueError): checked_silhouette([[0],[1],[2]], [0,0,0])
        with self.assertRaises(ValueError): checked_silhouette([[0],[1],[2]], [0,1,2])
    def test_rejects_mismatched_data_and_invalid_sample(self):
        with self.assertRaises(ValueError): checked_silhouette([[0],[1],[2]], [0,1])
        with self.assertRaises(ValueError): checked_silhouette([[0],[1],[2],[5]], [0,0,1,1], sample_size=1)
