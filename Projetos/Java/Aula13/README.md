# Aula 13 — Scanner, conversões e Collections

Esta pasta reúne atividades de entrada de dados, conversão de valores e uso de listas dinâmicas.

## Arquivos

- `CadastroProdutosTechstore.java`: cadastra cinco produtos usando `Scanner` e `ArrayList`.
- `EstoqueInteligenteTechstore.java`: recebe produtos e quantidades e gera um resumo do estoque.
- `CatálogoComercial.java`: cadastra nome, preço e estoque em listas paralelas e exibe o catálogo.
- `DesafioIntermediario.java`: calcula quantidade, maior preço, menor preço e média dos preços.
- `DesafioAvancado.java`: gera relatório comercial, classifica produtos e agrupa listas de promoção e produtos premium.
- `ExemplosConversoes.java`: demonstra conversão implícita, casting, parse e conversão para texto.\n- `ExercicioLinkedListCidades.java`: cria uma `LinkedList` com cinco cidades, exibe a lista, remove um item e informa a quantidade restante.

## Compilar

Execute dentro desta pasta:

```bash
mkdir -p build
javac -encoding UTF-8 -d build CadastroProdutosTechstore.java CatálogoComercial.java EstoqueInteligenteTechstore.java DesafioIntermediario.java DesafioAvancado.java ExemplosConversoes.java ExercicioLinkedListCidades.java
```

## Executar

Por exemplo:

```bash
java -cp build CadastroProdutosTechstore
java -cp build EstoqueInteligenteTechstore
java -cp build CatálogoComercial
java -cp build DesafioIntermediario
java -cp build DesafioAvancado
java -cp build ExemplosConversoes\njava -cp build ExercicioLinkedListCidades
```

Os programas interativos solicitam os dados pelo terminal. Para preços, é aceito ponto ou vírgula como separador decimal. Os valores de estoque e preços são validados para impedir números negativos e valores não finitos.

## Validação automatizada

O workflow principal compila todos os arquivos e executa cenários de entrada controlada para verificar o cadastro de cinco produtos, a soma de quantidades, a exibição do catálogo, o cálculo da média e a classificação de produtos.
