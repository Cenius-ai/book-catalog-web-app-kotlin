#!/usr/bin/env bash
set -euo pipefail

echo "==> Building Book Catalog..."
./gradlew build

echo ""
echo "==> Starting server on http://localhost:8080"
echo "    Home:      http://localhost:8080/"
echo "    Books:     http://localhost:8080/books"
echo "    Detail:    http://localhost:8080/books/1"
echo ""

exec ./gradlew run
