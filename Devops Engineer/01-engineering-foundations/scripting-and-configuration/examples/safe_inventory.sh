#!/usr/bin/env bash
# Read-only inventory of regular files in one directory; no recursive traversal.
set -Eeuo pipefail

usage() {
  printf 'Usage: %s DIRECTORY\n' "$0" >&2
  exit 2
}
[[ $# -eq 1 ]] || usage
root=$1
if [[ ! -d "$root" ]]; then
  printf 'Not a directory: %s\n' "$root" >&2
  exit 1
fi
find "$root" -maxdepth 1 -type f -print0
