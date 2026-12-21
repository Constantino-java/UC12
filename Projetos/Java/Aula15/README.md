# Aula 15 — Modelagem e regras de pedidos

A Aula 15 contém três conjuntos de arquivos com nomes de classes repetidos porque representam etapas diferentes da atividade. Eles **não são pastas duplicadas** e devem ser compilados separadamente.

## Organização

| Pasta | Finalidade |
|---|---|
| `Modelagem` | Modelo inicial de Cliente, Produto e Pedido, usado na etapa de modelagem. |
| `DesafioIntermediario` | Implementação intermediária com cadastro de cliente e produto. |
| `DesafioAvançadoo` | Desafio avançado com itens de pedido, estoque, totalização e transições de estado. |

Não mova classes entre essas pastas nem compile todos os arquivos de uma só vez: há classes com os mesmos nomes e implementações próprias de cada etapa.

## Desafio avançado

A pasta `DesafioAvançadoo` contém:

- `Cliente`: dados de cliente validados e imutáveis.
- `Produto`: cadastro, preço, categoria e operações de estoque.
- `Pedido`: itens, total, status ABERTO/FINALIZADO/CANCELADO e regras de transição.
- `PedidoTestes`: testes automatizados das regras críticas.
- `DesafioAvancadoTechStore`: cenário demonstrativo.

### Regras verificadas

- Código de pedido e código de produto devem ser positivos.
- Cliente e produto não podem ser nulos; quantidade deve ser positiva.
- A quantidade acumulada respeita o estoque da instância de produto já vinculada ao item.
- O total é validado antes da alteração do pedido para evitar atualização parcial por overflow.
- O preço unitário do item é preservado no momento em que ele é adicionado ao pedido.
- Pedido finalizado baixa estoque uma única vez; cancelamento após finalização estorna estoque.
- Pedido aberto pode ser cancelado sem movimentar estoque.
- Pedidos finalizados ou cancelados não podem ser alterados.

### Compilar e executar os testes

A partir da raiz do repositório:

```bash
cd "Projetos/Java/Aula15/DesafioAvançadoo"
mkdir -p build
javac -encoding UTF-8 -d build Cliente.java Produto.java Pedido.java PedidoTestes.java
java -cp build PedidoTestes
```

Para executar o cenário demonstrativo, compile também `DesafioAvancadoTechStore.java` e execute `java -cp build DesafioAvancadoTechStore`.
