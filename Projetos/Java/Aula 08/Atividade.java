public class Atividade {
    public static void main(String[] args) {
        int primeiroValor = 20;
        int segundoValor = 10;

        System.out.println("Soma: " + (primeiroValor + segundoValor));
        System.out.println("Subtração: " + (primeiroValor - segundoValor));
        System.out.println("Multiplicação: " + (primeiroValor * segundoValor));
        if (segundoValor != 0) {
            System.out.println("Divisão: " + (primeiroValor / segundoValor));
        } else {
            System.out.println("Divisão não pode ser realizada por zero.");
        }
    }
}