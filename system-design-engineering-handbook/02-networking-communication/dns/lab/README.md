# DNS wire lab

Run `PYTHONDONTWRITEBYTECODE=1 PYTHONPATH=lab python -m unittest discover -s lab/tests -v` from the DNS topic directory for the three TTL model checks. Run `PYTHONDONTWRITEBYTECODE=1 python -m unittest test_dns_wire -v` from this directory for six wire-format and local UDP checks. The responder is synthetic: it does not recurse, use public resolvers, perform DNSSEC, CNAME chasing, negative caching or propagation.
