# UC12 — Desenvolvimento de Aplicativos Desktop em Java

Repositório de estudos, atividades práticas, desafios e projetos desenvolvidos na **Unidade Curricular 12 (UC12)**, relacionada à codificação, manutenção e documentação de aplicativos computacionais para desktop.

As atividades estão organizadas por aula e utilizam situações de uma loja fictícia de tecnologia, a **TechStore**, como contexto para exemplos de cadastro, produtos, pedidos, estoque e atendimento.

## Objetivos do repositório

- Organizar os exercícios e desafios das Aulas 05 a 19.
- Registrar exemplos de código e conceitos trabalhados durante a UC12.
- Praticar sintaxe Java, lógica de programação, estruturas de dados e orientação a objetos.
- Exercitar validação de dados, tratamento de erros, testes e organização de código.
- Manter instruções suficientes para abrir, compilar e executar os projetos.
- Verificar automaticamente a compilação e os principais comportamentos por meio do GitHub Actions.

## Materiais de referência e projeto integrador

- **Documentação:** PDFs dos pacotes do aluno das Aulas 05 a 19, utilizados como referência para as atividades. O PDF da Aula 19 mantém o nome original recebido, inclusive o sufixo `(1)`, para preservar o arquivo fornecido.
- **Projeto integrador:** documentos de Banco de Dados e Algoritmos ficam em `Projetointegrador/`. Esses arquivos são entregas complementares e não fazem parte da compilação automatizada dos exercícios Java.

## Tecnologias e ferramentas

| Ferramenta | Uso |
|---|---|
| Java JDK 17 | Compilar e executar os programas |
| Visual Studio Code | Editar, executar e depurar código Java |
| Extension Pack for Java | Suporte Java no VS Code |
| Git | Controle de versão local |
| GitHub | Hospedagem e colaboração |
| GitHub Actions | Compilação e verificações automatizadas |

> É necessário instalar o **JDK**, não apenas o JRE, pois os exercícios precisam do compilador `javac`.

## Pré-requisitos

1. Instale o JDK 17 ou uma versão compatível.
2. Instale o Visual Studio Code.
3. No VS Code, instale a extensão **Extension Pack for Java**.
4. Instale o Git para clonar e atualizar o repositório.
5. Verifique a instalação no terminal:

```bash
java -version
javac -version
git --version
```

Os comandos `java` e `javac` devem estar disponíveis no terminal. Se não estiverem, configure a variável de ambiente `PATH` e, quando necessário, `JAVA_HOME`.

## Estrutura do repositório

```text
.
├── .github/
│   └── workflows/
│       └── validar-java.yml
├── Documentação/              # PDFs de referência das Aulas 05 a 19
├── Projetointegrador/         # Entregas integradoras de Banco de Dados e Algoritmos
└── Projetos/
    └── Java/
        ├── Aula05/
        ├── Aula06/
        ├── Aula07/
        ├── Aula08/
        ├── Aula09/
        ├── Aula10/
        ├── Aula11/
        ├── Aula12/
        ├── Aula13/
        ├── Aula14/
        ├── Aula15/
        │   ├── DesafioIntermediario/
        │   ├── DesafioAvançadoo/
        │   └── Modelagem/
        ├── Aula16/
        │   ├── DesafioIntermediario/
        │   └── RelatorioSemCondicionais/
        ├── Aula17/
        │   └── DesafioIntermediarioAula17/
        ├── Aula18/
        │   └── RefatoracaoEstoque/
        └── Aula19/
            └── src/
```

A pasta `Documentação` reúne os PDFs de referência das Aulas 05 a 19. `Projetointegrador` mantém os documentos das entregas integradoras de Banco de Dados e Algoritmos. Cada aula possui arquivos-fonte e, quando aplicável, um README local com orientações específicas. As pastas principais seguem o padrão `Aula05` a `Aula19`, sem diretórios alternativos com espaços no número da aula. Algumas subpastas mantêm nomes históricos para não quebrar referências do workflow; respeite maiúsculas, minúsculas e acentos ao executar comandos.

## Conteúdo por aula

| Aula | Conteúdo principal trabalhado |
|---|---|
| 05 | Preparação do ambiente de desenvolvimento Java e uso do VS Code |
| 06 | JDK, JRE, JVM, primeiro programa, compilação e execução |
| 07 | Variáveis, tipos de dados, constantes e saída de informações |
| 08 | Operadores aritméticos, relacionais e lógicos |
| 09 | Estruturas condicionais e seleção com `switch` |
| 10 | Estruturas de repetição e processamento em lotes |
| 11 | Arrays, percorrer coleções e classificação de estoque |
| 12 | Matrizes, ocupação e indicadores de depósito |
| 13 | Organização de classes e regras de cadastro/estoque |
| 14 | Estruturas de dados, filas, pilhas, conjuntos, mapas e tratamento de exceções |
| 15 | Modelagem de cliente, produto e pedido; regras de negócio e testes |
| 16 | Herança, especialização e polimorfismo |
| 17 | Abstração, classes abstratas e interfaces |
| 18 | Refatoração de regras de estoque e testes do módulo |
| 19 | Organização em camadas, MVC, Model/DAO e integração do módulo de produtos |

A tabela resume os assuntos centrais; consulte os arquivos de cada aula para ver enunciados, exemplos e detalhes de implementação.

## Como compilar e executar

### Exercício Java simples

Entre na pasta da aula e compile a classe que contém o método `main`. Exemplo:

```bash
cd "Projetos/Java/Aula06"
mkdir -p build
javac -encoding UTF-8 -d build Main.java
java -cp build Main
```

Substitua `Main.java` pelo nome do arquivo desejado. Se uma atividade utilizar mais de uma classe, informe todos os arquivos necessários ao `javac` ou compile os arquivos dependentes em conjunto.

### Aula 19 — módulo organizado em pacotes

A Aula 19 utiliza código-fonte dentro de `src` e classes organizadas em pacotes. A partir da pasta da aula:

```bash
cd "Projetos/Java/Aula19"
mkdir -p build
find src -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d build
java -cp build techstore.Main
```

Se estiver no Windows e não possuir `find`/`xargs`, compile os arquivos pelo terminal integrado do VS Code ou utilize um ambiente Bash, como Git Bash.

### No Visual Studio Code

1. Abra a pasta do repositório ou a pasta da aula.
2. Aguarde o Java Language Server concluir a importação.
3. Abra o arquivo que contém `public static void main(String[] args)`.
4. Utilize **Run** para executar ou **Debug** para depurar.
5. Confira a saída no terminal integrado.

**Importante:** exercícios de aulas diferentes podem possuir classes com o mesmo nome (por exemplo, `Atividade01`). Por isso, compile cada aula separadamente e evite colocar todos os arquivos em um único diretório de compilação.

## Validação automatizada — GitHub Actions

O workflow [Validar projetos Java](.github/workflows/validar-java.yml) é executado em atualizações da branch principal `main` e em pull requests direcionados à `main`.

Ele utiliza Java 17 e verifica a compilação dos exercícios das Aulas 05 a 19. Também executa verificações de saída e testes automatizados em partes do projeto, incluindo:

- execução de exemplos e desafios das aulas iniciais;
- quantidades e fechamento de lotes no desafio da Aula 10;
- encerramento seguro por fim de entrada em programas da Aula 14;
- regras de pedido e estoque na Aula 15;
- testes de abstração na Aula 17;
- testes do módulo de estoque na Aula 18;
- testes de integração do módulo de produtos na Aula 19.

Consulte a aba [Actions](../../actions) para verificar o resultado de cada execução. Uma compilação bem-sucedida confirma que os arquivos cobertos pelo workflow compilam; não significa, por si só, que todos os requisitos pedagógicos ou todos os cenários possíveis foram testados.

## Boas práticas e observações

- Leia o enunciado da atividade antes de executar ou modificar o código.
- Mantenha cada exercício na pasta correspondente à aula.
- Utilize nomes claros para classes, métodos e variáveis.
- Valide entradas e estados antes de alterar dados importantes.
- Evite duplicação de regras de negócio e prefira métodos com responsabilidades bem definidas.
- Acrescente testes quando uma regra puder produzir resultados incorretos em casos-limite.
- Não versione senhas, tokens, chaves, credenciais ou dados pessoais reais.
- Os dados pessoais usados nos exemplos devem ser fictícios.
- O DAO em memória da Aula 19 serve para demonstrar a separação de responsabilidades; não representa persistência em banco de dados.

## Fluxo básico com Git

Para obter o projeto:

```bash
git clone https://github.com/Constantino-java/UC12.git
cd UC12
```

Para consultar alterações e atualizar a cópia local:

```bash
git status
git pull
```

Antes de enviar alterações, confira os arquivos modificados, execute os exercícios afetados e verifique o resultado do GitHub Actions.

## Licença e uso

Este repositório está publicado sob a licença **MIT**, conforme o arquivo [`LICENSE`](LICENSE). O material didático de terceiros (como os pacotes do aluno em PDF) pode estar sujeito a direitos e condições próprios; a presença desses arquivos no repositório não altera os direitos autorais de seus respectivos titulares.
