# Aula 18 — Refatoração do módulo de estoque

## Desafio intermediário

O módulo foi organizado para separar responsabilidades e preservar a regra de classificação. A classe `ModuloEstoque` concentra a regra em `classificarEstoque` e gera o relatório em `gerarRelatorio`. A classe aninhada `Produto` protege nome e estoque por validação no construtor.

### Melhorias aplicadas

1. Constantes nomeadas para os limites de estoque.
2. Validação de dados concentrada nos pontos de entrada.
3. Regra de classificação extraída para um método testável.
4. Geração de relatório separada da classificação.
5. Nomes que expressam domínio e intenção.
6. Relatório retornado como lista não modificável.

O painel da Aula 11 também foi refatorado em métodos menores. O histórico Git permite comparar o código anterior e o posterior.

### Testes

`ModuloEstoqueTestes` verifica os limites 0, 1, 4, 5, 9, 10, 20 e 21, além de entradas inválidas e do relatório.

Execute os comandos dentro desta pasta, usando JDK 17 ou superior. No PowerShell, crie a pasta de saída com `New-Item -ItemType Directory -Force build | Out-Null`; no Bash, use `mkdir -p build`.

```bash
mkdir -p build
javac -encoding UTF-8 -d build ModuloEstoque.java ModuloEstoqueTestes.java
java -cp build ModuloEstoqueTestes
```

## Desafio avançado — auditoria

A auditoria complementar está em [AuditoriaQualidadeTechStore.md](../AuditoriaQualidadeTechStore.md), com revisão das classes e collections das Aulas 15 a 17. Não foi introduzido MVC nesta aula.
