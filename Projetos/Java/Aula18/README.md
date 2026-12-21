# Aula 18 — Clean Code e refatoração

## Desafio intermediário: módulo de estoque

O arquivo `../Aula11/PainelClassificacaoEstoque.java` foi refatorado sem alterar as faixas de classificação para os seis produtos do cenário-base.

### Melhorias aplicadas

1. **Constantes de negócio:** os limites de estoque foram nomeados, evitando valores sem contexto.
2. **Validação isolada:** `validarDados` verifica listas, nomes e quantidades antes do processamento.
3. **Regra centralizada:** `classificarEstoque` concentra a classificação e pode ser testada isoladamente.
4. **Responsabilidades separadas:** a exibição de cada produto e do resumo foram extraídas para métodos próprios.
5. **Nomes expressivos:** variáveis e métodos comunicam sua finalidade.
6. **Menos duplicação:** o laço principal percorre uma vez e delega cada tarefa ao método correspondente.

O comportamento original foi mantido no histórico Git; a alteração foi realizada em uma etapa separada para facilitar a comparação por `git diff`.

### Casos de teste da regra

| Estoque | Resultado esperado |
|---:|---|
| 0 | SEM ESTOQUE |
| 1 e 4 | REPOSIÇÃO URGENTE |
| 5 e 9 | ESTOQUE CRÍTICO |
| 10 e 20 | ESTOQUE NORMAL |
| 21 | ACIMA DO ESTOQUE NORMAL |

### Como executar

A partir da pasta `Projetos/Java`:

```bash
javac Aula11/PainelClassificacaoEstoque.java
java -cp Aula11 PainelClassificacaoEstoque
```

### Desafio avançado: auditoria de qualidade

Na revisão das classes das Aulas 15 a 17, priorize e registre as seguintes melhorias:

- manter atributos privados e validar invariantes nos construtores;
- evitar setters para dados que não devem mudar após a criação;
- impedir valores monetários não finitos ou negativos;
- retornar cópias ou visões não modificáveis de coleções internas;
- depender de interfaces nos relatórios polimórficos, evitando condicionais por tipo.

Os testes de entradas inválidas e os relatórios de execução estão nas classes de desafio das Aulas 15, 16 e 17. Não foi introduzido MVC nesta aula.
