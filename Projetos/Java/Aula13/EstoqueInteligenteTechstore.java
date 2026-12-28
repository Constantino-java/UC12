import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class EstoqueInteligenteTechstore {
    public static void main(String[] args) {
        ArrayList<String> produtos = new ArrayList<>();
        ArrayList<Integer> quantidades = new ArrayList<>();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== ESTOQUE INTELIGENTE TECH STORE ===");
            int totalItens = lerInteiro(scanner, "Quantos produtos deseja cadastrar? ", 0);
            for (int i = 1; i <= totalItens; i++) {
                System.out.println("\n--- Item " + i + " ---");
                String nome;
                do {
                    System.out.print("Nome do produto: ");
                    nome = scanner.nextLine().trim();
                    if (nome.isEmpty()) System.out.println("O nome não pode ficar em branco.");
                } while (nome.isEmpty());
                int quantidade = lerInteiro(scanner, "Quantidade em estoque: ", 0);
                produtos.add(nome);
                quantidades.add(quantidade);
            }

            System.out.println("\n=== RELATÓRIO DE ESTOQUE ===");
            int totalUnidades = 0;
            for (int i = 0; i < produtos.size(); i++) {
                System.out.println(produtos.get(i) + " - Quantidade: " + quantidades.get(i) + " unidade(s)");
                try {
                    totalUnidades = Math.addExact(totalUnidades, quantidades.get(i));
                } catch (ArithmeticException e) {
                    throw new IllegalStateException("O total de unidades excede o limite de um inteiro.", e);
                }
            }
            System.out.println("Total geral em estoque: " + totalUnidades + " unidade(s)");
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
        }
    }

    private static int lerInteiro(Scanner scanner, String mensagem, int minimo) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Digite um número inteiro maior ou igual a " + minimo + ".");
        }
    }
}
