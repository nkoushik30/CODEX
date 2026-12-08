import unittest
from reservations import Inventory
class ReservationTests(unittest.TestCase):
    def test_capacity_and_retry(self):
        i=Inventory(1); self.assertEqual(i.reserve('k',1),(True,True)); self.assertEqual(i.reserve('k',1),(True,False)); self.assertEqual(i.available,0)
    def test_reject_oversell(self): self.assertEqual(Inventory(0).reserve('x',1),(False,True))
if __name__=='__main__': unittest.main()
