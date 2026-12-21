public class Atividade03 {
    public static void main(String[] args) {
        String cpf = "529.982.247-25"; // CPF de teste demonstrativo, não pertence ao autor.
        int quantidadeProdutos = 12;
        double valorPedido = 1250.75;
        boolean pedidoAprovado = true;
        char inicialCliente = 'L';

        System.out.println("DADOS DEMONSTRATIVOS — ANÁLISE DE TIPOS");
        System.out.println("CPF de teste (String): " + cpf);
        System.out.println("Quantidade de produtos (int): " + quantidadeProdutos);
        System.out.printf("Valor do pedido (double): R$ %.2f%n", valorPedido);
        System.out.println("Situação do pedido (boolean): " + pedidoAprovado);
        System.out.println("Inicial do cliente (char): " + inicialCliente);
    }
}
