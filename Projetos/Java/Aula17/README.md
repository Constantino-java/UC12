# Aula 17 — Interfaces e classes abstratas

## Interface e polimorfismo
<<<<<<< HEAD
`Comprovante` define o contrato `gerarDescricao()`, implementado por quatro modalidades: `Venda`, `Servico`, `Devolucao` e `Garantia`. `DesafioIntermediarioMain` reúne as quatro modalidades em uma lista de `Comprovante` e gera um relatório sem testar tipos concretos. As classes novas validam os dados específicos de devolução e garantia.

## Exercícios de abstração
`Identificavel` é implementada por `ProdutoIdentificavel` e `ClienteIdentificavel`. A classe abstrata `Registro` concentra o código validado e exige o método `resumir()`. `RegistroVenda`, `RegistroServico` e `RegistroAcesso` demonstram três especializações e polimorfismo. Como `Registro` é abstrata, não pode ser instanciada diretamente; seus construtores inicializam a parte comum das subclasses.

## Testes e validações
`ExerciciosAbstracaoMain` percorre os registros usando apenas referências do tipo `Registro` e testa entradas inválidas: código não positivo, produto vazio, valor não finito, serviço vazio, duração inválida, usuário vazio e ação vazia. Os construtores também validam os dados antes de armazená-los.

## Decisão de arquitetura
Para incluir um quarto tipo de registro, basta criar uma nova classe concreta que estenda `Registro`, chame `super(codigo)` e implemente `resumir()`. A nova instância pode ser adicionada à lista existente sem alterar o laço que gera o relatório. Isso mantém o código cliente dependente da abstração, não das classes concretas.

## Compilação e execução
=======

`Comprovante` define o contrato `gerarDescricao()`, implementado por quatro modalidades: `Venda`, `Servico`, `Devolucao` e `Garantia`. `DesafioIntermediarioMain` reúne as quatro modalidades em uma lista de `Comprovante` e gera um relatório sem testar tipos concretos. As classes novas validam os dados específicos de devolução e garantia.

## Exercícios de abstração

`Identificavel` é implementada por `ProdutoIdentificavel` e `ClienteIdentificavel`. A classe abstrata `Registro` concentra o código validado e exige o método `resumir()`. `RegistroVenda`, `RegistroServico` e `RegistroAcesso` demonstram três especializações e polimorfismo. Como `Registro` é abstrata, não pode ser instanciada diretamente; seus construtores inicializam a parte comum das subclasses.

## Testes e validações

- `ComprovanteTestes` verifica a descrição e os cálculos de venda, serviço, devolução e garantia, além de entradas inválidas e comprovantes nulos.
- `ExerciciosAbstracaoMain` percorre os registros usando apenas referências do tipo `Registro` e demonstra a rejeição de códigos, descrições, valores, durações, usuários e ações inválidas.

## Decisão de arquitetura

Para incluir um quarto tipo de registro, basta criar uma nova classe concreta que estenda `Registro`, chame `super(codigo)` e implemente `resumir()`. A nova instância pode ser adicionada à lista existente sem alterar o laço que gera o relatório. Isso mantém o código cliente dependente da abstração, não das classes concretas.

## Compilação, execução e testes
>>>>>>> d73896332f09aece592e8dbdef39c02036405722

Execute os comandos dentro de `Projetos/Java/Aula17/DesafioIntermediarioAula17`:

```bash
javac -encoding UTF-8 *.java
java DesafioIntermediarioMain
java ExerciciosAbstracaoMain
<<<<<<< HEAD
```

=======
java ComprovanteTestes
```

A classe `ComprovanteTestes` termina com uma mensagem de sucesso ou interrompe a execução com `AssertionError` quando alguma verificação falha.

>>>>>>> d73896332f09aece592e8dbdef39c02036405722
O desafio avançado não utiliza MVC nem Swing, conforme a orientação da aula.
