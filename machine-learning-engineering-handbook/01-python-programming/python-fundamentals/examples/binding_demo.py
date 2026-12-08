"""Show names, shared objects and rebinding with a feature list."""


def run_demo() -> tuple[list[str], list[str], list[str]]:
    base = ["latency_ms"]
    alias = base
    snapshot = list(base)
    alias.append("bytes")
    alias = ["errors"]
    return base, snapshot, alias


if __name__ == "__main__":
    base, snapshot, alias = run_demo()
    print(f"base={base}")
    print(f"snapshot={snapshot}")
    print(f"alias={alias}")
