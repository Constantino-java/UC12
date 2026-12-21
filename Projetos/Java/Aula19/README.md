# Aula 19 — Arquitetura MVC TechStore

Aplicação Java de terminal organizada em Model, View e Controller, com DAO em memória e um utilitário de formatação.

## Estrutura

```text
src/techstore/
├── Main.java
<<<<<<< HEAD
<<<<<<< HEAD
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
=======
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc
├── ClienteTestes.java
├── ProdutoIntegracaoTestes.java
├── ProdutoControllerTestes.java
├── controller/
│   ├── ClienteController.java
│   └── ProdutoController.java
├── dao/
│   ├── ProdutoDAO.java
│   └── ProdutoEmMemoriaDAO.java
├── model/
│   ├── Cliente.java
│   └── Produto.java
├── util/
│   └── FormatadorUtil.java
└── view/
    ├── ClienteView.java
    └── ProdutoView.java
<<<<<<< HEAD
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc
```

## Responsabilidades

<<<<<<< HEAD
<<<<<<< HEAD
- **Model — Produto e Cliente:** encapsulam dados; Produto protege a regra de venda e estoque.
- **View — ProdutoView e ClienteView:** recebem/apresentam informações; não alteram diretamente o domínio.
- **Controller — ProdutoController:** coordena consulta e venda, sem duplicar a regra de estoque. **ClienteController** demonstra coordenação de consulta de cliente.
- **DAO — ProdutoDAO:** define operações de acesso aos produtos. **ProdutoEmMemoriaDAO** usa uma coleção local; não afirma persistir em banco de dados.
- **Util — FormatadorUtil:** contém apenas formatação monetária reutilizável.
- **Main:** compõe os objetos e inicia a aplicação.
=======
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc
- **Model — Produto e Cliente:** encapsulam dados e validam suas invariantes; Produto protege a regra de venda e estoque.
- **View — ProdutoView e ClienteView:** recebem/apresentam informações; não alteram diretamente o domínio.
- **Controller — ProdutoController:** coordena consulta e venda, sem duplicar a regra de estoque. **ClienteController** demonstra a coordenação da apresentação de dados de cliente.
- **DAO — ProdutoDAO:** define operações de acesso aos produtos. **ProdutoEmMemoriaDAO** usa uma coleção local; não afirma persistir em banco de dados.
- **Util — FormatadorUtil:** contém apenas formatação monetária reutilizável.
- **Main:** compõe os objetos e inicia o fluxo principal de produtos e estoque.

O fluxo de clientes é apresentado por meio das classes de Model, View e Controller e validado separadamente; ele não é apresentado como cadastro persistente nem como uma funcionalidade integrada ao menu principal.
<<<<<<< HEAD
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc

## Como compilar e executar

A partir da pasta `Projetos/Java/Aula19`:

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin techstore.Main
```

## Testes automatizados

- `ProdutoIntegracaoTestes`: verifica regras do domínio Produto e integração com o DAO em memória.
<<<<<<< HEAD
<<<<<<< HEAD
- `ProdutoControllerTestes`: executa o fluxo do Controller e da View com entradas simuladas, cobrindo consulta, venda válida, venda recusada, produto inexistente e opção não numérica.

O workflow executa as duas classes de teste após compilar todos os arquivos Java do módulo.

## Cenários para validar
=======
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc
- `ProdutoControllerTestes`: executa o fluxo do Controller e da View com entradas simuladas, cobrindo consulta, venda válida, venda recusada, produto inexistente, opção não numérica, quantidades inválidas, catálogo vazio e dependências nulas.
- `ClienteTestes`: verifica validações do domínio Cliente, normalização dos dados, rejeição de código inválido e apresentação de cliente existente ou não encontrado.

O workflow compila todos os arquivos Java do módulo e executa as três classes de teste.

## Cenários para validar manualmente
<<<<<<< HEAD
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
>>>>>>> 45e3c80359b24f53bf86d9710faea1288254c5fc

1. Consultar o catálogo e verificar os três produtos iniciais.
2. Vender quantidade válida do produto 101 e conferir redução do estoque.
3. Tentar vender quantidade superior ao estoque e confirmar que a venda é recusada sem alterar o saldo.
4. Consultar um código inexistente e confirmar mensagem de produto não encontrado.

A View permanece textual. A arquitetura não utiliza Swing, que pertence à Aula 20.
