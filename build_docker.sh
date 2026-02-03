#!/bin/bash
NAMESPACE="${1:-codebase_b1037_app}"
docker build -t "$NAMESPACE" .