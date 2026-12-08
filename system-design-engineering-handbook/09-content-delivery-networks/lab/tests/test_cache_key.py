import unittest
from cache_key import cache_key


class CacheKeyTests(unittest.TestCase):
    def test_only_included_query_dimensions(self):
        self.assertEqual(cache_key("https://CDN.example/a?utm=1&lang=en",["lang"]),"https://cdn.example/a?lang=en")
    def test_rejects_unsafe_url(self):
        with self.assertRaises(ValueError): cache_key("javascript:alert(1)")
    def test_normalizes_empty_path(self):
        self.assertEqual(cache_key("https://cdn.example"),"https://cdn.example/")


if __name__ == "__main__": unittest.main()
