# Operating systems scenarios

## OS-01 · Container OOM restart
Service restarts at traffic peaks despite heap below JVM maximum. Trace native memory, page cache, cgroup limit and OOM evidence.

## OS-02 · Connection failures with low CPU
New sockets fail while CPU is mostly idle. Investigate file descriptors, ephemeral ports, backlog and connection lifecycle.

## OS-03 · Tail latency under quota
Median latency holds while p99 rises after CPU quota reduction. Inspect throttling and runnable queue; design a capacity response.

## OS-04 · Disk-success data loss
Service returns success before buffered writes reach durable storage; a host crash loses data. Clarify durability contract and test.

## OS-05 · Too many workers
A service creates one worker per queued request, increasing memory and context switching. Bound work and protect dependencies.
