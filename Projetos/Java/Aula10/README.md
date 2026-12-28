# Aula 10 — Estruturas de repetição

As três atividades e o desafio estão implementados em arquivos independentes e compiláveis.

<<<<<<< HEAD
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
=======
## Atividades

- `Atividade01.java`: utiliza `for` para gerar as 15 prateleiras.
- `Atividade02.java`: utiliza `for` e `if` para gerar 25 etiquetas de monitores e concluir um lote a cada cinco.
- `Atividade03.java`: utiliza `for`, `if` e o operador módulo para exibir somente os pedidos pares de 1 a 20.
- `ExemplosRepeticao.java`: apresenta exemplos executáveis de `while` e `do-while`.
- `DesafiodaAula.java`: gera 50 etiquetas NOTEBOOK-001 a NOTEBOOK-050, conclui cinco lotes de dez e informa o total processado.

## Diferença entre os laços

- `for`: indicado quando a quantidade de repetições é conhecida.
- `while`: verifica a condição antes de executar e pode não executar nenhuma vez.
- `do-while`: executa o bloco pelo menos uma vez e só depois verifica a condição.

## Compilação e execução

Use JDK 17 ou superior e execute os comandos dentro desta pasta. Os exemplos abaixo usam Bash (Linux, macOS ou Git Bash). No PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`. Os comandos `javac` e `java` permanecem iguais.

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividade01.java Atividade02.java Atividade03.java ExemplosRepeticao.java DesafiodaAula.java
```

Execute cada exemplo individualmente:

```bash
java -cp build Atividade01
java -cp build Atividade02
java -cp build Atividade03
java -cp build ExemplosRepeticao
java -cp build DesafiodaAula
```

A pasta `build` recebe os arquivos compilados e mantém os fontes organizados.

## Resultados esperados

- A primeira atividade exibe as prateleiras de 01 a 15.
- A segunda exibe 25 monitores e cinco mensagens de conclusão de lote.
- A terceira exibe os pedidos pares de 2 a 20.
- O exemplo de repetição apresenta a contagem de 1 a 5 com `while` e `do-while`.
- O desafio exibe 50 notebooks, cinco lotes finalizados e o total de 50 equipamentos processados.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
