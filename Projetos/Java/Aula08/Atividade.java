public class Atividade {
    public static void main(String[] args) {
        int primeiro = 20;
        int segundo = 5;
        System.out.println("Soma: " + (primeiro + segundo));
        System.out.println("Subtração: " + (primeiro - segundo));
        System.out.println("Multiplicação: " + (primeiro * segundo));
        if (segundo != 0) {
            System.out.println("Divisão: " + (primeiro / segundo));
        } else {
            System.out.println("Divisão: não é possível dividir por zero.");
        }
    }
}