public class Atividade03 {
    public static void main(String[] args) {
        double compras = 4500.00;
        if (compras >= 5000.00) {
            System.out.println("Cliente Ouro");
        } else if (compras >= 2000.00) {
            System.out.println("Cliente Prata");
        } else {
            System.out.println("Cliente Bronze");
        }
    }
}