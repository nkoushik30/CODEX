#!/usr/bin/env bash
# Read-only Linux host inventory for a learning VM. Output may reveal host details.
set -u

run() {
  printf '\n## %s\n' "$1"
  shift
  if command -v "$1" >/dev/null 2>&1; then
    "$@" 2>&1 || printf '(command returned non-zero: %s)\n' "$?"
  else
    printf '(unavailable: %s)\n' "$1"
  fi
}

run 'Operating system' cat /etc/os-release
run 'Kernel' uname -srmo
run 'Identity' id
run 'Filesystem capacity' df -hT
run 'Memory' free -h
run 'Listening TCP/UDP sockets' ss -lntu
