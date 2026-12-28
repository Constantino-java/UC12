# UC12 — Desenvolvimento de Aplicações com Java

Repositório acadêmico da **Unidade Curricular 12 (UC12)**, dedicado ao estudo e à prática de programação com Java. Aqui estão organizados exercícios, atividades práticas, desafios, projetos e materiais de referência desenvolvidos ao longo das **Aulas 05 a 19**.

Os exemplos utilizam a **TechStore**, uma loja fictícia de tecnologia, como contexto para trabalhar cadastro de produtos, pedidos, estoque, atendimento e regras de negócio.

## Navegação rápida

- [Documentação das aulas](Documentação/)
- [Projetos Java — Aulas 05 a 19](Projetos/Java/)
- [Projeto integrador](ProjetoIntegrador/)
- [Workflow de validação](.github/workflows/validar-java.yml)
- [Licença](LICENSE)

## Autoria e processo de desenvolvimento

Os exercícios, as atividades práticas e os desafios de Java deste repositório foram **realizados manualmente por Rafael Constantino**, como parte dos estudos e das atividades da UC12.

O **GitHub Actions foi utilizado exclusivamente como ferramenta complementar de revisão e validação**. A automação auxilia na identificação de erros que poderiam ter passado despercebidos durante o desenvolvimento, executando compilações, verificações de saída e testes automatizados. Ela não criou nem realizou os exercícios no lugar do autor.

As correções incorporadas ao projeto foram analisadas durante o processo de revisão, com o objetivo de melhorar a organização, a clareza e a confiabilidade dos exercícios.

## Objetivos de aprendizagem

As atividades registram a prática de:

- fundamentos da linguagem Java e lógica de programação;
- variáveis, tipos de dados, operadores e estruturas de controle;
- arrays, matrizes e coleções;
- programação orientada a objetos, incluindo encapsulamento, herança, abstração e polimorfismo;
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
│       ├── Aula16/
│       ├── Aula17/
│       ├── Aula18/
│       └── Aula19/
└── LICENSE
```

Cada diretório de aula reúne os arquivos correspondentes e, quando disponível, um README com informações específicas. As atividades permanecem separadas porque podem conter classes com nomes iguais, mas com objetivos ou implementações diferentes.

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
| [12](Projetos/Java/Aula12/) | Métodos, parâmetros, modularização, matrizes e indicadores de depósito |
| [13](Projetos/Java/Aula13/) | Scanner, ArrayList, LinkedList, conversões e cadastro de produtos |
| [14](Projetos/Java/Aula14/) | Filas, pilhas, conjuntos, mapas e tratamento de exceções |
| [15](Projetos/Java/Aula15/) | Modelagem de cliente, produto e pedido; regras de negócio e testes |
| [16](Projetos/Java/Aula16/) | Herança, especialização e polimorfismo |
| [17](Projetos/Java/Aula17/) | Abstração, classes abstratas, interfaces e comprovantes |
| [18](Projetos/Java/Aula18/) | Clean Code, refatoração, validação e testes de regressão |
| [19](Projetos/Java/Aula19/) | Organização em camadas, MVC, DAO e testes da aplicação |

A tabela apresenta uma visão geral dos conteúdos. Para consultar enunciados e requisitos, utilize os PDFs em [Documentação](Documentação/) e os arquivos da respectiva aula.

## Tecnologias e ferramentas

| Tecnologia ou ferramenta | Finalidade |
|---|---|
| **Java JDK 17 (Eclipse Temurin)** | Compilação e execução dos exercícios |
| **Visual Studio Code** | Edição, execução e depuração |
| **Extension Pack for Java** | Suporte ao desenvolvimento Java no VS Code |
| **Git** | Controle de versão |
| **GitHub** | Hospedagem do código e acompanhamento do projeto |
| **GitHub Actions** | Compilação e verificações automatizadas |

## Pré-requisitos

Para trabalhar com os exercícios, recomenda-se:

1. Instalar o [Java JDK 17](https://adoptium.net/temurin/releases/?version=17).
2. Instalar o [Visual Studio Code](https://code.visualstudio.com/).
3. Instalar no VS Code o **Extension Pack for Java**.
4. Instalar o [Git](https://git-scm.com/).

O JDK inclui o compilador `javac`; um ambiente contendo somente o JRE não é suficiente para compilar os exercícios. Para conferir a instalação, execute no terminal:

```bash
java -version
javac -version
git --version
```

## Como obter o projeto

Clone o repositório e acesse a pasta:

```bash
git clone https://github.com/Constantino-java/UC12.git
cd UC12
```

Para atualizar uma cópia local que já esteja sincronizada com a branch principal:

```bash
git pull --ff-only origin main
```

## Integração contínua — GitHub Actions

O workflow [Java | Compilação e testes](.github/workflows/validar-java.yml) automatiza verificações do projeto. Ele é executado em atualizações enviadas à branch `main`, em pull requests direcionados a essa branch e também pode ser iniciado manualmente.

As validações utilizam **Ubuntu e Java 17 (Eclipse Temurin)**. Para facilitar a leitura dos resultados, o workflow organiza as verificações em cinco grupos:

1. **Baseline da Aula 18:** executa testes sobre uma versão de referência para comparação.
2. **Aulas 05–10 — Fundamentos:** compila exercícios e verifica saídas e cenários de execução.
3. **Aulas 11–14 — Lógica e coleções:** verifica exercícios, estruturas de dados, entradas e testes selecionados.
4. **Aulas 15–17 — Orientação a objetos:** compila desafios e executa testes de regras e comportamentos.
5. **Aulas 18–19 — Refatoração e MVC:** verifica a refatoração do módulo de estoque e os testes da aplicação organizada em camadas.

Acompanhe as execuções na aba [Actions do GitHub](https://github.com/Constantino-java/UC12/actions). Cada execução apresenta o resultado dos grupos e os registros (*logs*) das etapas realizadas.

**Interpretação dos resultados:**

- **Sucesso:** todas as etapas executadas naquela execução foram concluídas sem falhas.
- **Falha:** pelo menos uma etapa encontrou um erro; os logs ajudam a identificar o comando ou teste responsável.
- **Cancelado:** a execução foi interrompida, por exemplo, quando uma execução mais recente da mesma referência substituiu a anterior.

A automação é uma ferramenta complementar de revisão. Um resultado bem-sucedido confirma somente que as verificações configuradas foram concluídas; não garante ausência total de defeitos, cobertura de todos os cenários possíveis ou atendimento a requisitos que não estejam automatizados.

## Boas práticas adotadas

- Manter cada atividade no diretório correspondente à aula.
- Preservar a separação entre exercícios independentes.
- Utilizar nomes descritivos para classes, métodos e variáveis.
- Validar entradas e estados antes de modificar dados.
- Manter responsabilidades bem definidas e evitar duplicação de regras.
- Criar testes para regras de negócio e casos-limite relevantes.
- Utilizar dados fictícios nos exemplos.
- Não versionar senhas, tokens, chaves ou outras credenciais.
- Conferir as alterações e os resultados das validações antes de integrá-las à branch principal.

**Observação sobre a Aula 19:** o DAO utilizado no projeto mantém os dados em memória para demonstrar a separação de responsabilidades. Ele não implementa persistência em banco de dados.

## Materiais de referência e projeto integrador

- **Documentação das aulas:** a pasta [Documentação](Documentação/) contém os materiais em PDF utilizados como referência para as Aulas 05 a 19.
- **Projeto integrador:** a pasta [ProjetoIntegrador](ProjetoIntegrador/) reúne documentos complementares relacionados a Banco de Dados e Algoritmos. Esses documentos não fazem parte da validação automatizada dos exercícios Java.

## Licença

Este repositório está disponibilizado sob a licença [MIT](LICENSE). Os materiais didáticos de terceiros, incluindo os PDFs dos pacotes do aluno, podem estar sujeitos a direitos autorais e condições próprias. A inclusão desses arquivos no repositório não altera os direitos de seus respectivos titulares.
