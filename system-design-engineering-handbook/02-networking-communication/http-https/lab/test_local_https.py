import http.client
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
import shutil
import ssl
import subprocess
import tempfile
import threading
import unittest
from pathlib import Path


class _Handler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"
    requests_seen = 0

    def do_GET(self):
        type(self).requests_seen += 1
        body = b"local tls fixture"
        self.send_response(200)
        self.send_header("Content-Type", "text/plain; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def log_message(self, _format, *_args):
        pass


class LocalHttpsTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        if not shutil.which("openssl"):
            raise RuntimeError("OpenSSL CLI is required to generate the temporary test certificate")
        cls.temp = tempfile.TemporaryDirectory()
        cert_dir = Path(cls.temp.name)
        cls.cert = cert_dir / "server.pem"
        cls.key = cert_dir / "server-key.pem"
        subprocess.run([
            "openssl", "req", "-x509", "-newkey", "rsa:2048", "-nodes",
            "-keyout", str(cls.key), "-out", str(cls.cert), "-subj", "/CN=localhost",
            "-addext", "subjectAltName=DNS:localhost", "-days", "2",
        ], check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)

    @classmethod
    def tearDownClass(cls):
        cls.temp.cleanup()

    def setUp(self):
        _Handler.requests_seen = 0
        self.server = ThreadingHTTPServer(("127.0.0.1", 0), _Handler)
        server_context = ssl.SSLContext(ssl.PROTOCOL_TLS_SERVER)
        server_context.load_cert_chain(self.cert, self.key)
        self.server.socket = server_context.wrap_socket(self.server.socket, server_side=True)
        self.thread = threading.Thread(target=self.server.serve_forever, daemon=True)
        self.thread.start()

    def tearDown(self):
        self.server.shutdown()
        self.server.server_close()
        self.thread.join(timeout=1)

    def test_trusted_certificate_and_keepalive_requests(self):
        client_context = ssl.create_default_context(cafile=str(self.cert))
        connection = http.client.HTTPSConnection("localhost", self.server.server_port, context=client_context, timeout=2)
        try:
            first_socket = None
            for request_number in range(2):
                connection.request("GET", "/health")
                response = connection.getresponse()
                self.assertEqual(response.status, 200)
                self.assertEqual(response.read(), b"local tls fixture")
                if request_number == 0:
                    first_socket = connection.sock
                else:
                    self.assertIs(connection.sock, first_socket)
            self.assertEqual(_Handler.requests_seen, 2)
        finally:
            connection.close()

    def test_rejects_trusted_certificate_for_wrong_hostname(self):
        client_context = ssl.create_default_context(cafile=str(self.cert))
        connection = http.client.HTTPSConnection("127.0.0.1", self.server.server_port, context=client_context, timeout=2)
        try:
            with self.assertRaises(ssl.SSLCertVerificationError):
                connection.request("GET", "/health")
        finally:
            connection.close()


if __name__ == "__main__":
    unittest.main()
