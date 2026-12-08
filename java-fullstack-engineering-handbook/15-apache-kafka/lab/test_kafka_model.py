import unittest
from kafka_model import PartitionedLog, ConsumerPosition
class KafkaModelTests(unittest.TestCase):
    def test_partition_order(self):
        log=PartitionedLog(4); a=log.append('acct-1','debit'); b=log.append('acct-1','credit')
        self.assertEqual(a[0],b[0]); self.assertEqual([x[1] for x in log.read(a[0],0)],['debit','credit'])
    def test_committed_offsets_and_replay_point(self):
        c=ConsumerPosition(); c.commit_after_effect(2,0); self.assertEqual(c.next_offset(2),1)
    def test_invalid(self):
        with self.assertRaises(ValueError): PartitionedLog(0)
        with self.assertRaises(ValueError): PartitionedLog(2).partition_for('')
if __name__=='__main__': unittest.main()
