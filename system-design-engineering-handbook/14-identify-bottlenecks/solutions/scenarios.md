# Identify Bottlenecks scenario solutions

## Scenario 1

DB pool/IO is limiting; cap concurrency, optimize query and scale/test DB capacity.

## Scenario 2

Inspect sparse partition/poison item or stuck oldest event; depth hides tail delay.

## Scenario 3

Check lock, pool wait, remote latency, GC pauses, throttling and per-core saturation.

## Scenario 4

Inspect hot key, serialization, network/cache capacity and correctness path.

## Scenario 5

Check workload representativeness, bottleneck migration, measurement boundary and traffic mix.
