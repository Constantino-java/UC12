# Aula 13 — Scanner, conversões e Collections

Esta pasta reúne atividades de entrada de dados, conversão de valores e uso de listas dinâmicas.

## Arquivos

- `CadastroProdutosTechstore.java`: cadastra cinco produtos usando `Scanner` e `ArrayList`.
- `EstoqueInteligenteTechstore.java`: recebe produtos e quantidades e gera um resumo do estoque.
- `CatálogoComercial.java`: cadastra nome, preço e estoque em listas paralelas e exibe o catálogo.
- `DesafioIntermediario.java`: calcula quantidade, maior preço, menor preço e média dos preços.
- `DesafioAvancado.java`: gera relatório comercial, classifica produtos e agrupa listas de promoção e produtos premium.
- `ExemplosConversoes.java`: demonstra conversão implícita, casting, parse e conversão para texto.
- `ExercicioLinkedListCidades.java`: cria uma `LinkedList` com cinco cidades, exibe a lista, remove um item e informa a quantidade restante.

## Conceitos praticados

- Leitura de dados pelo terminal com `Scanner`.
- Listas dinâmicas com `ArrayList` e `LinkedList`.
- Operações de inclusão, consulta, remoção e iteração em listas.
- Conversão implícita, casting explícito, métodos `parse` e conversão para `String`.
- Validação de nomes, quantidades e preços.
- Cálculo de total, menor preço, maior preço e média.

Os programas interativos que recebem preços aceitam ponto ou vírgula como separador decimal. Os preços devem ser finitos e não negativos; as quantidades de estoque devem ser inteiros não negativos.

## Compilação e execução

Execute dentro desta pasta, usando JDK 17 ou superior:
=======
Use JDK 17 ou superior e execute os comandos dentro desta pasta. Os exemplos abaixo usam Bash (Linux, macOS ou Git Bash). No PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`.
>>>>>>> fdfd3aa5b40382e97bfed2ed187ab31686fb3d43

```bash
mkdir -p build
javac -encoding UTF-8 -d build CadastroProdutosTechstore.java CatálogoComercial.java EstoqueInteligenteTechstore.java DesafioIntermediario.java DesafioAvancado.java ExemplosConversoes.java ExercicioLinkedListCidades.java
```

## Execução

Por exemplo:
=======
Execute cada programa individualmente:
>>>>>>> fdfd3aa5b40382e97bfed2ed187ab31686fb3d43

```bash
java -cp build CadastroProdutosTechstore
java -cp build EstoqueInteligenteTechstore
java -cp build CatálogoComercial
java -cp build DesafioIntermediario
java -cp build DesafioAvancado
java -cp build ExemplosConversoes
java -cp build ExercicioLinkedListCidades
```

Os programas interativos solicitam os dados pelo terminal. Para preços, é aceito ponto ou vírgula como separador decimal; os valores de estoque e preços são validados para impedir números negativos e valores não finitos.

## Validação automatizada

O workflow principal compila todos os arquivos da aula e executa cenários de entrada controlada para verificar:

- A remoção de uma cidade e a quantidade restante na `LinkedList`.
- O resultado do casting explícito.
- O cadastro de cinco produtos.
- A soma das quantidades em estoque.
- A exibição do catálogo comercial.
- O cálculo da média dos preços.
- A classificação de produtos premium no desafio avançado.
