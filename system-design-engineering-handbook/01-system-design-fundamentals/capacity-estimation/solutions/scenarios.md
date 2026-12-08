# System Design capacity scenario solutions

Compare with the [scenarios](../scenarios.md).

## CAP-01 · Right-size a reservation launch

800,000 requests/day divided by 86,400 is about 9.259/s. Peak is 37.037/s. Origin sees 20% writes and 24% read misses, about 16.296/s. One survivor at 15 is insufficient even before headroom. At 70% occupancy, each survivor contributes 10.5/s, so need two surviving and three configured for one lost.

## CAP-02 · Develop a warm-cache sizing curve

Hot contents are 36 MB, provision about 51.43 modeled MB before additional overhead. Enforce 180×(1−hit)+30 ≤ 95, so hit ≥ 115/180 ≈ 63.89%. A cold cache yields 210/s. Budget background fills and test segmented hit and ramp behavior with synthetic requests.

## CAP-03 · Diagnose oversubscribed connection pools

Mean usage 12 slots while maximum planned pool use is (6+3)×8 = 72 against 54 app slots. Limit per-pod max to six during nine-pod surge or cap surge depending on chosen pool wait checks. Verify p95 waits, timeout handling and admin access. Do not use mean occupancy as the upper bound.

## CAP-04 · Recalculate retention and recovery headroom

Rows = 3×86,400×90 = 23,328,000. Logical 46.656 GB, indexed per copy 56.92032 GB and three copies 170.76096 GB. At 75% occupancy plan at least 227.68128 GB for these components before explicitly estimated logs, backups, rebuild transfer and allocation metadata.

## CAP-05 · Plan growth with regional failure

Base forecast 70×1.3² = 118.3/s with each surviving instance planned at 14/s. Need ceil(118.3/14)=9 surviving in either zone, hence 18 total with even placement. For a high case of 1.25× base origin demand, need 11 per zone. Choose a measured low case from trace assumptions and validate dependencies, pools and user-visible latency in a simulated zone outage.
