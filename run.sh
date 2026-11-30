#!/bin/bash
set -e

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
CLASSES_DIR="$PROJECT_DIR/build/manual-classes"
DRIVER="$PROJECT_DIR/lib/mssql-jdbc-13.2.1.jre11.jar"

if [ -z "${BIGGYM_DB_PASSWORD:-}" ]; then
  echo "Error: define BIGGYM_DB_PASSWORD con la contraseña de SQL Server antes de iniciar." >&2
  exit 1
fi

mkdir -p "$CLASSES_DIR"
find "$PROJECT_DIR/src" -name '*.java' -print0 \
  | xargs -0 javac --release 17 -encoding UTF-8 -cp "$DRIVER" -d "$CLASSES_DIR"

java -cp "$CLASSES_DIR:$DRIVER:$PROJECT_DIR/src" biggym.BigGym
