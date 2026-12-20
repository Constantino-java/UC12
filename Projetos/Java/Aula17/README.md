# Aula 17 — Interfaces e classes abstratas

## Interface e polimorfismo
`Comprovante` define o contrato `gerarDescricao()`, implementado por `Venda` e `Servico`. `DesafioIntermediarioMain` armazena pelo menos quatro operações de tipos diferentes em uma lista de `Comprovante` e gera um relatório sem testar tipos concretos.

## Exercícios de abstração
`Identificavel` é implementada por `ProdutoIdentificavel` e `ClienteIdentificavel`. A classe abstrata `Registro` concentra código validado e exige o método `resumir()`. `RegistroVenda`, `RegistroServico` e `RegistroAcesso` demonstram especializações e polimorfismo.

## Testes
Os construtores rejeitam códigos não positivos, descrições vazias, valores monetários inválidos, quantidades não positivas e durações inválidas. O programa de exercícios demonstra uma entrada inválida e lista registros por meio da classe-base.

## Compilação e execução

```bash
javac -encoding UTF-8 *.java
java DesafioIntermediarioMain
java ExerciciosAbstracaoMain
```

O desafio avançado não utiliza MVC nem Swing.
