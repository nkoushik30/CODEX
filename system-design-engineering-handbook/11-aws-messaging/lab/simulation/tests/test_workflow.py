import unittest
from workflow import OrderWorkflow

class WorkflowTests(unittest.TestCase):
    def test_outbox_publish_crash_may_duplicate_but_consumer_dedupes(self):
        flow = OrderWorkflow(); flow.create('e1','o1')
        self.assertFalse(flow.publish_one(fail_after_publish=True))
        flow.publish_one()
        self.assertEqual(flow.published, [('e1','o1'), ('e1','o1')])
        self.assertTrue(flow.consume(flow.published[0]))
        self.assertFalse(flow.consume(flow.published[1]))
        self.assertEqual(flow.status['o1'], 'PROCESSING')
    def test_failed_consumer_can_retry_without_duplicate_effect(self):
        flow = OrderWorkflow(); flow.create('e2','o2'); flow.publish_one()
        self.assertTrue(flow.consume(flow.published[0]))
        self.assertFalse(flow.consume(flow.published[0]))
    def test_empty_outbox(self):
        self.assertFalse(OrderWorkflow().publish_one())
