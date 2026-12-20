public class Desafiodaaula {
    public static void main(String[] args) {
        String nome = "Pessoa Exemplo";
        String cpf = "000.000.000-00";
        int idade = 0;
        final double LIMITE_CREDITO_PADRAO = 5000.00;
        double limiteCredito = LIMITE_CREDITO_PADRAO;
        boolean clienteAtivo = true;

        System.out.println("=== CADASTRO FICTÍCIO DE CLIENTE ===");
        System.out.println("Nome: " + nome);
        System.out.println("CPF fictício: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.printf("Limite de crédito: R$ %.2f%n", limiteCredito);
        System.out.println("Cliente ativo: " + clienteAtivo);
    }
}