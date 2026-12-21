public class Atividade03 {
    public static void main(String[] args) {
        String cpf = "000.000.000-00"; // Dado fictício para demonstrar String.
        int quantidadeProdutos = 12;
        double valorPedido = 1250.75;
        boolean pedidoAprovado = true;
        char inicialCliente = 'M';

        System.out.println("CPF fictício (String): " + cpf);
        System.out.println("Quantidade de produtos (int): " + quantidadeProdutos);
        System.out.printf("Valor do pedido (double): R$ %.2f%n", valorPedido);
        System.out.println("Situação do pedido (boolean): " + pedidoAprovado);
        System.out.println("Inicial do cliente (char): " + inicialCliente);
    }
}
