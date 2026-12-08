# HTTP and TLS loopback lab

Run `python -m unittest test_local_https -v` from this directory. OpenSSL creates an ephemeral self-signed localhost certificate in a temporary folder. The fixture uses Python's HTTP/1.1 and TLS APIs on loopback to verify a trusted certificate, hostname rejection and connection reuse. It does not use HTTP/2, HTTP/3, a reverse proxy, a public CA or a production TLS policy.
