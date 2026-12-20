public class DesafioDaAula {
    public static void main(String[] args) {
        double compras = 5000.00;
        if (!Double.isFinite(compras) || compras < 0) throw new IllegalArgumentException("Valor de compras inválido.");
        if (compras >= 5000.00) System.out.println("Cliente Ouro");
        else if (compras >= 2000.00) System.out.println("Cliente Prata");
        else if (compras >= 500.00) System.out.println("Cliente Bronze");
        else System.out.println("Cliente Comum");
    }
}
