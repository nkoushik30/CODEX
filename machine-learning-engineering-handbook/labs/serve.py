"""Loopback teaching endpoint for a fixed-version synthetic score."""
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
import json
import socket

MAX_BODY = 4_096
MODEL_VERSION = "linear-fixture-1"


def score(body):
    if not isinstance(body, dict) or set(body) != {"features"}:
        raise ValueError("invalid input shape")
    features = body["features"]
    if not isinstance(features, list) or len(features) != 2:
        raise ValueError("invalid feature count")
    if any(type(value) not in (float, int) or not -1_000_000 <= value <= 1_000_000 for value in features):
        raise ValueError("expected two finite bounded numbers")
    return {"score": 2 * features[0] - features[1], "model_version": MODEL_VERSION}


class Handler(BaseHTTPRequestHandler):
    def setup(self):
        super().setup()
        self.connection.settimeout(3)

    def send_json(self, status, payload):
        encoded = json.dumps(payload, allow_nan=False).encode()
        self.send_response(status)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(encoded)))
        self.end_headers()
        self.wfile.write(encoded)

    def do_GET(self):
        if self.path == "/health":
            self.send_json(200, {"status": "ready", "model_version": MODEL_VERSION})
        else:
            self.send_json(404, {"code": "NOT_FOUND"})

    def do_POST(self):
        if self.path != "/predict":
            self.send_json(404, {"code": "NOT_FOUND"})
            return
        if self.headers.get_content_type() != "application/json":
            self.send_json(415, {"code": "EXPECTED_JSON"})
            return
        length_header = self.headers.get("Content-Length", "")
        if not length_header.isascii() or not length_header.isdecimal() or len(length_header) > 10:
            self.send_json(411, {"code": "INVALID_LENGTH"})
            return
        length = int(length_header)
        if length > MAX_BODY:
            self.send_json(413, {"code": "BODY_TOO_LARGE"})
            return
        try:
            raw = self.rfile.read(length)
            if len(raw) != length:
                raise ValueError("truncated body")
            result = score(json.loads(raw))
        except (ValueError, RecursionError, socket.timeout):
            self.send_json(400, {"code": "INVALID_INPUT"})
            return
        self.send_json(200, result)


if __name__ == "__main__":
    with ThreadingHTTPServer(("127.0.0.1", 8090), Handler) as server:
        print("Listening on http://127.0.0.1:8090", flush=True)
        server.serve_forever()
