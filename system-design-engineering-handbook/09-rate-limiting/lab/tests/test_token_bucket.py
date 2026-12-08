import unittest
from token_bucket import TokenBucket


class Clock:
    now=0.0
    def __call__(self): return self.now


class BucketTests(unittest.TestCase):
    def setUp(self): self.clock=Clock(); self.bucket=TokenBucket(2,1,self.clock)
    def test_burst_and_refill(self):
        self.assertTrue(self.bucket.allow()); self.assertTrue(self.bucket.allow()); self.assertFalse(self.bucket.allow())
        self.clock.now=1; self.assertTrue(self.bucket.allow())
    def test_invalid_cost_and_capacity(self):
        self.assertFalse(self.bucket.allow(0)); self.assertFalse(self.bucket.allow(3))
        with self.assertRaises(ValueError): TokenBucket(0,1,self.clock)
    def test_clock_rollback_does_not_mint_tokens(self):
        self.bucket.allow(); self.clock.now=-10; self.assertTrue(self.bucket.allow()); self.clock.now=0; self.assertFalse(self.bucket.allow())


if __name__ == "__main__": unittest.main()
