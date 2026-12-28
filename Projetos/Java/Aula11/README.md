# Aula 11 — Arrays e classificação de estoque

A aula reúne exercícios de vetores, associação de dados por índice, filtros e classificação de estoque, incluindo um painel com contadores e relatório final.

## Arquivos

- `Atividadepratica01.java`: percorre um array de produtos e exibe o catálogo.
- `AtividadePratica02.java`: relaciona arrays de produtos e quantidades e exibe apenas os disponíveis.
- `Atividadepratica03.java`: filtra pedidos com valor superior ao mínimo definido.
- `DesafioIntermediario.java`: seleciona produtos com estoque igual ou superior ao mínimo da campanha.
- `PainelClassificacaoEstoque.java`: classifica seis produtos e totaliza cada faixa.
- `TestesAula11.java`: verifica os limites das faixas, entradas inválidas e consistência entre os vetores.

## Regras do painel de estoque

| Quantidade | Classificação |
|---:|---|
| 0 | SEM ESTOQUE |
| 1 a 4 | REPOSIÇÃO URGENTE |
| 5 a 9 | ESTOQUE CRÍTICO |
| 10 a 20 | ESTOQUE NORMAL |
| Negativa ou acima de 20 | Entrada inválida |

Os limites são inclusivos. Por exemplo, 4 unidades ainda representam reposição urgente e 5 unidades iniciam a faixa de estoque crítico.

## Compilação e execução

Execute os comandos dentro desta pasta, usando JDK 17 ou superior:
=======
Use JDK 17 ou superior e execute os comandos dentro desta pasta. Os exemplos abaixo usam Bash (Linux, macOS ou Git Bash). No PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`.
>>>>>>> fdfd3aa5b40382e97bfed2ed187ab31686fb3d43

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividadepratica01.java AtividadePratica02.java Atividadepratica03.java DesafioIntermediario.java PainelClassificacaoEstoque.java TestesAula11.java
```

Execute as atividades e os testes:

```bash
java -cp build Atividadepratica01
java -cp build AtividadePratica02
java -cp build Atividadepratica03
java -cp build DesafioIntermediario
java -cp build PainelClassificacaoEstoque
java -cp build TestesAula11
```

## Resultados esperados

- O catálogo inicial apresenta cinco produtos.
- A atividade de disponibilidade exibe somente produtos com estoque maior que zero.
- A atividade de pedidos exibe somente valores superiores a R$ 1.000,00.
- O desafio intermediário aprova três produtos com estoque igual ou superior a dez unidades.
- O painel classifica seis produtos e apresenta a contagem de cada faixa; o relatório informa o total analisado.
- Os testes automatizados devem terminar com a mensagem de aprovação dos testes da Aula 11.

A pasta `build` contém os arquivos compilados e não substitui os fontes Java.
