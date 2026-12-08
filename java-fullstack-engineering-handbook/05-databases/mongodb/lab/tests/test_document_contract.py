import unittest

from document_contract import validate_product


class DocumentContractTests(unittest.TestCase):
    def test_valid_document(self):
        product = {"product_id": "p1", "tenant_id": "t1", "price_cents": 25, "tags": ["sale"]}
        self.assertEqual(validate_product(product), product)

    def test_missing_wrong_type_and_negative_values_rejected(self):
        with self.assertRaises(ValueError):
            validate_product({"product_id": "p1"})
        with self.assertRaises(ValueError):
            validate_product({"product_id": "p1", "tenant_id": "t", "price_cents": True, "tags": []})
        with self.assertRaises(ValueError):
            validate_product({"product_id": "p1", "tenant_id": "t", "price_cents": -1, "tags": []})

    def test_unbounded_or_malformed_tags_rejected(self):
        with self.assertRaises(ValueError):
            validate_product({"product_id": "p1", "tenant_id": "t", "price_cents": 1, "tags": list(range(33))})


if __name__ == "__main__":
    unittest.main()
