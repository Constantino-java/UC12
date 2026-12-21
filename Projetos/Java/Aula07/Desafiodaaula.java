public class Desafiodaaula {
    public static void main(String[] args) {
        String nome = "Lucas Almeida"; // Dados fictícios para demonstração.
        String cpf = "529.982.247-25"; // CPF de teste demonstrativo, não pertence ao autor.
        int idade = 28;
        final double LIMITE_CREDITO_PADRAO = 5000.00;
        double limiteCredito = LIMITE_CREDITO_PADRAO;
        boolean clienteAtivo = true;

        System.out.println("=== CADASTRO DEMONSTRATIVO DE CLIENTE ===");
        System.out.println("Nome: " + nome);
        System.out.println("CPF de teste: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.printf("Limite de crédito: R$ %.2f%n", limiteCredito);
        System.out.println("Cliente ativo: " + clienteAtivo);
    }
}
