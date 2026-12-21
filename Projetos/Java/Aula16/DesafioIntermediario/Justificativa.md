# Justificativa da hierarquia de catálogo

Na TechStore, produtos físicos e serviços de instalação são elementos comercializáveis que compartilham descrição, preço e a necessidade de aparecer em um catálogo único. Por isso, a herança representa uma relação legítima de especialização.

- **ProdutoFisico é um ItemCatalogo:** herda descrição, preço e apresentação, especializando o comportamento com controle de estoque em unidades.
- **ServicoInstalacao é um ItemCatalogo:** herda os dados básicos, mas não possui estoque físico; acrescenta duração em minutos e modalidade de atendimento.

Em contraste, conceitos que não são especializações de item ficam fora dessa hierarquia: um **Pedido tem itens** (composição) e um **Cliente realiza pedidos** (associação).