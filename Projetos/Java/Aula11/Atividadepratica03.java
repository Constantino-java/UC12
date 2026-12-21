public class Atividadepratica03 {
    public static void main(String[] args) {
        double[] pedidos = {450, 1200, 850, 2000, 650, 1500};
        double valorMinimo = 1000.0;
        System.out.println("Pedidos elegíveis para frete gratuito (acima de R$ 1.000):");
        for (int i = 0; i < pedidos.length; i++) {
            if (pedidos[i] > valorMinimo) {
                System.out.printf("Pedido %d - Valor: R$ %.2f%n", i + 1, pedidos[i]);
            }
        }
    }
}