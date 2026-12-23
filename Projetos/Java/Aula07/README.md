<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
# Aula 07 — Variáveis, constantes e tipos de dados

Esta aula demonstra a declaração e a utilização de variáveis, tipos primitivos, `String` e constantes em exemplos contextualizados na TechStore.

## Arquivos

- `Atividade01.java`: cadastro demonstrativo com nome, cidade, telefone e idade.
- `Atividade02.java`: dados de produto usando `String`, `double`, `int` e `boolean`.
- `Atividade03.java`: demonstração de `String`, `int`, `double`, `boolean` e `char`.
- `Desafiodaaula.java`: cadastro demonstrativo com constante de limite de crédito.

Os nomes, telefones, CPFs e demais dados de exemplo são fictícios ou demonstrativos. O CPF exibido é um dado de teste e não deve ser utilizado como identificação real.

## Compilar e executar

Execute dentro desta pasta:

```bash
mkdir -p build
javac -encoding UTF-8 -d build Atividade01.java Atividade02.java Atividade03.java Desafiodaaula.java
java -cp build Atividade01
java -cp build Atividade02
java -cp build Atividade03
java -cp build Desafiodaaula
```

## Conceitos praticados

- Declaração e inicialização de variáveis.
- Tipos primitivos e referências.
- Constantes com `final`.
- Concatenação e formatação de saída.
- Nomes descritivos e convenções de nomenclatura.
=======
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc
=======
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
# Aula 07 — Variáveis, constantes e tipos de dados em Java

## Objetivo

<<<<<<< HEAD
Praticar a declaração e a inicialização de variáveis, a escolha de tipos de dados adequados, o uso de constantes e a exibição de informações em Java, conforme o pacote oficial da Aula 07.

## Atividades práticas

| Arquivo | Conteúdo desenvolvido |
| --- | --- |
| `Atividade01.java` | Cadastro básico com nome, cidade, telefone e idade. |
| `Atividade02.java` | Dados de um produto: nome, preço, quantidade em estoque e situação ativa. |
| `Atividade03.java` | Análise de tipos para CPF (`String`), quantidade (`int`), valor (`double`), situação (`boolean`) e inicial (`char`). |
| `DesafioDaAula.java` | Cadastro demonstrativo de cliente com nome, CPF, idade, limite de crédito e situação ativa. |

## Tipos de dados e boas práticas
=======
Praticar a declaração e a inicialização de variáveis, a escolha de tipos de dados adequados, o uso de constantes e a exibição de informações em Java.

## Atividades práticas

| Arquivo | Conteúdo |
| --- | --- |
| `Atividade01.java` | Cadastro demonstrativo com nome, cidade, telefone e idade. |
| `Atividade02.java` | Dados de um produto com `String`, `double`, `int` e `boolean`. |
| `Atividade03.java` | Exemplos de `String`, `int`, `double`, `boolean` e `char`. |
| `DesafioDaAula.java` | Cadastro demonstrativo de cliente com constante para o limite de crédito. |

## Conceitos praticados
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

- Use `String` para textos e identificadores que podem conter pontuação ou zeros à esquerda, como CPF e telefone.
- Use `int` para quantidades inteiras e idades nos exemplos desta aula.
- Use `double` para valores numéricos com casas decimais nos exercícios introdutórios.
- Use `boolean` para representar estados verdadeiro/falso.
- Use `char` para armazenar um único caractere.
- Use `final` para declarar valores que não devem ser reatribuídos.
<<<<<<< HEAD
- Prefira nomes descritivos em `camelCase` para variáveis e constantes em letras maiúsculas com separação por sublinhado.

Os dados de clientes utilizados nos exemplos são demonstrativos. O CPF apresentado é apenas um valor de teste e não deve ser usado para identificar uma pessoa real.

## Compilar e executar

Abra o terminal na pasta `Projetos/Java/Aula07`. Crie a pasta de saída e compile os quatro arquivos:
=======
- Prefira nomes descritivos em `camelCase` para variáveis e nomes em maiúsculas com sublinhado para constantes.

Os dados pessoais e comerciais apresentados nos exercícios são demonstrativos. O CPF exibido é um valor de teste e não deve ser utilizado para identificar uma pessoa real.

## Compilação e execução

Abra o terminal na pasta `Projetos/Java/Aula07`.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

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
<<<<<<< HEAD
- As variáveis usam tipos compatíveis com os dados armazenados.
- O desafio utiliza `String`, `int`, `double` e `boolean`.
- As informações são exibidas com `System.out.println()` ou `System.out.printf()`.
- A constante de limite de crédito é declarada com `final`.
<<<<<<< HEAD
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc
=======
- As variáveis utilizam tipos compatíveis com os dados armazenados.
- O desafio utiliza `String`, `int`, `double` e `boolean`.
- As informações são exibidas com `System.out.println()` ou `System.out.printf()`.
- O limite de crédito padrão é declarado com `final`.
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
