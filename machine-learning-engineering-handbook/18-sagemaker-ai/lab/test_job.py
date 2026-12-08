import unittest
from job import validate_job
class JobTests(unittest.TestCase):
 def setUp(self): self.j=dict(role_arn='role',image_digest='sha256:x',input_version='s3:v1',output_uri='s3:out',region='us-east-1')
 def test_valid(self): self.assertTrue(validate_job(self.j))
 def test_missing(self):
  with self.assertRaises(ValueError): validate_job({'role_arn':'x'})
 def test_mutable_image(self):
  self.j['image_digest']='latest'
  with self.assertRaises(ValueError): validate_job(self.j)
if __name__=='__main__': unittest.main()
