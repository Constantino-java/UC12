# Aula 12 — Métodos, modularização e matrizes

Esta aula reúne exemplos de métodos, parâmetros, validação de dados e matrizes bidimensionais aplicados ao mapa de ocupação de um depósito.

## Arquivos

- `BibliotecaTechStore.java`: organiza mensagens em métodos independentes.
- `Atividadepratica02.java`: recebe arrays por parâmetro e analisa produtos disponíveis.
- `Atividadepratica03.java`: percorre e exibe um mapa bidimensional.
- `MapaOcupacaoCentroDistribuicao.java`: apresenta os corredores e posições do depósito.
- `PainelGerencialDeposito.java`: conta posições livres e ocupadas e calcula o percentual de ocupação.

## Conceitos praticados

- Criação de métodos e separação de responsabilidades.
- Parâmetros e argumentos.
- Métodos com retorno, como os contadores de posições.
- Arrays bidimensionais e percorrimento por linhas e colunas.
- Validação de dimensões, linhas nulas e valores permitidos no mapa.

No mapa, `L` representa uma posição livre e `O` uma posição ocupada.

## Compilar e executar

Execute dentro desta pasta:

```bash
mkdir -p build
javac -encoding UTF-8 -d build BibliotecaTechStore.java Atividadepratica02.java Atividadepratica03.java MapaOcupacaoCentroDistribuicao.java PainelGerencialDeposito.java
java -cp build BibliotecaTechStore
java -cp build Atividadepratica02
java -cp build Atividadepratica03
java -cp build MapaOcupacaoCentroDistribuicao
java -cp build PainelGerencialDeposito
```

O painel gerencial apresenta o total de posições livres e ocupadas e a taxa percentual de ocupação do depósito.
