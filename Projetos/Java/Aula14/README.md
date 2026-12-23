# Aula 14 — Collections e tratamento de exceções

Esta aula integra estruturas especializadas de dados e tratamento de entradas inválidas em aplicações de terminal.

## Arquivos

- `CatalogoTechStore.java`: catálogo sem duplicidades usando `TreeSet`.
- `Filadeatendimentotechstore.java`: fila de clientes com comportamento FIFO usando `Queue`.
- `HistoricoOperacoesTechStore.java`: histórico de operações com comportamento LIFO usando `Stack`.
- `CentralOperacionalTechStore.java`: integração de fila, pilha, `TreeSet` e `TreeMap` em um menu.
- `ExemploTryCatchFinally.java`: demonstra os blocos `try`, `catch` e `finally`.
- `TestesAula14.java`: verifica estruturas, validações, menus completos e cenários inválidos com entradas simuladas.

## Menu da central operacional

| Opção | Ação |
|---:|---|
| 1 | Adicionar cliente |
| 2 | Atender cliente |
| 3 | Registrar operação |
| 4 | Mostrar histórico |
| 5 | Mostrar produtos |
| 0 | Sair |

## Compilação e execução

Use JDK 17 ou superior e execute os comandos dentro desta pasta. Os exemplos abaixo usam Bash (Linux, macOS ou Git Bash). No PowerShell, substitua `mkdir -p build` por `New-Item -ItemType Directory -Force build | Out-Null`.

```bash
mkdir -p build
javac -encoding UTF-8 -d build CatalogoTechStore.java Filadeatendimentotechstore.java HistoricoOperacoesTechStore.java CentralOperacionalTechStore.java ExemploTryCatchFinally.java TestesAula14.java
```

Execute os testes e a central:

```bash
java -cp build TestesAula14
java -cp build CentralOperacionalTechStore
```

Os testes automatizados simulam entradas dos menus e verificam cadastro, duplicidades, ordenação, atendimento FIFO, histórico LIFO, opções não numéricas e estruturas vazias. A central e os demais programas interativos encerram de forma controlada quando a entrada termina (EOF).
