# Aula 12 — Métodos, modularização e matrizes

Esta aula reúne exemplos de métodos, parâmetros, validação de dados e matrizes bidimensionais aplicados ao mapa de ocupação de um depósito.

## Arquivos

- `BibliotecaTechStore.java`: organiza mensagens em métodos independentes.
<<<<<<< HEAD
- `Atividadepratica02.java`: recebe arrays por parâmetro e analisa produtos disponíveis.
=======
- `Atividadepratica02.java`: recebe arrays por parâmetro, valida os dados e analisa produtos disponíveis.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
- `Atividadepratica03.java`: percorre e exibe um mapa bidimensional.
- `MapaOcupacaoCentroDistribuicao.java`: apresenta os corredores e posições do depósito.
- `PainelGerencialDeposito.java`: conta posições livres e ocupadas e calcula o percentual de ocupação.

## Conceitos praticados

- Criação de métodos e separação de responsabilidades.
- Parâmetros e argumentos.
- Métodos com retorno, como os contadores de posições.
- Arrays bidimensionais e percorrimento por linhas e colunas.
<<<<<<< HEAD
- Validação de dimensões, linhas nulas e valores permitidos no mapa.

No mapa, `L` representa uma posição livre e `O` uma posição ocupada.

## Compilar e executar

Execute dentro desta pasta:
=======
- Validação de matrizes nulas, linhas nulas e caracteres permitidos.

No mapa, `L` representa uma posição livre e `O` representa uma posição ocupada. Cada linha representa um corredor, e cada caractere representa uma posição.

## Compilação

Execute dentro desta pasta, usando JDK 17 ou superior:
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

```bash
mkdir -p build
javac -encoding UTF-8 -d build BibliotecaTechStore.java Atividadepratica02.java Atividadepratica03.java MapaOcupacaoCentroDistribuicao.java PainelGerencialDeposito.java
<<<<<<< HEAD
=======
```

## Execução

```bash
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
java -cp build BibliotecaTechStore
java -cp build Atividadepratica02
java -cp build Atividadepratica03
java -cp build MapaOcupacaoCentroDistribuicao
java -cp build PainelGerencialDeposito
```

<<<<<<< HEAD
O painel gerencial apresenta o total de posições livres e ocupadas e a taxa percentual de ocupação do depósito.
=======
## Resultados esperados

- A biblioteca exibe as mensagens de boas-vindas, nome da empresa e versão do sistema.
- As atividades com arrays exibem os produtos disponíveis e o mapa de ocupação.
- O mapa do centro de distribuição apresenta quatro corredores.
- O painel gerencial apresenta 6 posições livres, 10 ocupadas e taxa de ocupação de 62,5% (62.5% na saída formatada pelo programa).

Os métodos de validação rejeitam mapas nulos, linhas nulas e caracteres diferentes de `L` e `O`.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
