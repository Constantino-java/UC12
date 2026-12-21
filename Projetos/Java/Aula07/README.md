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
