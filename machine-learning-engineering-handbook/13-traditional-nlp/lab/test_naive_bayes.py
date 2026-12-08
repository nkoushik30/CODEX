import unittest
from naive_bayes import MultinomialNB
class NBTests(unittest.TestCase):
    def test_tiny_corpus(self):
        m=MultinomialNB().fit(['good film','great acting','bad film','awful acting'],['pos','pos','neg','neg'])
        self.assertEqual(m.predict('great film'),'pos'); self.assertEqual(m.predict('bad acting'),'neg')
    def test_invalid_fit(self):
        with self.assertRaises(ValueError): MultinomialNB().fit([],[])
if __name__=='__main__': unittest.main()
