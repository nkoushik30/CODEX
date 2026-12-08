import unittest
from text_features import normalize,simple_tokens,count_features
class TextTests(unittest.TestCase):
    def test_unicode_equivalence(self): self.assertEqual(normalize('Cafe\u0301  now'),'Café now')
    def test_tokens(self): self.assertEqual(simple_tokens('Hello, model 2!'),['Hello','model','2'])
    def test_counts(self): self.assertEqual(count_features(['A a','b']),{'a':2,'b':1})
if __name__=='__main__': unittest.main()
