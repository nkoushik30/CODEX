# Data Distribution lab

Run `python -m unittest discover -s tests -v` from this directory. The fixtures demonstrate deterministic rendezvous and hash partitioning, exclusive range boundaries, membership movement accounting and failure-domain replica placement. The movement plan is a dry-run model: it does not move records, capture writes, enforce epochs, or prove durability. Placement is deterministic within this fixture and is not a production placement algorithm.
