# Aula 18 — Solução selecionada

A solução selecionada parte da implementação avançada da Aula 16, registrada no commit original `cf37380078d19194175cd2f894fd591de95edbdd`. O código original permanece preservado no histórico Git e é recuperado pelo workflow para comparação.

## Melhorias aplicadas

1. **Validação de inteiros positivos centralizada:** `ItemCatalogo.validarInteiroPositivo` concentra a regra usada para duração do serviço, validade e quantidade de dispositivos da licença. A validação de estoque permanece própria, pois aceita zero.
2. **Validação do catálogo separada:** `validarCatalogo` concentra a verificação de coleção nula e itens nulos, evitando repetir essa regra no processamento do relatório.
3. **Cálculo separado da apresentação:** `calcularSomaPrecos` calcula e valida o total em método próprio; `gerarRelatorio` fica responsável por apresentar os itens e o resultado.
4. **Testes de comportamento ampliados:** os cenários cobrem catálogo nulo/vazio, itens nulos, overflow, subclasses e validações de campos.

## Comparação antes e depois

O workflow recupera a versão original do commit `cf37380078d19194175cd2f894fd591de95edbdd`, compila essa versão com a mesma classe `TestesSolucaoAula18` usada na versão atual e executa os mesmos casos de teste nos dois estados. Assim, a verificação de preservação do comportamento fica automatizada e reproduzível.

A comparação não altera o histórico original: a versão anterior permanece identificada pelo commit acima, e as alterações posteriores são registradas em commits separados.

## Execução local

Na pasta `Projetos/Java/Aula16/DesafioIntermediario`, compile as classes do catálogo. Em seguida, compile `TestesSolucaoAula18.java` com essas classes no classpath e execute a classe de testes. O workflow realiza a comparação completa entre a versão original e a atual.
