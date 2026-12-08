import unittest
from model import OrderStore
class ModelTests(unittest.TestCase):
    def test_idempotency(self):
        s=OrderStore(); self.assertTrue(s.create('k',{'id':'1','quantity':1})[1]); self.assertFalse(s.create('k',{'id':'2','quantity':1})[1])
    def test_invalid_quantity(self):
        with self.assertRaises(ValueError): OrderStore().create('k',{'id':'1','quantity':0})
if __name__=='__main__': unittest.main()
