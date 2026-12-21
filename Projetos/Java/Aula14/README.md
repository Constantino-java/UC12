# Aula 14 — Collections e tratamento de exceções

Esta aula integra estruturas especializadas de dados e tratamento de entradas inválidas em aplicações de terminal.

## Arquivos

- `CatalogoTechStore.java`: catálogo sem duplicidades usando `TreeSet`.
- `Filadeatendimentotechstore.java`: fila de clientes com comportamento FIFO usando `Queue`.
- `HistoricoOperacoesTechStore.java`: histórico de operações com comportamento LIFO usando `Stack`.
- `CentralOperacionalTechStore.java`: integração de fila, pilha, `TreeSet` e `TreeMap` em um menu.
- `ExemploTryCatchFinally.java`: demonstra os blocos `try`, `catch` e `finally`.
- `TestesAula14.java`: testes de estruturas, validações, menus e cenários inválidos.

## Menu da central operacional

| Opção | Ação |
|---:|---|
| 1 | Adicionar cliente |
| 2 | Atender cliente |
| 3 | Registrar operação |
| 4 | Mostrar histórico |
| 5 | Mostrar produtos |
| 0 | Sair |

## Compilar e executar

Execute dentro desta pasta:

```bash
mkdir -p build
javac -encoding UTF-8 -d build CatalogoTechStore.java Filadeatendimentotechstore.java HistoricoOperacoesTechStore.java CentralOperacionalTechStore.java ExemploTryCatchFinally.java TestesAula14.java
java -cp build TestesAula14
java -cp build CentralOperacionalTechStore
```

Os programas interativos recebem dados pelo terminal. A central encerra de forma controlada quando a entrada termina (EOF), e os testes cobrem opções não numéricas, estruturas vazias, duplicidades e operações inválidas.
