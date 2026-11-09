#!/usr/bin/env bash
# Coloca o CHESS no commit fixado e aplica as mudanças da base (patches/).
set -e
cd "$(dirname "$0")/.."
git submodule update --init upstream
cd upstream
git checkout -B caft
if ls ../patches/*.patch >/dev/null 2>&1; then
  git am ../patches/*.patch
  echo "Patches aplicados na branch local 'caft' do upstream."
else
  echo "Nenhum patch em patches/. Branch 'caft' criada no commit fixado."
fi
