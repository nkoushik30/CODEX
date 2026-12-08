import unittest
import numpy as np
from reduce import pca_pipeline


class ReductionTests(unittest.TestCase):
    def test_projection_shape_and_finite_values(self):
        rng=np.random.default_rng(3); x=rng.normal(size=(40,4)); x[:,3]=x[:,0]+x[:,1]
        model=pca_pipeline(2).fit(x[:30]); z=model.transform(x[30:])
        self.assertEqual(z.shape,(10,2)); self.assertTrue(np.isfinite(z).all())

    def test_invalid_component_count(self):
        with self.assertRaises(ValueError): pca_pipeline(0)


if __name__ == "__main__": unittest.main()
