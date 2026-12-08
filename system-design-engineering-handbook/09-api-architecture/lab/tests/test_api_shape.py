import unittest
from api_shape import validate_operation


class ApiShapeTests(unittest.TestCase):
    def test_accepts_resource_operation_and_bounded_page(self):
        self.assertEqual(validate_operation("GET","/orders",50),("GET","/orders"))
    def test_rejects_bad_method_path_or_page(self):
        for args in [("TRACE","/x",None),("GET","orders",None),("GET","/x",0)]:
            with self.assertRaises(ValueError): validate_operation(*args)
    def test_page_limit(self):
        self.assertEqual(validate_operation("GET","/x",100),("GET","/x"))


if __name__ == "__main__": unittest.main()
