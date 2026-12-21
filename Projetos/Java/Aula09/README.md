# Aula 09 — Estruturas condicionais

Esta aula pratica decisões com `if`, `if/else`, `else if` e `switch`, aplicadas a cadastros, estoque, classificação de clientes e menus.

## Atividades

- `Atividade01.java`: verifica a idade mínima de 18 anos e informa aprovação ou reprovação.
- `Atividade02.java`: usa `if/else` para indicar disponibilidade de estoque.
- `Atividade03.java`: classifica compras acumuladas: R$ 5.000,00 ou mais = Ouro; R$ 2.000,00 ou mais = Prata; abaixo disso = Bronze.
- `MenuSwitch.java`: menu com opções fixas para novo pedido, consulta e exclusão.
- `DesafioDaAula.java`: recebe o valor acumulado e classifica o cliente. No desafio, as faixas são estritas: acima de R$ 5.000,00 = Ouro; acima de R$ 2.000,00 = Prata; demais = Bronze.

## Conceitos essenciais

- Use `if/else` para duas alternativas.
- Use `else if` quando houver várias condições ou faixas.
- Use `switch` para selecionar entre opções fixas de um menu.
- Em cada cadeia condicional, a ordem das condições importa: verifique primeiro a faixa mais alta.
- O desafio aceita ponto ou vírgula decimal e rejeita entradas não numéricas, negativas e não finitas.

Exemplo de menu:

```java
int opcao = 2;
switch (opcao) {
    case 1 -> System.out.println("Novo pedido");
    case 2 -> System.out.println("Consultar pedido");
    case 3 -> System.out.println("Excluir pedido");
    default -> System.out.println("Opção inválida");
}
```

## Compilar e executar

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividade01.java Atividade02.java Atividade03.java DesafioDaAula.java MenuSwitch.java
printf '5200\n' | java -cp build DesafioDaAula
```
