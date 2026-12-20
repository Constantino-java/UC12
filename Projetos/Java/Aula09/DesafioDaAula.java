public class DesafioDaAula {
    public static void main(String[] args) {
        double comprasAcumuladas = 5200.00;
        String categoria;
        if (comprasAcumuladas > 5000.00) {
            categoria = "Ouro";
        } else if (comprasAcumuladas > 2000.00) {
            categoria = "Prata";
        } else {
            categoria = "Bronze";
        }
        System.out.printf("Compras acumuladas: R$ %.2f%n", comprasAcumuladas);
        System.out.println("Categoria do cliente: " + categoria);
    }
}