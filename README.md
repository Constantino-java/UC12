# UC12 — Desenvolvimento de Aplicações com Java

Repositório acadêmico da **Unidade Curricular 12 (UC12)**, dedicado ao desenvolvimento, à revisão e à documentação de exercícios e projetos em Java.

O repositório reúne atividades práticas, exercícios, desafios e materiais de apoio das **Aulas 05 a 19**. Os exemplos utilizam a **TechStore**, uma loja fictícia de tecnologia, como contexto para trabalhar produtos, pedidos, estoque, atendimento e regras de negócio.

> **Objetivo:** organizar em um único local os códigos-fonte, os materiais de referência, a documentação e as verificações automatizadas produzidas durante a UC12.

## Navegação rápida

- [Documentação das aulas](Documentação/)
- [Projetos Java — Aulas 05 a 19](Projetos/Java/)
- [Projeto integrador](ProjetoIntegrador/)
- [Workflow de validação](.github/workflows/validar-java.yml)
- [Licença](LICENSE)

## Autoria e processo de desenvolvimento

Os exercícios, as atividades práticas e os desafios de Java deste repositório foram **realizados manualmente por Rafael Constantino**, como parte dos estudos e das atividades da UC12.

O **GitHub Actions foi utilizado como ferramenta complementar de revisão e validação**. A automação auxilia na identificação de possíveis erros, na compilação dos programas e na execução de verificações configuradas. Ela não desenvolveu os exercícios no lugar do autor.

## Escopo do repositório

Este é um repositório acadêmico e didático. Os códigos demonstram conceitos e requisitos trabalhados nas aulas e não representam, necessariamente, um sistema comercial pronto para produção.

As atividades são organizadas de forma independente. A Aula 19 apresenta uma aplicação de terminal estruturada em camadas, com MVC e DAO em memória. Não se deve presumir a existência de interface gráfica ou persistência real em banco de dados quando esses recursos não estiverem implementados e documentados.

## Objetivos de aprendizagem

As atividades registram a prática de:

- fundamentos da linguagem Java e lógica de programação;
- variáveis, tipos de dados, operadores e estruturas de controle;
- arrays, matrizes e coleções;
- programação orientada a objetos, encapsulamento, herança, abstração e polimorfismo;
- organização de aplicações em classes, pacotes e camadas;
- validação de entradas, tratamento de exceções e regras de negócio;
- testes e verificações automatizadas;
- controle de versão e documentação técnica.

## Organização do repositório

```text
.
├── .github/
│   └── workflows/
│       └── validar-java.yml
├── Documentação/
│   └── Materiais de referência em PDF — Aulas 05 a 19
├── ProjetoIntegrador/
│   └── Documentos integradores de Banco de Dados e Algoritmos
├── Projetos/
│   └── Java/
│       ├── Aula05/
│       ├── Aula06/
│       ├── Aula07/
│       ├── Aula08/
│       ├── Aula09/
│       ├── Aula10/
│       ├── Aula11/
│       ├── Aula12/
│       ├── Aula13/
│       ├── Aula14/
│       ├── Aula15/
│       │   ├── DesafioIntermediario/
│       │   ├── DesafioAvancado/
│       │   └── Modelagem/
│       ├── Aula16/
│       │   ├── DesafioIntermediario/
│       │   └── RelatorioSemCondicionais/
│       ├── Aula17/
│       │   └── DesafioIntermediarioAula17/
│       ├── Aula18/
│       │   ├── DesafioIntermediario/
│       │   └── RefatoracaoEstoque/
│       └── Aula19/
│           └── src/
└── LICENSE
```

Cada diretório de aula contém os arquivos-fonte correspondentes e, quando disponível, um README com informações específicas. As atividades permanecem separadas porque podem conter classes com nomes iguais, mas com objetivos diferentes.

### Conteúdo por aula

| Aula | Conteúdos e práticas |
|---|---|
| [05](Projetos/Java/Aula05/) | Preparação do ambiente Java e primeiros passos no VS Code |
| [06](Projetos/Java/Aula06/) | JDK, JRE, JVM e estrutura de um programa Java |
| [07](Projetos/Java/Aula07/) | Variáveis, tipos de dados, constantes e saída de informações |
| [08](Projetos/Java/Aula08/) | Operadores aritméticos, relacionais e lógicos |
| [09](Projetos/Java/Aula09/) | Estruturas condicionais e seleção com `switch` |
| [10](Projetos/Java/Aula10/) | Estruturas de repetição e processamento em lotes |
| [11](Projetos/Java/Aula11/) | Arrays, percorrimento de dados e classificação de estoque |
| [12](Projetos/Java/Aula12/) | Métodos, parâmetros, modularização, matrizes e indicadores |
| [13](Projetos/Java/Aula13/) | Scanner, ArrayList, LinkedList, conversões e cadastro de produtos |
| [14](Projetos/Java/Aula14/) | Filas, pilhas, conjuntos, mapas e tratamento de exceções |
| [15](Projetos/Java/Aula15/) | Modelagem de cliente, produto e pedido; regras de negócio e testes |
| [16](Projetos/Java/Aula16/) | Herança, especialização e polimorfismo |
| [17](Projetos/Java/Aula17/) | Abstração, classes abstratas, interfaces e comprovantes |
| [18](Projetos/Java/Aula18/) | Clean Code, refatoração, validação e testes de regressão |
| [19](Projetos/Java/Aula19/) | Organização em camadas, MVC, DAO e testes da aplicação |

A tabela oferece uma visão geral dos conteúdos. Para consultar enunciados e requisitos, utilize os PDFs disponíveis em [Documentação](Documentação/) e os arquivos da respectiva aula.

## Tecnologias e ferramentas

| Tecnologia ou ferramenta | Finalidade |
|---|---|
| **Java JDK 17** | Compilação e execução dos exercícios |
| **Visual Studio Code** | Edição, execução e depuração |
| **Extension Pack for Java** | Suporte ao desenvolvimento Java no VS Code |
| **Git** | Controle de versão |
| **GitHub** | Hospedagem do código e acompanhamento do projeto |
| **GitHub Actions** | Compilação e verificações automatizadas |

O ambiente de validação utiliza **Java 17 (Eclipse Temurin)**. Para reproduzir localmente as verificações, recomenda-se utilizar a mesma versão do JDK. O JDK inclui o compilador `javac`; o JRE isolado não é suficiente para compilar os exercícios.

## Pré-requisitos

1. Instale o [Java JDK 17](https://adoptium.net/temurin/releases/?version=17).
2. Instale o [Visual Studio Code](https://code.visualstudio.com/).
3. No VS Code, instale o **Extension Pack for Java**.
4. Instale o [Git](https://git-scm.com/).

Para conferir a instalação, execute no terminal:

```bash
java -version
javac -version
git --version
```

Os comandos `java` e `javac` devem estar disponíveis no terminal. Caso não estejam, configure as variáveis de ambiente `PATH` e, se necessário, `JAVA_HOME`.

## Como obter o projeto

Clone o repositório:

```bash
git clone https://github.com/Constantino-java/UC12.git
cd UC12
```

Para atualizar uma cópia local que já esteja sincronizada com a branch principal:

```bash
git pull --ff-only origin main
```

## Integração contínua (GitHub Actions)

O workflow [Validar projetos Java](.github/workflows/validar-java.yml) é acionado em atualizações enviadas à branch `main` e em pull requests direcionados a ela.

A rotina utiliza Ubuntu e Java 17 para compilar os exercícios das Aulas 05 a 19 e executar verificações de saída e testes automatizados em cenários selecionados. Entre as verificações configuradas estão:

- compilação dos exercícios e projetos de cada aula;
- execução de programas com entradas controladas e conferência de resultados;
- verificações de estruturas de repetição, coleções e tratamento de entradas;
- testes de regras de pedidos e estoque;
- verificações de herança, polimorfismo e abstração;
- testes de refatoração do módulo de estoque da Aula 18;
- testes da aplicação MVC da Aula 19.

Acompanhe as execuções na aba [GitHub Actions](https://github.com/Constantino-java/UC12/actions).

**Interpretação dos resultados:**

- **Sucesso:** as etapas configuradas naquela execução foram concluídas sem falhas.
- **Falha:** pelo menos uma etapa encontrou um erro; os logs ajudam a identificar o comando ou teste responsável.
- **Cancelado:** a execução foi interrompida, por exemplo, por uma execução mais recente da mesma referência.

A automação é uma ferramenta complementar de revisão. Um resultado bem-sucedido confirma somente que as verificações configuradas foram concluídas; não garante ausência total de defeitos, cobertura de todos os cenários possíveis ou atendimento a requisitos que não estejam automatizados.

## Boas práticas adotadas

- Manter cada atividade no diretório correspondente à aula.
- Preservar a separação entre exercícios independentes.
- Utilizar nomes descritivos para classes, métodos e variáveis.
- Validar entradas e estados antes de modificar dados.
- Manter responsabilidades bem definidas e evitar duplicação de regras.
- Criar testes para regras de negócio e casos-limite relevantes.
- Não versionar senhas, tokens, chaves ou credenciais.
- Utilizar dados fictícios nos exemplos.
- Conferir as alterações e os resultados das validações antes de integrá-las à branch principal.

**Observação sobre a Aula 19:** o DAO utilizado no projeto mantém os dados em memória para demonstrar a separação de responsabilidades. Ele não implementa persistência em banco de dados.

## Materiais de referência e projeto integrador

- **Documentação das aulas:** a pasta [Documentação](Documentação/) contém os materiais em PDF utilizados como referência para as Aulas 05 a 19.
- **Projeto integrador:** a pasta [ProjetoIntegrador](ProjetoIntegrador/) reúne documentos complementares relacionados a Banco de Dados e Algoritmos. Esses documentos não fazem parte da validação automatizada dos exercícios Java.

## Licença

Este repositório está disponibilizado sob a licença [MIT](LICENSE). Os materiais didáticos de terceiros, incluindo os PDFs dos pacotes do aluno, podem estar sujeitos a direitos autorais e condições próprias. A inclusão desses arquivos no repositório não altera os direitos de seus respectivos titulares.
