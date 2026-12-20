public class Atividadepratica02 {
    public static void main(String[] args) {
        int estoqueTeclado = 20;
        int estoqueMouse = 10;
        boolean estoqueSuficiente = estoqueTeclado >= 10 && estoqueMouse >= 5;
        System.out.println(estoqueSuficiente ? "Estoque suficiente para venda." : "Estoque insuficiente para venda.");
    }
}
