#!/usr/bin/env bash
# Gera patches/ a partir dos commits da branch local 'caft' do upstream.
set -e
cd "$(dirname "$0")/.."
BASE=$(git ls-tree HEAD upstream | awk '{print $3}')
if [ -z "$BASE" ]; then echo "Submódulo upstream não encontrado."; exit 1; fi
rm -f patches/*.patch
git -C upstream format-patch "$BASE"..caft -o ../patches
echo "Patches gerados a partir de $BASE:"
ls patches/*.patch 2>/dev/null || echo "(nenhum commit na branch caft)"
