import unittest
from api_contract import IdempotencyStore,encode_cursor,decode_cursor
class ApiTests(unittest.TestCase):
    def test_retry(self):
        s=IdempotencyStore(); self.assertEqual(s.execute('k',{'amount':4},{'id':'p'}),({'id':'p'},True)); self.assertEqual(s.execute('k',{'amount':4},{'id':'new'}),({'id':'p'},False))
    def test_payload_conflict(self):
        s=IdempotencyStore(); s.execute('k',{'a':1},1)
        with self.assertRaises(ValueError): s.execute('k',{'a':2},2)
    def test_cursor(self): self.assertEqual(decode_cursor(encode_cursor('x',3)),('x',3))
if __name__=='__main__': unittest.main()
