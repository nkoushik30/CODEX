import unittest
from dependencies import has_cycle
class DependencyTests(unittest.TestCase):
    def test_acyclic(self): self.assertFalse(has_cycle({'api':['domain'],'domain':['port'],'port':[]}))
    def test_cycle(self): self.assertTrue(has_cycle({'a':['b'],'b':['a']}))
if __name__=='__main__': unittest.main()
