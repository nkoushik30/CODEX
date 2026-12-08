# Transactional outbox lab

Run `python -m unittest test_outbox_demo -v` from this directory. A local SQLite transaction writes an order and outbox event together; a consumer inbox deduplicates repeated delivery in the same transaction as its projection update. Failure checks cover rollback and the crash window between consumer success and publisher acknowledgement. This is not a broker, distributed transaction or multi-host lease/claim algorithm.
