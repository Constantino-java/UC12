import java.util.Scanner;
import java.util.TreeSet;

public class CatalogoTechStore {
    public static void main(String[] args) {
        TreeSet<String> produtos = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                exibirMenu();
                if (!scanner.hasNextLine()) {
                    System.out.println("\nEntrada encerrada. Catálogo finalizado.");
                    break;
                }
                opcao = lerOpcao(scanner);
                switch (opcao) {
                    case 1: cadastrarProduto(produtos, scanner); break;
                    case 2: exibirCatalogo(produtos); break;
                    case 3: removerProduto(produtos, scanner); break;
                    case 0: System.out.println("Sistema de catálogo TechStore encerrado."); break;
                    default: System.out.println("Opção inválida. Tente novamente.");
                }
            } while (opcao != 0);
        }
    }

    private static int lerOpcao(Scanner scanner) {
        try { return Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("Entrada inválida. Digite apenas números."); return -1; }
    }

    public static void exibirMenu() {
        System.out.println("\n=== CATÁLOGO DE PRODUTOS TECHSTORE ===");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Exibir catálogo ordenado");
        System.out.println("3 - Remover produto");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void cadastrarProduto(TreeSet<String> produtos, Scanner scanner) {
        if (produtos == null || scanner == null) throw new IllegalArgumentException("Catálogo e scanner não podem ser nulos.");
        System.out.print("Nome do produto: ");
        if (!scanner.hasNextLine()) { System.out.println("\\nEntrada encerrada; cadastro cancelado."); return; }
        String produto = scanner.nextLine().trim();
        if (produto.isEmpty()) { System.out.println("Cadastro cancelado: o nome não pode ficar em branco."); return; }
        if (produtos.add(produto)) System.out.println("Produto \"" + produto + "\" cadastrado com sucesso.");
        else System.out.println("Produto \"" + produto + "\" já existe no catálogo.");
    }

    public static void exibirCatalogo(TreeSet<String> produtos) {
        if (produtos == null) throw new IllegalArgumentException("Catálogo não pode ser nulo.");
        System.out.println("\n--- Catálogo Ordenado (Sem Duplicidades) ---");
        if (produtos.isEmpty()) { System.out.println("Nenhum produto cadastrado."); return; }
        int numero = 1;
        for (String produto : produtos) System.out.println((numero++) + " - " + produto);
        System.out.println("Total de produtos únicos: " + produtos.size());
    }

    public static void removerProduto(TreeSet<String> produtos, Scanner scanner) {
        if (produtos == null || scanner == null) throw new IllegalArgumentException("Catálogo e scanner não podem ser nulos.");
        if (produtos.isEmpty()) { System.out.println("Não há produtos cadastrados para remover."); return; }
        System.out.print("Nome do produto a remover: ");
        if (!scanner.hasNextLine()) { System.out.println("\\nEntrada encerrada; remoção cancelada."); return; }
        String produto = scanner.nextLine().trim();
        if (produto.isEmpty()) { System.out.println("Remoção cancelada: o nome não pode ficar em branco."); return; }
        if (produtos.remove(produto)) System.out.println("Produto \"" + produto + "\" removido do catálogo.");
        else System.out.println("Produto \"" + produto + "\" não encontrado no catálogo.");
    }
}
