# Lab 02 — Local ports, listeners and five-tuples

**Time:** 30–45 minutes · **Prerequisites:** local Python3, Linux `ss`, curl; optional `dig`. This lab is learner instruction and was not executed during authoring. Use your own local machine; no AWS account or external scan is needed. Commands/flags vary by OS. Do not change firewall or kernel settings.

## A. Start a loopback-only service

In terminal A, create an empty temporary directory and keep the server in the foreground:

```bash
network_lab_dir=$(mktemp -d)
python3 -m http.server 18080 --bind 127.0.0.1 --directory "$network_lab_dir"
```

Use an unused nonprivileged port if18080is occupied. Do not serve a personal directory containing secrets. Keep the shell and variable for cleanup.

## B. Observe, then predict

In terminal B:

```bash
ss -lntp 'sport = :18080'
curl --connect-timeout 3 --max-time 5 http://127.0.0.1:18080/
ss -nt 'sport = :18080 or dport = :18080'
```

Record bind IP, transport and server port. The HTTP request may finish before the connection snapshot: not seeing an established socket afterward does not prove failure. Explain why a remote host cannot contact this loopback-only listener by using the server’s LAN IP.

## C. Observe a client source port

In terminal B, open an idle raw TCP connection:

```bash
python3 -c 'import socket; s=socket.create_connection(("127.0.0.1",18080),timeout=3); print("local",s.getsockname(),"peer",s.getpeername()); input("Press Enter to close: "); s.close()'
```

While it waits, inspect `ss -nt` from terminal C. Identify the client’s temporary port and write the request/reply five-tuples. The exact source port is assigned by the OS; it is not a fixed expected number. This raw connection has not sent a valid HTTP request, so TCP success alone is not HTTP success. Press Enter to close it.

## D. Failure and optional DNS reasoning

Stop the HTTP server using Ctrl-C in terminal A. Repeat curl. On an ordinary unfiltered loopback path, refusal is expected, but record actual output rather than claiming a run. Why does no listener differ from a silently dropped network packet?

If `dig` is installed and outbound DNS is permitted, you may compare `dig example.com A` and `dig +tcp example.com A`. This contacts your configured resolver; it is optional and can fail due to local policy. Explain why a UDP result cannot prove TCP53 works. Do not edit production firewall rules to force a failure.

## E. Cleanup and evidence

In terminal A, after stopping the server:

```bash
rmdir -- "$network_lab_dir"
unset network_lab_dir
```

`rmdir` removes only the empty temporary directory; if it is not empty, inspect rather than using recursive deletion. Close the raw client if still open. Submit your observed commands, two tuples, explanation of loopback and distinction between TCP, HTTP and DNS. Redact machine-specific identifiers before sharing.

[Separate solution](SOLUTION.md) · [Port chapter](../../chapters/05-computer-network-ports.md)
