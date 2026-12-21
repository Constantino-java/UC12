# Aula 05 — VS Code para desenvolvimento Java

## Objetivo
Preparar o ambiente Java no Visual Studio Code, conforme o pacote do aluno.

## Configuração e evidências
1. Instale um JDK e confirme no terminal com `java -version` e `javac -version`.
2. Instale o **Extension Pack for Java** no VS Code.
3. Abra uma pasta de projeto Java e confirme que IntelliSense, Run e Debug estão disponíveis.
4. Compile e execute o exemplo desta aula pelo terminal integrado.
5. Registre as versões do Java/JDK e evidências do ambiente funcional.

## Conceitos essenciais
- **JVM:** executa o bytecode.
- **JRE:** ambiente de execução com JVM e bibliotecas.
- **JDK:** ferramentas de desenvolvimento, incluindo `javac`, além dos recursos de execução.

## Desafio — perfil profissional
O arquivo `Aula05.java` apresenta o perfil profissional de Rafael Constantino e os dados da UC12 utilizando comandos `System.out.println()`. Os dados de identificação do perfil foram personalizados para o autor do repositório.

## Como executar
Abra o terminal na pasta `Projetos/Java/Aula05` e execute:

```bash
javac -encoding UTF-8 Aula05.java
java Aula05
```

A compilação gera `Aula05.class`. Execute `java Aula05` sem informar a extensão `.class`.

## Problemas comuns
- `java` não reconhecido: revisar instalação e PATH.
- `javac` não reconhecido: verificar se o JDK está instalado e configurado.
- Classe não encontrada: conferir o nome do arquivo, da classe e a pasta de execução.
