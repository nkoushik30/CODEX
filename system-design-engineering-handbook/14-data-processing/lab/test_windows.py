import unittest
from windows import tumbling_counts
class WindowTests(unittest.TestCase):
    def test_count_and_late(self):
        c,l=tumbling_counts([(1,'a'),(9,'a'),(12,'a'),(2,'b')],10,3)
        self.assertEqual(c,{(0,'a'):1,(10,'a'):1}); self.assertEqual(l,[(1,'a'),(2,'b')])
    def test_bad_window(self):
        with self.assertRaises(ValueError): tumbling_counts([],0,0)
if __name__=='__main__': unittest.main()
