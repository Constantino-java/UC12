# UC12 — Desenvolvimento de Aplicativos Desktop em Java

Repositório de estudos, exercícios, atividades integradoras e desafios da **Unidade Curricular 12 — Executar os processos de codificação, manutenção e documentação de aplicativos computacionais para desktop**. O projeto contextualizador utilizado nas atividades é a **TechStore**.

## Objetivo

Reunir os exemplos e as soluções desenvolvidos durante a UC12, mantendo os arquivos organizados por aula e permitindo compilar e validar os exercícios com Java.

## Organização

```text
.
├── Documentação/       # Materiais de apoio e referências da unidade
├── Projetos/
│   └── Java/
│       ├── Aula05/
│       ├── Aula06/
│       ├── Aula07/
│       ├── Aula 08/
│       ├── Aula 09/
│       ├── Aula 10/
│       ├── Aula11/ ... Aula19/
│       └── Aula19/
└── .github/
    └── workflows/      # Compilação e testes automatizados
```

Cada pasta de aula reúne seus exercícios e desafios. Os arquivos de apoio conceitual permanecem identificados como documentação; arquivos-fonte Java utilizam a extensão `.java`.

## Tecnologias

- Java 17 (JDK)
- Visual Studio Code e Extension Pack for Java
- Git e GitHub
- GitHub Actions para compilação e testes automatizados

## Compilar e executar

Abra a pasta da aula desejada no terminal e siga as instruções do README local, quando disponível. Em exercícios Java sem pacotes, um exemplo é:

```bash
javac -encoding UTF-8 NomeDaClasse.java
java NomeDaClasse
```

Para o módulo MVC da Aula 19:

```bash
cd "Projetos/Java/Aula19"
mkdir -p build
find src -name "*.java" -print0 | xargs -0 javac -encoding UTF-8 -d build
java -cp build techstore.Main
```

## Validação automática

O workflow em `.github/workflows/validar-java.yml` compila os exercícios e desafios selecionados das Aulas 05 a 19. Também executa testes automatizados para a refatoração da Aula 18 e para o Model/DAO da Aula 19.

## Observações

- Os exercícios das aulas são independentes e podem conter classes com o mesmo nome; compile cada pasta ou conjunto de arquivos separadamente.
- A implementação de DAO em memória da Aula 19 não utiliza banco de dados nem substitui a persistência JDBC/MySQL, que será estudada posteriormente.
- Não inclua senhas, tokens, credenciais ou dados pessoais nos arquivos versionados.
