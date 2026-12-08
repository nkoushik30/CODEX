import unittest
from evidence import ready
class EvidenceTests(unittest.TestCase):
 def setUp(self): self.e={k:k for k in ('data','code','model','features','prompt_or_index','evaluation','monitoring','rollback','owner')}
 def test_ready(self): self.assertTrue(ready(self.e))
 def test_missing(self):
  del self.e['rollback']; self.assertFalse(ready(self.e))
 def test_blank(self):
  self.e['owner']=''; self.assertFalse(ready(self.e))
if __name__=='__main__': unittest.main()
