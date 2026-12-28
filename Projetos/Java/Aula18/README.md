# Aula 18 — Clean Code e refatoração

## Desafio intermediário: módulo de estoque

A pasta `RefatoracaoEstoque` contém uma implementação independente da regra de classificação de estoque. A classe `ModuloEstoque` concentra a classificação em `classificarEstoque` e a montagem do relatório em `gerarRelatorio`. A classe aninhada `Produto` valida nome e quantidade no construtor.

### Melhorias aplicadas

1. **Constantes de negócio:** limites nomeados para evitar números sem contexto.
2. **Validação de entrada:** rejeita lista nula, produto nulo, nome em branco e estoque negativo.
3. **Regra centralizada:** classificação isolada e testável.
4. **Responsabilidades separadas:** relatório não mistura a regra de classificação com a apresentação.
5. **Nomes expressivos:** métodos e variáveis comunicam sua finalidade.
6. **Proteção da coleção:** o relatório é retornado como lista não modificável.

### Faixas e limites testados

| Estoque | Resultado |
|---:|---|
| 0 | SEM ESTOQUE |
| 1 a 4 | REPOSIÇÃO URGENTE |
| 5 a 9 | ESTOQUE CRÍTICO |
| 10 a 20 | ESTOQUE NORMAL |
| 21 ou mais | Entrada rejeitada por estar fora da faixa definida |

Os testes cobrem explicitamente os valores 0, 1, 4, 5, 9, 10, 20 e 21, além de valores negativos e entradas nulas.

### Como executar os testes

Use JDK 17 ou superior. A partir da raiz do repositório, entre na pasta do módulo e compile os arquivos. Os comandos abaixo usam Bash; no PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`.

```bash
cd "Projetos/Java/Aula18/RefatoracaoEstoque"
mkdir -p build
javac -encoding UTF-8 -d build ModuloEstoque.java ModuloEstoqueTestes.java
java -cp build ModuloEstoqueTestes
```

## Materiais complementares

- `DesafioIntermediario/Solucao-Selecionada.md`: descreve as quatro melhorias de refatoração selecionadas.
- `Exercicios-de-compreensao.md`: reúne os conceitos de Clean Code, coesão, duplicação e verificação de refatorações.

## Desafio avançado: auditoria de qualidade

A auditoria complementar das classes e coleções das Aulas 15 a 17 está documentada em [AuditoriaQualidadeTechStore.md](AuditoriaQualidadeTechStore.md). Ela deve ser lida como material complementar, separado da implementação do módulo de estoque.

O MVC não é introduzido nesta aula; a organização em camadas é trabalhada na Aula 19.
