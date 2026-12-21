# Aula 18 — Solução selecionada

A solução selecionada parte da implementação avançada da Aula 16, que reúne `ItemCatalogo`, `ProdutoFisico`, `ServicoInstalacao`, `LicencaSoftware` e `DesafioAvancadoMain`. Ela já utiliza classes, `ArrayList`, estruturas de repetição e regras de validação.

## Melhorias aplicadas

1. **Formatação monetária centralizada:** `formatarMoeda` fica em `ItemCatalogo`, evitando duplicação de localidade e padrão monetário.
2. **Validação de inteiros positivos reutilizada:** `ItemCatalogo.validarInteiroPositivo` concentra a regra usada para duração de serviço, validade e quantidade de dispositivos da licença. A validação de estoque permanece própria, pois aceita zero.
3. **Modalidades centralizadas:** a constante `MODALIDADES`, em `ServicoInstalacao`, evita repetir os nomes das modalidades de instalação e mantém uma mensagem de erro coerente.
4. **Responsabilidades separadas:** o cálculo da soma de preços e a execução dos testes de validação foram extraídos de `main`, deixando o fluxo principal mais simples.

As alterações de refatoração devem preservar os resultados observáveis do programa; mudanças de comportamento precisam ser justificadas como correções funcionais.

## Testes de regressão da refatoração

A classe `TestesSolucaoAula18`, nesta pasta, verifica o comportamento após a refatoração: apresentação dos três tipos de item, formatação monetária, normalização de modalidade, validações de duração, validade, dispositivos e estoque, além da geração do relatório polimórfico. O workflow compila e executa esses testes usando as classes da Aula 16.

**Limite da evidência:** os testes automatizados confirmam os comportamentos listados após a refatoração. O histórico disponível no repositório não contém uma versão anterior separada de todos os arquivos selecionados; portanto, não se afirma que uma comparação automatizada antes/depois tenha sido executada.
