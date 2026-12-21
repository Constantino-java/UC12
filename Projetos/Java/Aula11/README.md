# Aula 11 — Arrays e classificação de estoque

A pasta reúne exercícios de vetores e um painel de classificação de estoque com contadores e relatório final.

## Arquivos

- `Atividadepratica01.java`: percorre um array de produtos e exibe o catálogo.
- `AtividadePratica02.java`: relaciona arrays de produtos e quantidades e exibe apenas os disponíveis.
- `Atividadepratica03.java`: filtra pedidos acima do valor mínimo definido.
- `DesafioIntermediario.java`: seleciona produtos com estoque igual ou superior ao mínimo da campanha.
- `PainelClassificacaoEstoque.java`: classifica seis produtos e totaliza cada faixa.
- `TestesAula11.java`: verifica limites, entradas inválidas e consistência dos dados.

## Regras do painel de estoque

| Quantidade | Classificação |
|---:|---|
| 0 | SEM ESTOQUE |
| 1 a 4 | REPOSIÇÃO URGENTE |
| 5 a 9 | ESTOQUE CRÍTICO |
| 10 a 20 | ESTOQUE NORMAL |
| Negativa ou acima de 20 | Entrada inválida |

## Compilar e executar

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividadepratica01.java AtividadePratica02.java Atividadepratica03.java DesafioIntermediario.java PainelClassificacaoEstoque.java TestesAula11.java
java -cp build TestesAula11
java -cp build PainelClassificacaoEstoque
java -cp build DesafioIntermediario
```

O relatório do painel apresenta o total analisado e a quantidade de produtos em cada classificação. Os testes automatizados verificam os limites das faixas e os casos inválidos.
