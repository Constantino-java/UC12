# Aula 15 — Modelagem e regras de pedidos

A Aula 15 contém três conjuntos de arquivos com nomes de classes repetidos porque representam etapas diferentes da atividade. Eles **não são pastas duplicadas** e devem ser compilados separadamente.

## Organização

| Pasta | Finalidade |
|---|---|
| `Modelagem` | Modelo inicial de Cliente, Produto e Pedido, usado na etapa de modelagem. |
| `DesafioIntermediario` | Implementação intermediária com cadastro de cliente e produto. |
| `DesafioAvancado` | Desafio avançado com itens de pedido, estoque, totalização e transições de estado. |

Não mova classes entre essas pastas nem compile todos os arquivos de uma só vez: há classes com os mesmos nomes e implementações próprias de cada etapa.

**Sobre os comandos:** cada bloco abaixo deve ser executado a partir da raiz do repositório. Os exemplos usam Bash (Linux, macOS ou Git Bash). No PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`. Retorne à raiz do repositório antes de executar o bloco de outra etapa.
## Modelagem inicial

A pasta `Modelagem` reúne as classes `Cliente`, `Produto` e `Pedido`. O pedido mantém referências ao cliente e ao produto, demonstrando associação entre objetos. Essa etapa contém apenas as classes de modelagem, sem uma classe principal para execução.

Para compilar:

```bash
cd "Projetos/Java/Aula15/Modelagem"
mkdir -p build
javac -encoding UTF-8 -d build Cliente.java Produto.java Pedido.java
```

## Desafio intermediário

A pasta `DesafioIntermediario` contém as classes `Cliente`, `Produto` e `DesafioIntermediarioMain`. O exemplo demonstra encapsulamento, construtores, validações e atualização controlada de atributos.

```bash
cd "Projetos/Java/Aula15/DesafioIntermediario"
mkdir -p build
javac -encoding UTF-8 -d build Cliente.java Produto.java DesafioIntermediarioMain.java
java -cp build DesafioIntermediarioMain
```

>>>>>>> d73896332f09aece592e8dbdef39c02036405722
## Desafio avançado

A pasta `DesafioAvancado` contém:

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
cd "Projetos/Java/Aula15/DesafioAvancado"
mkdir -p build
javac -encoding UTF-8 -d build Cliente.java Produto.java Pedido.java PedidoTestes.java
java -cp build PedidoTestes
```

Para executar o cenário demonstrativo, compile também `DesafioAvancadoTechStore.java` e execute:

```bash
javac -encoding UTF-8 -d build Cliente.java Produto.java Pedido.java PedidoTestes.java DesafioAvancadoTechStore.java
java -cp build DesafioAvancadoTechStore
```

## Observações

- Os comandos pressupõem um JDK 17 ou superior, conforme a configuração de integração contínua do repositório.
- Os diretórios possuem suas próprias classes `Cliente` e `Produto`; mantenha cada compilação restrita à etapa correspondente.
- Os diretórios `build` são gerados localmente e não fazem parte dos arquivos-fonte da atividade.
