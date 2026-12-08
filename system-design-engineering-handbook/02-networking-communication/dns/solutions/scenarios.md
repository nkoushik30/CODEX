# DNS scenario solutions

## DNS-01
Compare authoritative answer and TTL with recursive responses, local resolver state and connection endpoints, all timestamped. Test fresh clients after cache expiry. Existing persistent connections can continue to the old endpoint.

## DNS-02
Verify A and AAAA data, intended service binding, IPv6 routes and filters. Test v4 and v6 independently, then roll out AAAA with measured health and rollback criteria.

## DNS-03
Capture cold and warm lookup latency at the relevant recursive boundary, inspect CNAME chain and TTLs, and reduce unnecessary aliases only after mapping ownership and semantics.

## DNS-04
Model health detection, record publication, TTL and resolver variation, client connection lifetime, drain behavior and standby headroom. Practice with synthetic name and bounded clients.

## DNS-05
Check authoritative data and negative-cache TTL, query controlled recursive resolvers, and wait for the defined cache behavior. Avoid using an uncontrolled public domain or interpreting one resolver as universal state.
