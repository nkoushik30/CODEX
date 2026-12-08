import unittest
from socket_echo import loopback_servers, tcp_echo, udp_echo


class LoopbackTransportTests(unittest.TestCase):
    def test_tcp_framing_recovers_messages_across_split_writes(self):
        messages = ["one", "a much longer second message", ""]
        with loopback_servers() as (tcp, _udp):
            self.assertEqual(tcp_echo(tcp, messages), messages)

    def test_udp_keeps_each_datagram_payload(self):
        messages = ["first", "second"]
        with loopback_servers() as (_tcp, udp):
            self.assertEqual(udp_echo(udp, messages), messages)


if __name__ == "__main__":
    unittest.main()
