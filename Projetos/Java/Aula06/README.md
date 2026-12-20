# Aula 06 — fundamentos de Java

## Ambiente Java

- **JVM (Java Virtual Machine):** executa o bytecode Java.
- **JRE (Java Runtime Environment):** reúne a JVM e as bibliotecas necessárias para executar aplicações.
- **JDK (Java Development Kit):** inclui ferramentas de desenvolvimento, como o compilador, além do ambiente de execução.

## Atividade prática 02 — primeira aplicação

```java
public class Aula06 {
    public static void main(String[] args) {
        System.out.println("Olá, UC12!");
    }
}
```

## Atividade prática 04 — componentes do código

- Classe: `Aula06`
- Método principal: `public static void main(String[] args)`
- Instrução de saída: `System.out.println("Olá, UC12!");`

## Atividade prática 05 — dados de perfil

```java
public class Aula06 {
    public static void main(String[] args) {
        System.out.println("Nome: Pessoa Exemplo");
        System.out.println("Cidade: Porto Alegre");
        System.out.println("Curso: Técnico em Informática");
        System.out.println("Turma: Exemplo");
    }
}
```

## Desafio — perfil do desenvolvedor

```java
public class Aula06 {
    public static void main(String[] args) {
        System.out.println("Nome: Pessoa Exemplo");
        System.out.println("Cidade: Porto Alegre");
        System.out.println("Curso: Técnico em Informática");
        System.out.println("Objetivo: desenvolver conhecimentos em programação Java.");
    }
}
```

> Cada atividade é um exemplo independente. Salve e execute apenas uma classe `Aula06` por vez, pois não é possível manter várias classes públicas com o mesmo nome no mesmo pacote.
