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

<<<<<<< HEAD
## Compilar

Execute dentro desta pasta:
=======
## Conceitos praticados

- Leitura de dados pelo terminal com `Scanner`.
- Listas dinâmicas com `ArrayList` e `LinkedList`.
- Operações de inclusão, consulta, remoção e iteração em listas.
- Conversão implícita, casting explícito, métodos `parse` e conversão para `String`.
- Validação de nomes, quantidades e preços.
- Cálculo de total, menor preço, maior preço e média.

Os programas interativos aceitam ponto ou vírgula como separador decimal para preços. Valores negativos e valores não finitos são rejeitados. As quantidades de estoque devem ser inteiros não negativos.

## Compilação

Execute dentro desta pasta, usando JDK 17 ou superior:
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

```bash
mkdir -p build
javac -encoding UTF-8 -d build CadastroProdutosTechstore.java CatálogoComercial.java EstoqueInteligenteTechstore.java DesafioIntermediario.java DesafioAvancado.java ExemplosConversoes.java ExercicioLinkedListCidades.java
```

<<<<<<< HEAD
## Executar

Por exemplo:
=======
## Execução
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

```bash
java -cp build CadastroProdutosTechstore
java -cp build EstoqueInteligenteTechstore
java -cp build CatálogoComercial
java -cp build DesafioIntermediario
java -cp build DesafioAvancado
java -cp build ExemplosConversoes
java -cp build ExercicioLinkedListCidades
```

<<<<<<< HEAD
Os programas interativos solicitam os dados pelo terminal. Para preços, é aceito ponto ou vírgula como separador decimal. Os valores de estoque e preços são validados para impedir números negativos e valores não finitos.

## Validação automatizada

O workflow principal compila todos os arquivos e executa cenários de entrada controlada para verificar o cadastro de cinco produtos, a soma de quantidades, a exibição do catálogo, o cálculo da média e a classificação de produtos.
=======
Os programas de cadastro e relatório solicitam dados pelo terminal. Para conferir os exemplos interativos, informe os valores solicitados em cada execução.

## Validação automatizada

O workflow principal compila todos os arquivos da aula e executa cenários de entrada controlada para verificar:

- A remoção de uma cidade e a quantidade restante na `LinkedList`.
- O resultado do casting explícito.
- O cadastro de cinco produtos.
- A soma das quantidades em estoque.
- A exibição do catálogo comercial.
- O cálculo da média dos preços.
- A classificação de produtos premium no desafio avançado.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
