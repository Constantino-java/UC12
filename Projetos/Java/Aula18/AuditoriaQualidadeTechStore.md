# Aula 18 — Auditoria de qualidade TechStore

## Escopo

A revisão considera os modelos e collections desenvolvidos nas Aulas 15 a 17. O objetivo é melhorar a qualidade interna sem acrescentar regras funcionais não solicitadas.

## Melhorias priorizadas

1. **Encapsulamento e invariantes:** os atributos de `Produto`, `Pedido`, `Cliente`, `Venda` e `Servico` permanecem privados; construtores e métodos validam dados antes de alterar o estado.
2. **Validação de valores numéricos:** preços, quantidades, códigos, duração e totais rejeitam valores inválidos, negativos quando não permitidos ou não finitos.
3. **Responsabilidade por domínio:** operações de venda e estoque ficam nos objetos de domínio, não em mensagens de terminal.
4. **Proteção de coleções:** o pedido expõe uma visão não modificável de seus itens, evitando que código externo limpe ou altere diretamente a coleção interna.
5. **Polimorfismo por contrato:** relatórios de comprovantes percorrem `List<Comprovante>` e chamam `gerarDescricao()`, sem condicionais que identifiquem a classe concreta.
6. **Métodos coesos e nomes claros:** relatórios, validações e cálculos são separados em operações com intenção explícita.

## Cenários de verificação

- Venda com quantidade válida reduz estoque e calcula total.
- Venda acima do estoque é recusada e não altera o saldo.
- Preço negativo, infinito ou NaN é rejeitado.
- Código ou quantidade não positiva é rejeitado.
- Tentativa de alterar a lista de itens por meio da visão pública é bloqueada.
- Relatório polimórfico apresenta vendas e serviços pela mesma interface.

## Evidências no repositório

- Aula 15: `DesafioAvancadoTechStore.java`, `Pedido.java`, `Produto.java` e `Cliente.java`.
- Aula 16: `DesafioIntermediarioMain.java` e `DesafioAvancadoMain.java`.
- Aula 17: `DesafioIntermediarioMain.java`, `Venda.java`, `Servico.java` e `Comprovante.java`.

As melhorias descritas nesta auditoria devem ser conferidas nos arquivos e testes indicados acima. O histórico Git permite acompanhar as alterações versionadas. Esta auditoria não introduz MVC, conteúdo reservado à Aula 19.
