# Sudoku em Java
Jogo de Sudoku 9×9 com interface Swing e separação entre regras de negócio e apresentação.

## Executar
Requisitos: JDK 17 ou superior e Maven. Abra o pom.xml no IntelliJ e execute a classe `br.com.sudoku.Main`, ou use `mvn package` e `java -jar target/sudoku-java-1.0.0.jar`.

## Como jogar
Selecione uma célula livre e um número. X apaga a jogada. Números iniciais são protegidos e repetições em linhas, colunas ou blocos são rejeitadas. Reiniciar restaura o tabuleiro; Novo jogo gera outro desafio com solução única.

## Estrutura
- Board: geração, validação, estado e condição de vitória.
- Main: interface gráfica e eventos Swing.

A geração utiliza uma grade válida, permutação de dígitos e remoção de pistas com verificação de unicidade por backtracking.
