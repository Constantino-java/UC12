public class Atividade03 {
    public static void main(String[] args) {
        double comprasAcumuladas = 4500.00;
        if (!Double.isFinite(comprasAcumuladas) || comprasAcumuladas < 0) {
            throw new IllegalArgumentException("Valor acumulado inválido.");
        }

        if (comprasAcumuladas > 5000) {
            System.out.println("Cliente Ouro");
        } else if (comprasAcumuladas > 2000) {
            System.out.println("Cliente Prata");
        } else {
            System.out.println("Cliente Bronze");
        }
    }
}