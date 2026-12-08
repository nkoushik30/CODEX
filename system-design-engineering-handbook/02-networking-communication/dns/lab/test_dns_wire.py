import socketserver
import struct
import threading
import unittest
from dns_wire import DnsFormatError, build_query, decode_name, encode_name, make_address_response, parse_response, query_local


class _DnsHandler(socketserver.BaseRequestHandler):
    answers = {("api.example.test", 1): ("192.0.2.44", 30), ("api.example.test", 28): ("2001:db8::44", 45)}

    def handle(self):
        query, sock = self.request
        name, offset = decode_name(query, 12)
        qtype, _qclass = struct.unpack("!HH", query[offset:offset + 4])
        address, ttl = self.answers[(name, qtype)]
        sock.sendto(make_address_response(query, address, ttl), self.client_address)


class DnsWireTests(unittest.TestCase):
    def test_name_encode_decode(self):
        packet = encode_name("Api.Example.test")
        self.assertEqual(decode_name(packet, 0), ("api.example.test", len(packet)))

    def test_compressed_response_pointer(self):
        identifier, query = build_query("api.example.test", identifier=91)
        response = make_address_response(query, "192.0.2.44", 30)
        self.assertEqual(parse_response(response, identifier)["answers"], [{"name": "api.example.test", "type": "A", "address": "192.0.2.44", "ttl": 30}])

    def test_rejects_mismatched_id_and_truncated_message(self):
        identifier, query = build_query("api.example.test", identifier=91)
        response = make_address_response(query, "192.0.2.44")
        with self.assertRaises(DnsFormatError): parse_response(response, identifier + 1)
        with self.assertRaises(DnsFormatError): parse_response(b"short", identifier)

    def test_rejects_compression_pointer_loop(self):
        with self.assertRaises(DnsFormatError): decode_name(b"\xc0\x00", 0)

    def test_rejects_invalid_labels(self):
        with self.assertRaises(ValueError): encode_name("bad..name")
        with self.assertRaises(ValueError): encode_name("-bad.example")

    def test_loopback_udp_a_and_aaaa(self):
        class Server(socketserver.ThreadingUDPServer):
            allow_reuse_address = True
            daemon_threads = True
        server = Server(("127.0.0.1", 0), _DnsHandler)
        thread = threading.Thread(target=server.serve_forever, daemon=True)
        thread.start()
        try:
            address = server.server_address
            a = query_local(address, "api.example.test", "A")
            aaaa = query_local(address, "api.example.test", "AAAA")
            self.assertEqual(a["answers"][0]["address"], "192.0.2.44")
            self.assertEqual(a["answers"][0]["ttl"], 30)
            self.assertEqual(aaaa["answers"][0]["address"], "2001:db8::44")
        finally:
            server.shutdown()
            server.server_close()
            thread.join(timeout=1)


if __name__ == "__main__":
    unittest.main()
