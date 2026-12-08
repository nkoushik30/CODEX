"""Inspect compilation, function metadata and a CPython runtime trace."""

import dis
import sys

SOURCE = "def scale(value, factor=2):\n    return value * factor\n"


def make_scale():
    code = compile(SOURCE, "<handbook scale demo>", "exec")
    namespace = {"__name__": "scale_demo"}
    exec(code, namespace)
    return namespace["scale"]


def main() -> None:
    scale = make_scale()
    print(f"implementation={sys.implementation.name}")
    print(f"arguments={scale.__code__.co_varnames[:scale.__code__.co_argcount]}")
    print(f"defaults={scale.__defaults__}")
    print(f"result={scale(4)}")
    dis.dis(scale)


if __name__ == "__main__":
    main()
