# Aula 10 — Estruturas de repetição

As três atividades e o desafio estão implementados em arquivos independentes e compiláveis.

- `Atividade01.java`: `for` gera as 15 prateleiras.
- `Atividade02.java`: `for` e `if` geram 25 etiquetas de monitores e fecham um lote a cada cinco.
- `Atividade03.java`: `for`, `if` e o operador módulo exibem somente os pedidos pares de 1 a 20.
- `ExemplosRepeticao.java`: exemplos executáveis de `while` e `do-while`.
- `DesafiodaAula.java`: gera 50 etiquetas NOTEBOOK-001 a NOTEBOOK-050, fecha cinco lotes de dez e informa o total.

## Diferença entre os laços
Use `for` quando a quantidade de repetições é conhecida. `while` verifica a condição antes de executar e pode não executar nenhuma vez. `do-while` executa o bloco pelo menos uma vez e só depois verifica a condição.

Exemplos didáticos equivalentes para contar de 1 a 5:

```java
int contadorWhile = 1;
while (contadorWhile <= 5) {
    System.out.println(contadorWhile++);
}

int contadorDoWhile = 1;
do {
    System.out.println(contadorDoWhile++);
} while (contadorDoWhile <= 5);
```

Compile as atividades com Java 17 ou superior usando `javac -encoding UTF-8 *.java`.
