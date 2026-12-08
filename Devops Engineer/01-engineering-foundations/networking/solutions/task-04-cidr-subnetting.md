# CIDR allocation solution notes

A defensible plan begins by collecting every connected range, including on-prem, VPN, container and partner ranges. Choose a parent block large enough for expected growth, then allocate aligned child prefixes without overlap. For IPv4 prefix `/n`, address count is `2^(32-n)`. Example: `/26` has 6 host bits and 64 raw addresses. Host-usable counts depend on network/platform rules; AWS reserves addresses per subnet, so do not use the raw count as capacity.

For route selection, list all matching prefixes and choose the one with the greatest prefix length (most specific). A security group, ACL, firewall and return route can still prevent delivery after route selection. Validate proposed routes in an isolated diagram/test and preserve the prior table for rollback. Never renumber or apply routes solely from a CIDR worksheet without network ownership review.
