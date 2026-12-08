# Durable quota concurrency lab

Run `python -m unittest test_sqlite_quota -v` from this directory. Independent worker processes race to consume a SQLite quota using `BEGIN IMMEDIATE`; a unique request key makes admitted and rejected decisions repeatable. This verifies one local database file under process contention. It is not a networked quota service, does not test partition behavior, and inherits SQLite's single-writer and filesystem constraints.
