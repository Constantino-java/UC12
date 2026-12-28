import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CadastroProdutosTechstore {
    public static void main(String[] args) {
        ArrayList<String> produtos = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== CADASTRO DE PRODUTOS TECH STORE ===");
            for (int i = 0; i < 5; i++) {
                String nome;
                do {
                    System.out.print("Digite o nome do " + (i + 1) + "º produto: ");
                    nome = scanner.nextLine().trim();
                    if (nome.isEmpty()) System.out.println("O nome não pode ficar em branco.");
                } while (nome.isEmpty());
                produtos.add(nome);
            }
            System.out.println("\n=== PRODUTOS CADASTRADOS ===");
            for (int i = 0; i < produtos.size(); i++) {
                System.out.println((i + 1) + ". " + produtos.get(i));
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
        }
    }
}
