import unittest
from service_map import validate_data_owners,longest_sync_path
class ServiceMapTests(unittest.TestCase):
    def test_owner_and_path(self):
        self.assertTrue(validate_data_owners({'orders':'order-service'}))
        self.assertEqual(longest_sync_path({'api':[('a',10),('b',5)],'a':[('db',20)],'b':[('db',40)]},'api','db'),45)
    def test_cycle(self):
        with self.assertRaises(ValueError): longest_sync_path({'a':[('b',1)],'b':[('a',1)]},'a','c')
if __name__=='__main__': unittest.main()
