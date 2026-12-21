# Aula 18 — Exercícios de compreensão

## Qualidade e refatoração

- **Funcionamento correto versus manutenção:** funcionamento correto é qualidade externa (resultados e comportamento adequados); facilidade de manutenção é qualidade interna (clareza, modularidade, testabilidade e facilidade de mudança).
- **Nomes descritivos:** explicitam domínio e intenção, reduzem erros e seguem convenções Java: PascalCase, camelCase e UPPER_SNAKE_CASE.
- **Refatoração versus alteração funcional:** refatorar melhora a estrutura interna preservando o comportamento observável. Alteração funcional adiciona recursos ou corrige requisitos.
- **Extração de método e coesão:** reunir instruções com uma única intenção clara separa responsabilidades, como validação, cálculo e impressão.
- **Risco da duplicação:** regras copiadas podem evoluir de forma inconsistente. Antes de abstrair, confirme se os trechos representam a mesma regra de negócio.
- **Quando mais métodos pioram a leitura:** métodos minúsculos ou dependências ocultas podem fragmentar o fluxo. O critério é a coesão, não a quantidade de métodos.
- **Verificação da refatoração:** registre casos normais, limites e inválidos antes de editar; faça mudanças pequenas; reexecute os mesmos casos e compare resultados com `git diff`, `git status` e commits descritivos.
- **Comentários versus código claro:** comentários devem explicar razões, restrições e decisões, não repetir instruções óbvias. O README complementa o código com propósito, execução, requisitos e escolhas.