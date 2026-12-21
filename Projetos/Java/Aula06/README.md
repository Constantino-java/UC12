# Aula 06 — Fundamentos da plataforma Java

## Atividade prática 01 — arquitetura Java

1. **JVM:** executa o bytecode dos programas Java.
2. **JRE:** fornece a JVM e as bibliotecas necessárias para executar aplicações.
3. **JDK:** reúne ferramentas de desenvolvimento, incluindo o compilador `javac`, além dos recursos de execução.

## Atividade prática 02 — primeiro programa

Arquivo: `Main.java`.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Olá UC12");
    }
}
```

Execute pelo botão **Run** do VS Code ou pelo terminal:

```bash
javac Main.java
java Main
```

Resultado esperado: `Olá UC12`.

## Atividade prática 03 — compilação manual

Dentro da pasta `Projetos/Java/Aula06`, execute:

```bash
javac Main.java
java Main
```

A compilação cria `Main.class`, que contém bytecode. O comando `java Main` inicia a execução pela JVM. Não inclua a extensão `.class` no comando de execução.

## Atividade prática 04 — estrutura do programa

No exemplo `Main.java`:
- Classe: `Main`.
- Método de entrada: `public static void main(String[] args)`.
- Instrução de saída: `System.out.println("Olá UC12");`.

## Atividade prática 05 — personalização da saída

O arquivo `Atividade05.java` exibe nome, cidade, curso e turma com dados do autor do repositório.

Compile e execute:

```bash
javac -encoding UTF-8 Atividade05.java
java Atividade05
```

## Desafio — perfil do desenvolvedor

O arquivo `PerfilDesenvolvedor.java` apresenta o perfil profissional de Rafael Constantino por meio de múltiplas instruções `System.out.println()`.

Compile e execute:

```bash
javac -encoding UTF-8 PerfilDesenvolvedor.java
java PerfilDesenvolvedor
```

## Organização e execução

Cada arquivo contém uma classe pública independente. Compile o arquivo correspondente à classe que deseja executar e permaneça na pasta `Projetos/Java/Aula06`. Não misture exemplos diferentes em um mesmo arquivo.
