# CHESS-CAFT

Extensão do Eclipse CHESS para co-garantia de safety e security com Component Attack Fault Trees (CAFTs).

Não é um programa independente: requer o Eclipse CHESS, branch `devel`, no commit `29b33d7d`.

## Conteúdo

| Pasta | O que guarda |
| --- | --- |
| `plugins/org.polarsys.chess.chessmlprofile` | Cópia modificada do plugin do Eclipse CHESS: nova versão do CHESSML, com os atributos e estereótipos do CAFT |
| `plugins/org.polarsys.chess.contracts.profile` | Cópia modificada do plugin do Eclipse CHESS: atributo `prefRV` no «ComponentInstance» |
| `plugins/br.ufjf.chess.caft.*` | Plugins novos da extensão |
| `features/` | Feature de instalação |
| `prototype/` | Modelo de referência e protótipos de teste |

## Como montar

1. Dentro desta pasta, clone o CHESS na pasta `upstream` (ignorada pelo Git) e fixe o commit usado:
   ```
   git clone https://gitlab.eclipse.org/eclipse/chess/chess.git upstream
   git -C upstream checkout 29b33d7d
   ```
2. Siga o guia de desenvolvimento do CHESS: Eclipse Modeling Tools 2021-03, JDK 11 e target platform `org.polarsys.chess.target.2021-03`. Em `upstream/org.polarsys.chess.parent`, rode:
   ```
   mvn clean install -P Eclipse-2021-03-Java11-devel
   ```
3. No Eclipse, importe os projetos do CHESS a partir de `upstream`, exceto `org.polarsys.chess.chessmlprofile` e `org.polarsys.chess.contracts.profile`. Esses dois são importados de `plugins/`, junto com os plugins `br.ufjf.chess.caft.*`.

## Licença

Os plugins `org.polarsys.chess.*` deste repositório são cópias modificadas de plugins do Eclipse CHESS, distribuídas sob a Eclipse Public License 2.0 (EPL-2.0), com os cabeçalhos originais preservados. O primeiro commit contém as versões originais, e o histórico mostra cada modificação.

Os plugins `br.ufjf.chess.caft.*`: (licença a definir).
