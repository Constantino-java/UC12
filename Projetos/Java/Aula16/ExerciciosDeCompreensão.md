# Aula 16 — Exercícios de compreensão

## Herança e modelagem

- **Herança versus cópia de código:** deve representar uma relação real de especialização (“é um tipo de”). Usá-la apenas para evitar repetição cria dependências artificiais.
- **“É um tipo de” versus “tem um”:** ProdutoFisico é um ItemCatalogo (herança); Pedido tem itens (composição); Cliente realiza Pedido (associação).
- **Construtores:** não são herdados. Cada classe inicializa seus próprios atributos; a subclasse pode chamar `super(...)` para inicializar a parte herdada.
- **`@Override`:** permite ao compilador validar a sobrescrita e deixa explícita a intenção.
- **Polimorfismo:** uma referência de superclasse pode apontar para uma instância de subclasse. Em métodos de instância sobrescritos, executa-se a implementação do tipo real do objeto.
- **Sobrescrita e sobrecarga:** sobrescrita redefine método herdado com assinatura compatível; sobrecarga cria métodos de mesmo nome com parâmetros diferentes.

## Riscos e decisões

Uma hierarquia mal planejada pode propagar mudanças da classe-base para subclasses incompatíveis, aumentar o acoplamento e dificultar a evolução. Deve-se preferir composição quando a relação for “tem um”, como Pedido contendo itens, em vez de Pedido herdar de Produto.