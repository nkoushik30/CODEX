"""Pure address and packet-path estimates for a private lab network."""
from __future__ import annotations

from dataclasses import dataclass
from ipaddress import ip_address, ip_network


@dataclass(frozen=True)
class Route:
    prefix: str
    next_hop: str
    interface: str

    def __post_init__(self) -> None:
        ip_network(self.prefix, strict=False)
        ip_address(self.next_hop)
        if not self.interface:
            raise ValueError("interface is required")


def longest_prefix(destination: str, routes: tuple[Route, ...]) -> Route | None:
    target = ip_address(destination)
    candidates = [route for route in routes
                  if target.version == ip_network(route.prefix, strict=False).version
                  and target in ip_network(route.prefix, strict=False)]
    return max(candidates, key=lambda route: ip_network(route.prefix, strict=False).prefixlen, default=None)


def private_address(address: str) -> bool:
    return ip_address(address).is_private


def packet_path(source: str, destination: str, port: int, routes: tuple[Route, ...],
                allowed_ports: frozenset[int]) -> dict[str, str | int | bool | None]:
    src, dst = ip_address(source), ip_address(destination)
    if src.version != dst.version:
        raise ValueError("this example requires an explicit IPv4 or IPv6 translation path")
    if type(port) is not int or not 1 <= port <= 65_535:
        raise ValueError("invalid transport port")
    route = longest_prefix(destination, routes)
    return {"source": str(src), "destination": str(dst), "port": port,
            "route": route.prefix if route else None,
            "interface": route.interface if route else None,
            "firewall_allows": port in allowed_ports,
            "same_subnet": any(ip_network(r.prefix, strict=False).prefixlen > 0
                                and dst in ip_network(r.prefix, strict=False)
                                and src in ip_network(r.prefix, strict=False) for r in routes)}


if __name__ == "__main__":
    routing = (Route("10.24.0.0/16", "10.24.0.1", "eth0"),
               Route("10.24.8.0/24", "10.24.8.1", "eth1"),
               Route("0.0.0.0/0", "10.24.0.1", "eth0"))
    print(packet_path("10.24.8.12", "10.24.8.40", 443, routing, frozenset({443})))
