import unittest
from coverage import design_ready
class DesignTests(unittest.TestCase):
 def setUp(self): self.d={k:k for k in ('problem','target_time','baseline','offline_metric','online_metric','privacy','rollback','owner')}
 def test_ready(self): self.assertTrue(design_ready(self.d))
 def test_missing_online(self):
  del self.d['online_metric']; self.assertFalse(design_ready(self.d))
 def test_blank(self):
  self.d['privacy']=''; self.assertFalse(design_ready(self.d))
if __name__=='__main__': unittest.main()
