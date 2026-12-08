"""Loopback socket demo contrasting a framed TCP stream with UDP datagrams."""
from contextlib import contextmanager
import socket
import socketserver
import struct
import threading


def read_exact(stream, length):
    chunks = bytearray()
    while len(chunks) < length:
        block = stream.recv(length - len(chunks))
        if not block:
            raise EOFError("peer closed before frame completed")
        chunks.extend(block)
    return bytes(chunks)


class _TcpHandler(socketserver.BaseRequestHandler):
    def handle(self):
        while True:
            prefix = self.request.recv(2)
            if not prefix:
                return
            if len(prefix) < 2:
                prefix += read_exact(self.request, 2 - len(prefix))
            length = struct.unpack("!H", prefix)[0]
            payload = read_exact(self.request, length)
            self.request.sendall(prefix + payload)


class _UdpHandler(socketserver.BaseRequestHandler):
    def handle(self):
        payload, sock = self.request
        sock.sendto(payload, self.client_address)


@contextmanager
def loopback_servers():
    class TcpServer(socketserver.ThreadingTCPServer):
        allow_reuse_address = True
        daemon_threads = True

    class UdpServer(socketserver.ThreadingUDPServer):
        allow_reuse_address = True
        daemon_threads = True

    tcp = TcpServer(("127.0.0.1", 0), _TcpHandler)
    udp = UdpServer(("127.0.0.1", 0), _UdpHandler)
    threads = [threading.Thread(target=server.serve_forever, daemon=True) for server in (tcp, udp)]
    for thread in threads:
        thread.start()
    try:
        yield tcp.server_address, udp.server_address
    finally:
        for server in (tcp, udp):
            server.shutdown()
            server.server_close()
        for thread in threads:
            thread.join(timeout=1)


def tcp_echo(address, messages):
    replies = []
    with socket.create_connection(address, timeout=2) as client:
        client.settimeout(2)
        for message in messages:
            encoded = message.encode("utf-8")
            frame = struct.pack("!H", len(encoded)) + encoded
            # Deliberately split writes; TCP provides bytes, not message boundaries.
            for part in (frame[:1], frame[1:3], frame[3:]):
                if part:
                    client.sendall(part)
            size = struct.unpack("!H", read_exact(client, 2))[0]
            replies.append(read_exact(client, size).decode("utf-8"))
    return replies


def udp_echo(address, messages):
    replies = []
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as client:
        client.settimeout(2)
        for message in messages:
            client.sendto(message.encode("utf-8"), address)
            payload, _peer = client.recvfrom(65535)
            replies.append(payload.decode("utf-8"))
    return replies
