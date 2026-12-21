# Relatório sem condicionais por tipo

O programa valida individualmente os dois tipos por referências de `ItemCatalogo` e reúne itens mistos em um `ArrayList<ItemCatalogo>`. A lógica do relatório fica no método `gerarRelatorio`, deixando o método `main` responsável apenas por coordenar a execução.

A coleção e o relatório demonstram polimorfismo: cada objeto apresenta seus próprios dados por meio do método sobrescrito, sem exigir condicionais para identificar o tipo concreto.