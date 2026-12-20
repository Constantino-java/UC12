public class Desafiodaaula {
    public static void main(String[] args) {
        double valorCompra = 2500.00;
        boolean clienteAtivo = true;
        boolean descontoAprovado = clienteAtivo && valorCompra > 1000.00;

        System.out.printf("Valor da compra: R$ %.2f%n", valorCompra);
        System.out.println("Cliente ativo: " + clienteAtivo);
        System.out.println("Desconto aprovado: " + descontoAprovado);
    }
}