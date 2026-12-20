# Desafio Intermediário — Módulo MVC TechStore (Aula 19)

Aplicação Java em terminal organizada em pacotes **MVC** para controle de estoque da **TechStore**, permitindo consultar saldo, registrar vendas válidas e recusar vendas inválidas.

- **Autor:** Rafael Constantino — Senac Tech (Porto Alegre – RS)
- **Unidade Curricular:** UC12 (Turma 14330, 2026)
- **GitHub:** [Constantino-java](https://github.com/Constantino-java)
- **Licença:** MIT

## Estrutura de pacotes

- `techstore.model.Produto`: encapsula código, nome, preço e estoque; valida invariantes no construtor e aplica regras de venda em `vender(int quantidade)`.
- `techstore.view.ProdutoView`: exibe menus/resultados e lê entradas pelo terminal com tratamento de `NumberFormatException`. Não importa `Produto`, impedindo acesso direto ao estoque.
- `techstore.controller.ProdutoController`: coordena o fluxo entre View e Model sem duplicar regras de negócio.
- `techstore.Main`: instancia `Produto`, `ProdutoView` e `ProdutoController` e encerra o `Scanner` no `finally`.

### Por que `dao` e `util` não foram criados?

O módulo trabalha com um único produto em memória (sem persistência), portanto um `DAO` agora criaria uma camada fictícia. A formatação de moeda (`R$`) é exclusiva da saída textual e ficou encapsulada em `ProdutoView`.

## Fluxo MVC

1. `ProdutoView` exibe o menu e captura a opção/quantidade.
2. `ProdutoController` interpreta a opção e chama o método correspondente.
3. `Produto` executa a regra de negócio (valida quantidade e baixa o estoque).
4. `ProdutoController` recebe o total ou a exceção do domínio e solicita à `ProdutoView` a exibição do resultado.

## Como compilar e executar

```bash
mkdir bin
javac -encoding UTF-8 -d bin src/techstore/model/Produto.java src/techstore/view/ProdutoView.java src/techstore/controller/ProdutoController.java src/techstore/Main.java
java -cp bin techstore.Main