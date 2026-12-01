/*Apresentação

Todo software precisa manipular informações.

Quando um sistema registra um cliente, processa uma venda, controla um estoque ou gera um 
relatório, ele está armazenando e processando dados.

Em Java, esses dados são armazenados por meio de variáveis e constantes.

O domínio desses conceitos é fundamental para toda a sequência do curso, pois praticamente 
todos os programas desenvolvidos futuramente dependerão deles*/


/*Variáveis

Uma variável é um espaço reservado na memória utilizado para armazenar informações durante 
a execução do programa.

Estrutura:

tipo nomeDaVariavel = valor;

Exemplo:

int idade = 20;

Neste exemplo:

• int → tipo de dado
• idade → nome da variável
• 20 → valor armazenado*/

/*Tipos de Dados Primitivos

Java possui vários tipos primitivos para armazenamento de dados.
Tipo Utilização
byte Números inteiros pequenos
short Números inteiros médios
int Inteiros mais utilizados
long Inteiros muito grandes
float Valores decimais simples
double Valores decimais precisos
char Um único caractere
boolean Verdadeiro ou falso*/


//Atividades praticas//

//Atividade 01 - UC12//

public class Aula07 {
    public static void main(String[] args) {
    String nome = "Rafael Constantino";
    String cidade = "Porto Alegre";
    long telefone = 51999999999L;
    int idade = 20;
    System.out.println("Nome: " + nome);
    System.out.println("Cidade: " + cidade);
    System.out.println("Telefone: " + telefone);
    System.out.println("Idade: " + idade);
    }
}


//Atividade 02 - UC12//

public class Aula07 {
    public static void main(String[] args) {
    String nomeProduto = "Notebook";
    int preço = 3500;
    int quantidadeEstoque = 10;
    boolean ativo = true;
    }
}

/*Atividade 03 - UC12

Identifique o tipo mais adequado para armazenar:

CPF - String
Quantidade de produtos - int
Valor do pedido - double
Situação do pedido - boolean
Inicial do cliente - char */


//desafio da aula - UC12//

public class Aula07 {
    public static void main(String[] args) {
    String nome = "Rafael Constantino";
    int cpf = 123456789;
    int idade = 20;
    double limiteCredito = 5000.00;
    boolean clienteAtivo = true;

    System.out.println("Nome: " + nome);
    System.out.println("CPF: " + cpf);
    System.out.println("Idade: " + idade);
    System.out.println("Limite de Crédito: " + limiteCredito);
    System.out.println("Cliente Ativo: " + clienteAtivo);
    }
}

/*AUTOAVALIAÇÃO

Marque sua percepção ao final da aula:
* Consigo declarar variáveis.
* Consigo identificar tipos de dados.
* Consigo utilizar constantes.
* Consigo criar programas simples.
* Consigo interpretar códigos básicos em Java. */