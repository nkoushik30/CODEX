# Worked DNS practice

1. Deadline is 160.
2. Fresh at 159 and expired at 160 under the strict now < deadline check.
3. Effective deadline is min(160,140)=140.
4. A maps a name to IPv4. AAAA maps to IPv6.
5. CNAME points at another DNS name, which requires resolving its target.
6. Stub asks recursive resolver, which follows root, TLD and authoritative referrals as needed.
7. Recursive and client caches can retain prior answers until their applicable cache lifetime expires. Existing connections may continue using old endpoints.
8. Negative responses may be cached, delaying visibility after a missing record is created.
9. Record authoritative update, resolver answers, TTL, timestamp, client endpoint and connection reuse.
10. It doesn't ensure health, drain existing connections, or guarantee immediate convergence.
