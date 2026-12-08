import unittest
from pipeline_policy import validate_pipeline,REQUIRED
class PipelineTests(unittest.TestCase):
    def test_same_artifact(self): self.assertTrue(validate_pipeline(REQUIRED,['sha256:a']*3))
    def test_rebuild_rejected(self):
        with self.assertRaises(ValueError): validate_pipeline(REQUIRED,['a','b'])
    def test_order_rejected(self):
        with self.assertRaises(ValueError): validate_pipeline(list(reversed(REQUIRED)),['a'])
if __name__=='__main__': unittest.main()
