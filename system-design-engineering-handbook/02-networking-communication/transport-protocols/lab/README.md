# Transport loopback lab

Run `PYTHONDONTWRITEBYTECODE=1 python -m unittest -v` from this directory. The TCP example adds a two-byte length prefix because TCP is a byte stream; deliberately split client writes are reconstructed by the receiver. The UDP example exchanges datagrams. Both bind only to loopback and ephemeral ports. These checks exercise local socket APIs, not packet loss, congestion control, WAN behavior, QUIC, TLS or throughput.
