# CHESS-CAFT

Extensão do Eclipse CHESS para co-garantia de safety e security com Component Attack Fault Trees (CAFTs).

## Conteúdo

| Pasta | O que guarda |
| --- | --- |
| `upstream/` | Eclipse CHESS, como submódulo Git, fixo num commit da branch `devel`. Não é modificado neste repositório. |
| `patches/` | Mudanças na base do CHESS (`org.polarsys.chess.chessmlprofile` e `org.polarsys.chess.contracts.profile`), geradas com `git format-patch`. |
| `plugins/`, `features/`, `releng/` | Plugins, feature e site de atualização da extensão (`br.ufjf.chess.caft.*`). |
| `prototype/` | Protótipos de teste. |
| `scripts/` | Aplicação e exportação dos patches. |

## Como montar

```
git clone --recurse-submodules <URL deste repositório>
cd chess-caft
./scripts/aplicar-patches.sh
```

Depois, importe no Eclipse (*File > Import > Existing Projects into Workspace*) os plugins da base a partir de `upstream/` e os plugins de `plugins/`.

## Ambiente

- Eclipse: (preencher)
- Java: (preencher)
- Papyrus e demais dependências do CHESS: (preencher)

## Licença

O Eclipse CHESS é distribuído sob a Eclipse Public License 2.0 (EPL-2.0). Os patches modificam arquivos do CHESS e seguem a mesma licença, com os cabeçalhos originais preservados.

Commit do CHESS usado: (preencher)
