import unittest
from fencing import FencingIssuer

class FencingTests(unittest.TestCase):
    def test_newer_token_fences_stale_holder(self):
        service = FencingIssuer()
        old = service.acquire_token()
        self.assertTrue(service.accept_write(old))
        new = service.acquire_token()
        self.assertTrue(service.accept_write(new))
        self.assertFalse(service.accept_write(old))
    def test_equal_token_is_accepted_for_multiple_operations(self):
        service = FencingIssuer(); token = service.acquire_token()
        self.assertTrue(service.accept_write(token))
        self.assertTrue(service.accept_write(token))
    def test_tokens_increase(self):
        service = FencingIssuer()
        self.assertLess(service.acquire_token(), service.acquire_token())
