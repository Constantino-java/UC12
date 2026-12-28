# Aula 12 — Métodos, modularização e matrizes

Esta aula reúne exemplos de métodos, parâmetros, validação de dados e matrizes bidimensionais aplicados ao mapa de ocupação de um depósito.

## Arquivos

- `BibliotecaTechStore.java`: organiza mensagens em métodos independentes.
- `Atividadepratica02.java`: recebe arrays por parâmetro, valida os dados e analisa produtos disponíveis.
- `Atividadepratica03.java`: percorre e exibe um mapa bidimensional.
- `MapaOcupacaoCentroDistribuicao.java`: apresenta os corredores e posições do depósito.
- `PainelGerencialDeposito.java`: conta posições livres e ocupadas e calcula o percentual de ocupação.

## Conceitos praticados

- Criação de métodos e separação de responsabilidades.
- Parâmetros e argumentos.
- Métodos com retorno, como os contadores de posições.
- Arrays bidimensionais e percorrimento por linhas e colunas.
- Validação de dimensões, matrizes nulas, linhas nulas e caracteres permitidos.

No mapa, `L` representa uma posição livre e `O` representa uma posição ocupada. Cada linha representa um corredor, e cada caractere representa uma posição.

## Compilação e execução

Execute dentro desta pasta, usando JDK 17 ou superior:
=======
Use JDK 17 ou superior e execute os comandos dentro desta pasta. Os exemplos abaixo usam Bash (Linux, macOS ou Git Bash). No PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`.
>>>>>>> fdfd3aa5b40382e97bfed2ed187ab31686fb3d43

```bash
mkdir -p build
javac -encoding UTF-8 -d build BibliotecaTechStore.java Atividadepratica02.java Atividadepratica03.java MapaOcupacaoCentroDistribuicao.java PainelGerencialDeposito.java
```

Execute os exemplos:

```bash
java -cp build BibliotecaTechStore
java -cp build Atividadepratica02
java -cp build Atividadepratica03
java -cp build MapaOcupacaoCentroDistribuicao
java -cp build PainelGerencialDeposito
```

## Resultados esperados

- A biblioteca exibe as mensagens de boas-vindas, nome da empresa e versão do sistema.
- As atividades com arrays exibem os produtos disponíveis e o mapa de ocupação.
- O mapa do centro de distribuição apresenta quatro corredores.
- O painel gerencial apresenta 6 posições livres, 10 ocupadas e taxa de ocupação de 62,5% (a saída usa ponto decimal: `62.5%`).

Os métodos de validação rejeitam mapas nulos, linhas nulas e caracteres diferentes de `L` e `O`.
