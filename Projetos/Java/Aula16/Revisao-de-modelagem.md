# Aula 16 — Revisão de modelagem

## Veredito técnico: rejeitar a proposta de Pedido herdar de Produto

Não existe relação “é um tipo de”: herança exige especialização legítima. Um Pedido não é um Produto; ele agrupa produtos e serviços, portanto a relação adequada é “tem um”.

### Justificativas

1. **Incompatibilidade de comportamento:** se Pedido estendesse Produto, métodos que esperam um Produto também aceitariam Pedido. Porém, um pedido não tem estoque unitário nem um único preço de catálogo; ele consolida quantidades e preços de vários itens.
2. **Acoplamento indevido:** alterações nas regras de Produto, como controle de estoque ou atributos de logística, afetariam diretamente Pedido.
3. **Limite da herança simples:** Java permite apenas uma superclasse direta. Usar Produto como superclasse de Pedido impediria outras hierarquias legítimas no futuro.

A modelagem recomendada é representar Pedido por composição, mantendo uma coleção de itens, e Cliente por associação com os pedidos que realiza.