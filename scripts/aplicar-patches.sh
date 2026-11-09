#!/usr/bin/env bash
# Coloca o CHESS no commit fixado e aplica as mudanças da base (patches/).
# Uso: ./scripts/aplicar-patches.sh [branch]   (padrão: chess_setup)
# Atenção: recria a branch do zero; use só num clone limpo do repositório.
set -e
BRANCH="${1:-chess_setup}"
cd "$(dirname "$0")/.."
git submodule update --init upstream
cd upstream
git checkout -B "$BRANCH"
if ls ../patches/*.patch >/dev/null 2>&1; then
  git am ../patches/*.patch
  echo "Patches aplicados na branch local '$BRANCH' do upstream."
else
  echo "Nenhum patch em patches/. Branch '$BRANCH' criada no commit fixado."
fi
