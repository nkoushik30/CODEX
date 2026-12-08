"""Minimal DNS A/AAAA query codec and parser for a local UDP teaching fixture."""
import ipaddress
import random
import socket
import struct


class DnsFormatError(ValueError):
    pass


def encode_name(name):
    if not isinstance(name, str) or not name or len(name) > 253:
        raise ValueError("DNS name must be a nonempty hostname of at most 253 characters")
    labels = name.rstrip(".").split(".")
    encoded = bytearray()
    for label in labels:
        try:
            raw = label.encode("ascii")
        except UnicodeEncodeError as exc:
            raise ValueError("use ASCII labels or encode IDNs as punycode") from exc
        if not raw or len(raw) > 63 or not all(chr(ch).isalnum() or ch == 45 for ch in raw):
            raise ValueError("invalid DNS label")
        if raw[0] == 45 or raw[-1] == 45:
            raise ValueError("label cannot start or end with hyphen")
        encoded.append(len(raw))
        encoded.extend(raw.lower())
    encoded.append(0)
    return bytes(encoded)


def decode_name(packet, offset):
    labels, cursor, resume = [], offset, None
    visited = set()
    while True:
        if cursor >= len(packet):
            raise DnsFormatError("name exceeds packet")
        size = packet[cursor]
        if size & 0xC0 == 0xC0:
            if cursor + 1 >= len(packet):
                raise DnsFormatError("truncated compression pointer")
            target = ((size & 0x3F) << 8) | packet[cursor + 1]
            if target >= len(packet) or target in visited:
                raise DnsFormatError("invalid or looping compression pointer")
            visited.add(target)
            if resume is None:
                resume = cursor + 2
            cursor = target
            continue
        if size & 0xC0 or cursor + 1 + size > len(packet):
            raise DnsFormatError("invalid label")
        cursor += 1
        if size == 0:
            return ".".join(labels), resume if resume is not None else cursor
        labels.append(packet[cursor:cursor + size].decode("ascii").lower())
        cursor += size


def build_query(name, qtype="A", *, identifier=None):
    types = {"A": 1, "AAAA": 28}
    if qtype not in types:
        raise ValueError("qtype must be A or AAAA")
    identifier = random.SystemRandom().randrange(0, 65536) if identifier is None else identifier
    if not isinstance(identifier, int) or not 0 <= identifier <= 65535:
        raise ValueError("identifier must fit 16 bits")
    header = struct.pack("!HHHHHH", identifier, 0x0100, 1, 0, 0, 0)
    return identifier, header + encode_name(name) + struct.pack("!HH", types[qtype], 1)


def parse_response(packet, expected_id):
    if len(packet) < 12:
        raise DnsFormatError("truncated header")
    ident, flags, questions, answers, _authority, _additional = struct.unpack("!HHHHHH", packet[:12])
    if ident != expected_id or not flags & 0x8000 or flags & 0x0200:
        raise DnsFormatError("unexpected ID, non-response, or truncated response")
    if flags & 0x000F:
        raise DnsFormatError(f"DNS response error code {flags & 0x000F}")
    if questions != 1:
        raise DnsFormatError("expected exactly one question")
    name, offset = decode_name(packet, 12)
    if offset + 4 > len(packet):
        raise DnsFormatError("truncated question")
    qtype, qclass = struct.unpack("!HH", packet[offset:offset + 4])
    if qclass != 1:
        raise DnsFormatError("only Internet class is supported")
    offset += 4
    records = []
    for _ in range(answers):
        record_name, offset = decode_name(packet, offset)
        if offset + 10 > len(packet):
            raise DnsFormatError("truncated resource record")
        rtype, rclass, ttl, rdlength = struct.unpack("!HHIH", packet[offset:offset + 10])
        offset += 10
        if offset + rdlength > len(packet):
            raise DnsFormatError("truncated record data")
        rdata = packet[offset:offset + rdlength]
        offset += rdlength
        if rclass == 1 and ((qtype == 1 and rtype == 1) or (qtype == 28 and rtype == 28)):
            family = socket.AF_INET if rtype == 1 else socket.AF_INET6
            try:
                address = str(ipaddress.ip_address(rdata))
            except ValueError as exc:
                raise DnsFormatError("invalid address record length or bytes") from exc
            if (family == socket.AF_INET and len(rdata) != 4) or (family == socket.AF_INET6 and len(rdata) != 16):
                raise DnsFormatError("invalid address record length")
            records.append({"name": record_name, "type": "A" if rtype == 1 else "AAAA", "address": address, "ttl": ttl})
    return {"name": name, "qtype": "A" if qtype == 1 else "AAAA" if qtype == 28 else f"TYPE{qtype}", "answers": records}


def make_address_response(query, address, ttl=60):
    identifier, flags, questions, _answers, _authority, _additional = struct.unpack("!HHHHHH", query[:12])
    if questions != 1:
        raise ValueError("expected one question")
    question_name, offset = decode_name(query, 12)
    qtype, qclass = struct.unpack("!HH", query[offset:offset + 4])
    expected_type = 1 if ipaddress.ip_address(address).version == 4 else 28
    if qtype != expected_type or qclass != 1 or not 0 <= ttl <= 0xFFFFFFFF:
        raise ValueError("address family, class or TTL does not match question")
    rdata = ipaddress.ip_address(address).packed
    header = struct.pack("!HHHHHH", identifier, 0x8180, 1, 1, 0, 0)
    question = query[12:offset + 4]
    answer = struct.pack("!HHHIH", 0xC00C, qtype, 1, ttl, len(rdata)) + rdata
    return header + question + answer


def query_local(address, name, qtype="A"):
    identifier, payload = build_query(name, qtype)
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as client:
        client.settimeout(2)
        client.sendto(payload, address)
        response, _peer = client.recvfrom(4096)
    return parse_response(response, identifier)
