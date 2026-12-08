import sqlite3
import unittest


class TransactionTests(unittest.TestCase):
    def setUp(self):
        self.db=sqlite3.connect(":memory:")
        self.db.execute("CREATE TABLE account(id TEXT PRIMARY KEY, cents INTEGER NOT NULL CHECK(cents>=0), version INTEGER NOT NULL)")
        self.db.executemany("INSERT INTO account VALUES(?,?,0)",[("a",100),("b",0)])
        self.db.commit()

    def tearDown(self): self.db.close()

    def test_atomic_transfer_commits_both_accounts(self):
        self.db.execute("BEGIN")
        self.db.execute("UPDATE account SET cents=cents-40,version=version+1 WHERE id='a' AND cents>=40")
        self.db.execute("UPDATE account SET cents=cents+40,version=version+1 WHERE id='b'")
        self.db.commit()
        self.assertEqual(self.db.execute("SELECT cents FROM account ORDER BY id").fetchall(),[(60,),(40,)])

    def test_failure_rolls_back_partial_transfer(self):
        self.db.execute("BEGIN")
        self.db.execute("UPDATE account SET cents=cents-40 WHERE id='a'")
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("UPDATE account SET cents=-1 WHERE id='b'")
        self.db.rollback()
        self.assertEqual(self.db.execute("SELECT cents FROM account ORDER BY id").fetchall(),[(100,),(0,)])

    def test_conditional_update_detects_stale_version(self):
        changed=self.db.execute("UPDATE account SET cents=cents-10,version=version+1 WHERE id='a' AND version=9").rowcount
        self.assertEqual(changed,0)

    def test_constraint_rejects_overdraft(self):
        with self.assertRaises(sqlite3.IntegrityError): self.db.execute("UPDATE account SET cents=-1 WHERE id='a'")


if __name__ == "__main__": unittest.main()
