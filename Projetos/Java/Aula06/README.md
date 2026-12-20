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

O programa deve exibir nome, cidade, curso e turma. Utilize dados fictícios ou substitua os exemplos pelos dados que deseja apresentar.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Nome: Pessoa Exemplo");
        System.out.println("Cidade: Cidade Exemplo");
        System.out.println("Curso: Técnico em Desenvolvimento de Sistemas");
        System.out.println("Turma: Turma Exemplo");
    }
}
```

## Desafio — perfil do desenvolvedor

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("PERFIL DO DESENVOLVEDOR");
        System.out.println("Nome: Pessoa Exemplo");
        System.out.println("Cidade: Cidade Exemplo");
        System.out.println("Curso: Técnico em Desenvolvimento de Sistemas");
        System.out.println("Objetivo Profissional: desenvolver soluções de software.");
        System.out.println("********************************");
    }
}
```

Cada exemplo é independente. Salve um por vez como `Main.java` e compile separadamente, pois todos utilizam o mesmo nome de classe pública.
