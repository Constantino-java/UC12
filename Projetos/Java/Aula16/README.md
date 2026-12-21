# Aula 16 — Herança e polimorfismo

## Desafio intermediário
O catálogo especializado usa `ItemCatalogo` como classe-base e `ProdutoFisico` e `ServicoInstalacao` como especializações. Os dois tipos compartilham descrição e preço, mas apresentam informações específicas. `DesafioIntermediarioMain` armazena referências `ItemCatalogo` em uma coleção e chama `apresentar()` sem condicionais por tipo.

## Desafio avançado
`LicencaSoftware` acrescenta uma terceira especialização. `DesafioAvancadoMain` gera relatório com seis itens sem alterar o laço de apresentação.

## Especialização e comportamento

- `ItemCatalogo` centraliza descrição e preço, comuns a todos os itens.
- `ProdutoFisico` acrescenta a quantidade em estoque.
- `ServicoInstalacao` acrescenta duração e modalidade de atendimento.
- As subclasses sobrescrevem `apresentar()` com `@Override`, reutilizam `super.apresentar()` e acrescentam apenas seus dados específicos.

## Justificativa
A relação é de especialização: um produto físico, um serviço de instalação e uma licença de software são itens comercializáveis do catálogo. Um pedido, por outro lado, não é um produto; ele contém itens e deve ser modelado por composição.

## Materiais complementares

- `DesafioIntermediario/Justificativa.md`: explica a hierarquia de catálogo e distingue herança, composição e associação.
- `ExerciciosDeCompreensão.md`: registra os conceitos de herança, construtores, sobrescrita, polimorfismo e riscos de modelagem.
- `RelatorioSemCondicionais/Relatorio-sem-condicionais.md`: descreve a estratégia do relatório polimórfico.
- `Revisao-de-modelagem.md`: justifica por que Pedido não deve herdar de Produto.

## Execução
A partir da pasta `DesafioIntermediario`:

```bash
javac ItemCatalogo.java ProdutoFisico.java ServicoInstalacao.java LicencaSoftware.java DesafioIntermediarioMain.java DesafioAvancadoMain.java
java DesafioIntermediarioMain
java DesafioAvancadoMain
```

O desafio avançado mantém a classe-base concreta e não utiliza interfaces ou classes abstratas, respeitando a progressão proposta no pacote da Aula 16.
