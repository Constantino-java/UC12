# Aula 19 — Arquitetura MVC TechStore

Aplicação Java de terminal organizada em Model, View e Controller, com DAO em memória e um utilitário de formatação.

## Estrutura

```text
src/techstore/
├── Main.java
├── ProdutoIntegracaoTestes.java
├── ProdutoControllerTestes.java
├── controller/ProdutoController.java
├── controller/ClienteController.java
├── dao/ProdutoDAO.java
├── dao/ProdutoEmMemoriaDAO.java
├── model/Produto.java
├── model/Cliente.java
├── util/FormatadorUtil.java
├── view/ProdutoView.java
└── view/ClienteView.java
```

## Responsabilidades

- **Model — Produto e Cliente:** encapsulam dados; Produto protege a regra de venda e estoque.
- **View — ProdutoView e ClienteView:** recebem/apresentam informações; não alteram diretamente o domínio.
- **Controller — ProdutoController:** coordena consulta e venda, sem duplicar a regra de estoque. **ClienteController** demonstra coordenação de consulta de cliente.
- **DAO — ProdutoDAO:** define operações de acesso aos produtos. **ProdutoEmMemoriaDAO** usa uma coleção local; não afirma persistir em banco de dados.
- **Util — FormatadorUtil:** contém apenas formatação monetária reutilizável.
- **Main:** compõe os objetos e inicia a aplicação.

## Como compilar e executar

A partir da pasta `Projetos/Java/Aula19`:

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin techstore.Main
```

## Testes automatizados

- `ProdutoIntegracaoTestes`: verifica regras do domínio Produto e integração com o DAO em memória.
- `ProdutoControllerTestes`: executa o fluxo do Controller e da View com entradas simuladas, cobrindo consulta, venda válida, venda recusada, produto inexistente e opção não numérica.

O workflow executa as duas classes de teste após compilar todos os arquivos Java do módulo.

## Cenários para validar

1. Consultar o catálogo e verificar os três produtos iniciais.
2. Vender quantidade válida do produto 101 e conferir redução do estoque.
3. Tentar vender quantidade superior ao estoque e confirmar que a venda é recusada sem alterar o saldo.
4. Consultar um código inexistente e confirmar mensagem de produto não encontrado.

A View permanece textual. A arquitetura não utiliza Swing, que pertence à Aula 20.
