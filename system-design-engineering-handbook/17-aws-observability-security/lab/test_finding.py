import unittest
from finding import route_finding
class FindingTests(unittest.TestCase):
 def test_critical(self): self.assertEqual(route_finding(dict(id='1',severity='critical',account='a',resource='r',owner='o',runbook='u')),'page')
 def test_low(self): self.assertEqual(route_finding(dict(id='1',severity='low',account='a',resource='r',owner='o',runbook='u')),'ticket')
 def test_missing(self):
  with self.assertRaises(ValueError): route_finding({'id':'1'})
if __name__=='__main__': unittest.main()
