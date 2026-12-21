public class DesafioIntermediarioMain {
    public static void main(String[] args) {
        Produto mouse = new Produto("Mouse Gamer", 199.90, 15, "Periféricos");
        Produto teclado = new Produto("Teclado Mecânico", 349.90, 8, "Periféricos");
        Cliente cliente = new Cliente("Ana Souza", "ana.souza@email.com", "(51) 99999-0000", "123.456.789-00");

        System.out.println("=== MODELAGEM INICIAL TECHSTORE ===");
        mouse.exibirDados();
        System.out.println();
        teclado.exibirDados();
        System.out.println();
        cliente.exibirDados();

        mouse.setPreco(189.90);
        teclado.reporEstoque(5);
        cliente.setTelefone("(51) 98888-0000");

        System.out.println("\n=== APÓS ATUALIZAÇÕES CONTROLADAS ===");
        mouse.exibirDados();
        teclado.exibirDados();
        cliente.exibirDados();
    }
}