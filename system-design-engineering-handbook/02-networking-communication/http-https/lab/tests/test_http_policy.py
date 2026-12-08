import unittest

from http_policy import is_retryable, may_store_shared_cache, status_family


class HttpPolicyTests(unittest.TestCase):
    def test_idempotent_retry_classification(self):
        self.assertTrue(is_retryable("GET", 503))
        self.assertTrue(is_retryable("put", 504))
        self.assertFalse(is_retryable("POST", 503))
        self.assertTrue(is_retryable("POST", 503, idempotency_key_contract=True))

    def test_non_transient_and_unknown_methods(self):
        self.assertFalse(is_retryable("GET", 404))
        self.assertFalse(is_retryable("CUSTOM", 503))

    def test_status_families(self):
        self.assertEqual(status_family(204), 2)
        self.assertEqual(status_family(503), 5)
        with self.assertRaises(ValueError):
            status_family(700)

    def test_shared_cache_directives(self):
        self.assertFalse(may_store_shared_cache(cache_control="private, max-age=30", has_authorization=False))
        self.assertFalse(may_store_shared_cache(cache_control="max-age=30", has_authorization=True))
        self.assertTrue(may_store_shared_cache(cache_control="public, max-age=30", has_authorization=True))


if __name__ == "__main__":
    unittest.main()
