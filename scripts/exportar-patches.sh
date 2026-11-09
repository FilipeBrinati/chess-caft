#!/usr/bin/env bash
# Gera patches/ a partir dos commits da branch de trabalho do upstream.
# Uso: ./scripts/exportar-patches.sh [branch]   (padrão: chess_setup)
set -e
BRANCH="${1:-chess_setup}"
cd "$(dirname "$0")/.."
BASE=$(git ls-tree HEAD upstream | awk '{print $3}')
if [ -z "$BASE" ]; then echo "Submódulo upstream não encontrado."; exit 1; fi
rm -f patches/*.patch
git -C upstream format-patch "$BASE".."$BRANCH" -o ../patches
echo "Patches gerados de $BASE até a branch '$BRANCH':"
ls patches/*.patch 2>/dev/null || echo "(nenhum commit novo na branch)"
