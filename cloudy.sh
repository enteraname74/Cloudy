#!/usr/bin/env bash

set -euo pipefail

script_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"

if [[ $# -gt 1 ]]; then
    echo "Usage: $0 [path-to-env-file]" >&2
    echo "Without an argument, a .env file in the current directory, then next to the script, is used." >&2
    exit 1
fi

if [[ $# -eq 1 ]]; then
    env_file="$1"
    if [[ ! -f "$env_file" ]]; then
        echo "Environment file not found: $env_file" >&2
        exit 1
    fi
elif [[ -f "$PWD/.env" ]]; then
    env_file="$PWD/.env"
elif [[ -f "$script_dir/.env" ]]; then
    env_file="$script_dir/.env"
else
    echo "No env file given and no .env found in $PWD or $script_dir" >&2
    echo "Usage: $0 [path-to-env-file]" >&2
    exit 1
fi

echo "Using environment file: $env_file"

set -a
# shellcheck disable=SC1090
source "$env_file"
set +a

exec "$script_dir/gradlew" :controller:run
