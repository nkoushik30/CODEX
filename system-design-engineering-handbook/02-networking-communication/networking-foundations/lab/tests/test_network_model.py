import unittest
from ipaddress import ip_network
from network_model import Route, longest_prefix, packet_path, private_address

class NetworkTests(unittest.TestCase):
    def setUp(self):
        self.routes = (Route("10.24.0.0/16", "10.24.0.1", "eth0"),
                       Route("10.24.8.0/24", "10.24.8.1", "eth1"),
                       Route("0.0.0.0/0", "10.24.0.1", "eth0"))

    def test_longest_prefix(self):
        self.assertEqual(longest_prefix("10.24.8.44", self.routes).prefix, "10.24.8.0/24")
        self.assertEqual(longest_prefix("10.24.9.44", self.routes).prefix, "10.24.0.0/16")

    def test_packet_filter_and_subnet(self):
        p = packet_path("10.24.8.12", "10.24.8.40", 443, self.routes, frozenset({443}))
        self.assertTrue(p["firewall_allows"])
        self.assertTrue(p["same_subnet"])
        self.assertEqual(p["interface"], "eth1")

    def test_blocked_port_and_external_route(self):
        p = packet_path("10.24.8.12", "198.51.100.9", 22, self.routes, frozenset({443}))
        self.assertFalse(p["firewall_allows"])
        self.assertEqual(p["route"], "0.0.0.0/0")
        self.assertFalse(p["same_subnet"])

    def test_ipv6_routing(self):
        routes = (Route("2001:db8:20::/48", "2001:db8:20::1", "eth2"),
                  Route("::/0", "2001:db8:20::1", "eth2"))
        self.assertEqual(longest_prefix("2001:db8:20::5", routes).prefix, "2001:db8:20::/48")

    def test_mixed_ip_versions_require_explicit_translation(self):
        with self.assertRaisesRegex(ValueError, "translation"):
            packet_path("10.0.0.1", "2001:db8::1", 443, self.routes, frozenset({443}))

    def test_address_scope(self):
        self.assertTrue(private_address("10.2.3.4"))
        self.assertTrue(ip_network("192.168.1.0/24").is_private)
        self.assertFalse(private_address("8.8.8.8"))

    def test_invalid_port(self):
        with self.assertRaises(ValueError):
            packet_path("10.24.8.1", "10.24.8.2", 0, self.routes, frozenset())
