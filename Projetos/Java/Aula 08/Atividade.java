public class Atividade {
    public static void main(String[] args) {
    int teclado = 20;
    int mouse = 10;
    int monitor = 100;
    int total = teclado + mouse + monitor;
    int desconto = total - (total * 10 / 100);
    int totalFinal = desconto;
    System.out.println("Total: " + total);
    System.out.println("Desconto: " + desconto);
    System.out.println("Total Final: " + totalFinal);
    }
}