import unittest
import numpy as np
from cluster import kmeans


class ClusteringTests(unittest.TestCase):
    def test_recovers_two_separated_groups(self):
        x=np.array([[0,0],[0,1],[1,0],[10,10],[10,11],[11,10]],float)
        labels=kmeans().fit_predict(x)
        self.assertEqual(len(set(labels[:3])),1); self.assertEqual(len(set(labels[3:])),1)
        self.assertNotEqual(labels[0],labels[-1])

    def test_invalid_cluster_count(self):
        with self.assertRaises(ValueError): kmeans(0)


if __name__ == "__main__": unittest.main()
