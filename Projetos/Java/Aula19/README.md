# Desafio Intermediário — Módulo MVC TechStore (Aula 19)

Aplicação Java de terminal organizada no padrão MVC para consultar o estoque e registrar vendas.

## Estrutura

```text
src/
└── techstore/
    ├── Main.java
    ├── controller/
    │   └── ProdutoController.java
    ├── model/
    │   └── Produto.java
    └── view/
        └── ProdutoView.java
```

## Responsabilidades

- **Model — Produto:** mantém os dados e valida as regras de venda e estoque.
- **View — ProdutoView:** apresenta menus, recebe entradas e exibe resultados.
- **Controller — ProdutoController:** coordena o fluxo entre Model e View.
- **Main:** inicializa os componentes da aplicação.

## Como compilar e executar

Execute os comandos a partir da pasta `Aula19`:

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin src/techstore/model/Produto.java src/techstore/view/ProdutoView.java src/techstore/controller/ProdutoController.java src/techstore/Main.java
java -cp bin techstore.Main
```

É necessário ter o JDK instalado e o comando `javac` disponível no PATH.
