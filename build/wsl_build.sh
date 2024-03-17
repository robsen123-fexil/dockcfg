#!/bin/bash
set -eu
cd "$(dirname "$0")/.."
mvn -B -q test package
echo "Maven build OK"
