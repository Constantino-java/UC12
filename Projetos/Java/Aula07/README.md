# Aula 07 — Variáveis, constantes e tipos de dados em Java

## Objetivo

Praticar a declaração e a inicialização de variáveis, a escolha de tipos de dados adequados, o uso de constantes e a exibição de informações em Java.

## Atividades práticas

| Arquivo | Conteúdo |
| --- | --- |
| `Atividade01.java` | Cadastro demonstrativo com nome, cidade, telefone e idade. |
| `Atividade02.java` | Dados de um produto com `String`, `double`, `int` e `boolean`. |
| `Atividade03.java` | Exemplos de `String`, `int`, `double`, `boolean` e `char`. |
| `DesafioDaAula.java` | Cadastro demonstrativo de cliente com constante para o limite de crédito. |

## Conceitos praticados

- Use `String` para textos e identificadores que podem conter pontuação ou zeros à esquerda, como CPF e telefone.
- Use `int` para quantidades inteiras e idades nos exemplos desta aula.
- Use `double` para valores numéricos com casas decimais nos exercícios introdutórios.
- Use `boolean` para representar estados verdadeiro/falso.
- Use `char` para armazenar um único caractere.
- Use `final` para declarar valores que não devem ser reatribuídos.
- Prefira nomes descritivos em `camelCase` para variáveis e nomes em maiúsculas com sublinhado para constantes.

Os dados pessoais e comerciais apresentados nos exercícios são demonstrativos. O CPF exibido é um valor de teste e não deve ser utilizado para identificar uma pessoa real.

## Compilação e execução

Abra o terminal na pasta `Projetos/Java/Aula07`.

**Windows (PowerShell):**

```powershell
New-Item -ItemType Directory -Force build
javac -encoding UTF-8 -d build Atividade01.java Atividade02.java Atividade03.java DesafioDaAula.java
```

**Linux/macOS (ou Git Bash):**

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividade01.java Atividade02.java Atividade03.java DesafioDaAula.java
```

Execute cada atividade conforme necessário:

```bash
java -cp build Atividade01
java -cp build Atividade02
java -cp build Atividade03
java -cp build DesafioDaAula
```

## Critérios de conferência

- Todos os arquivos compilam sem erros.
- As variáveis utilizam tipos compatíveis com os dados armazenados.
- O desafio utiliza `String`, `int`, `double` e `boolean`.
- As informações são exibidas com `System.out.println()` ou `System.out.printf()`.
- O limite de crédito padrão é declarado com `final`.
