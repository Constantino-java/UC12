# Aula 09 — Estruturas condicionais

Esta aula pratica decisões com `if`, `if/else`, `else if` e `switch`, aplicadas a cadastros, estoque, classificação de clientes e menus.

## Atividades

<<<<<<< HEAD
- `Atividade01.java`: verifica a idade mínima de 18 anos e informa aprovação ou reprovação.
=======
- `Atividade01.java`: verifica a idade mínima de 18 anos e informa se a pessoa é maior ou menor de idade.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
- `Atividade02.java`: usa `if/else` para indicar disponibilidade de estoque.
- `Atividade03.java`: classifica compras acumuladas: R$ 5.000,00 ou mais = Ouro; R$ 2.000,00 ou mais = Prata; abaixo disso = Bronze.
- `MenuSwitch.java`: menu com opções fixas para novo pedido, consulta e exclusão.
- `DesafioDaAula.java`: recebe o valor acumulado e classifica o cliente. No desafio, as faixas são estritas: acima de R$ 5.000,00 = Ouro; acima de R$ 2.000,00 = Prata; demais = Bronze.

## Conceitos essenciais

- Use `if/else` para duas alternativas.
- Use `else if` quando houver várias condições ou faixas.
- Use `switch` para selecionar entre opções fixas de um menu.
- Em cada cadeia condicional, a ordem das condições importa: verifique primeiro a faixa mais alta.
<<<<<<< HEAD
- O desafio aceita ponto ou vírgula decimal e rejeita entradas não numéricas, negativas e não finitas.
=======
- O desafio aceita ponto ou vírgula como separador decimal e rejeita entradas não numéricas, negativas e não finitas.

**Atenção às faixas:** a atividade 03 utiliza limites inclusivos (`>=`), enquanto o desafio utiliza limites estritos (`>`). Por isso, os valores exatos de R$ 2.000,00 e R$ 5.000,00 podem resultar em categorias diferentes entre os dois exercícios.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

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

<<<<<<< HEAD
## Compilar e executar
=======
## Compilação e execução

Abra o terminal nesta pasta. Os comandos abaixo são compatíveis com Linux, macOS e Git Bash, com JDK 17 ou superior:
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividade01.java Atividade02.java Atividade03.java DesafioDaAula.java MenuSwitch.java
<<<<<<< HEAD
printf '5200\n' | java -cp build DesafioDaAula
```
=======
```

Execute os exemplos independentes:

```bash
java -cp build Atividade01
java -cp build Atividade02
java -cp build Atividade03
java -cp build MenuSwitch
```

O desafio recebe o valor pelo terminal. Exemplos:

```bash
printf '5200\n' | java -cp build DesafioDaAula
printf '5000\n' | java -cp build DesafioDaAula
printf '2000\n' | java -cp build DesafioDaAula
```

## Cenários para conferir o desafio

| Valor acumulado | Categoria esperada |
|---:|---|
| R$ 5.000,01 | Ouro |
| R$ 5.000,00 | Prata |
| R$ 2.000,01 | Prata |
| R$ 2.000,00 | Bronze |
| R$ 1.500,00 | Bronze |

Também confira que entradas não numéricas, negativas e não finitas são rejeitadas e solicitadas novamente.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
