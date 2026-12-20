public class Atividadepratica03 {
    public static void main(String[] args) {
        boolean clienteAtivo = true;
        double valorCompra = 1250.00;
        boolean beneficioLiberado = clienteAtivo && valorCompra > 1000.00;

        System.out.println("Cliente ativo: " + clienteAtivo);
        System.out.printf("Valor da compra: R$ %.2f%n", valorCompra);
        System.out.println("Benefício liberado: " + beneficioLiberado);
    }
}