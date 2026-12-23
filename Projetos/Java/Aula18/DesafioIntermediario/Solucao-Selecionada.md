# Aula 18 — Solução selecionada

A solução selecionada parte da implementação avançada da Aula 16, que reúne `ItemCatalogo`, `ProdutoFisico`, `ServicoInstalacao`, `LicencaSoftware` e `DesafioAvancadoMain`. Ela já utiliza classes, `ArrayList`, estruturas de repetição e regras de validação.

## Melhorias aplicadas

1. **Formatação monetária centralizada:** `formatarMoeda` fica em `ItemCatalogo`, evitando duplicação de localidade e padrão monetário.
2. **Validação de inteiros positivos reutilizada:** `validarInteiroPositivo` concentra a regra usada para duração de serviço e valores positivos da licença. A validação de estoque permanece própria, pois aceita zero.
3. **Modalidades centralizadas:** `MODALIDADES_VALIDAS` evita repetir os nomes das modalidades de instalação e mantém uma mensagem de erro coerente.
4. **Responsabilidades separadas:** o cálculo da soma de preços e a execução dos testes de validação foram extraídos de `main`, deixando o fluxo principal mais simples.

As alterações de refatoração devem preservar os resultados observáveis do programa; mudanças de comportamento precisam ser justificadas como correções funcionais.