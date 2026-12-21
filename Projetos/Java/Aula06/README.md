# Aula 06 — Fundamentos da plataforma Java

## Atividade prática 01 — arquitetura Java

1. **JVM:** executa o bytecode dos programas Java.
2. **JRE:** fornece a JVM e as bibliotecas necessárias para executar aplicações.
3. **JDK:** reúne ferramentas de desenvolvimento, incluindo o compilador `javac`, além dos recursos de execução.

## Atividade prática 02 — primeiro programa

Salve como `Main.java`:

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Olá UC12");
    }
}
```

Execute pelo botão Run do VS Code.

## Atividade prática 03 — compilação manual

No terminal, dentro da pasta que contém `Main.java`:

```bash
javac Main.java
java Main
```

A compilação cria `Main.class`, que contém bytecode. O comando `java Main` inicia a execução pela JVM. Não inclua a extensão `.class` no comando de execução.

## Atividade prática 04 — estrutura do programa

No exemplo acima:
- Classe: `Main`.
- Método de entrada: `public static void main(String[] args)`.
- Instrução de saída: `System.out.println("Olá UC12");`.

## Atividade prática 05 — personalização

O programa deve exibir nome, cidade, curso e turma. O exemplo utiliza dados fictícios, que podem ser substituídos pelos dados que o estudante deseja apresentar.

Arquivo: `Atividade05.java`.

```java
public class Atividade05 {
    public static void main(String[] args) {
        System.out.println("Nome: Marina Oliveira (dado fictício)");
        System.out.println("Cidade: Porto Alegre - RS");
        System.out.println("Curso: Técnico em Desenvolvimento de Sistemas");
        System.out.println("Turma: UC12 - Desenvolvimento de Sistemas");
    }
}
```

Compile e execute na pasta do arquivo:

```bash
javac Atividade05.java
java Atividade05
```

## Desafio — perfil do desenvolvedor

O desafio apresenta um perfil profissional usando instruções de saída.

Arquivo: `PerfilDesenvolvedor.java`.

```java
public class PerfilDesenvolvedor {
    public static void main(String[] args) {
        System.out.println("PERFIL DO DESENVOLVEDOR");
        System.out.println("Nome: Marina Oliveira (dado fictício)");
        System.out.println("Cidade: Porto Alegre - RS");
        System.out.println("Curso: Técnico em Desenvolvimento de Sistemas");
        System.out.println("Objetivo Profissional: atuar no desenvolvimento de software.");
        System.out.println("********************************");
    }
}
```

Compile e execute:

```bash
javac PerfilDesenvolvedor.java
java PerfilDesenvolvedor
```

Cada exemplo é independente. Compile o arquivo correspondente à classe pública; não misture exemplos diferentes em um mesmo arquivo.
