#!/bin/sh
cd "$(dirname "$0")" || exit 1
mkdir -p backend/out && javac -d backend/out backend/core/*.java backend/logs/*.java backend/server/*.java && java -cp backend/out Main
