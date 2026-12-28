import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CatálogoComercial {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();
        ArrayList<Integer> estoques = new ArrayList<>();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== CATÁLOGO COMERCIAL ===");
            int quantidade = lerInteiro(scanner, "Quantos produtos deseja cadastrar? ", 0, 10000);
            cadastrarProdutos(scanner, nomes, precos, estoques, quantidade);
            exibirCatalogo(nomes, precos, estoques);
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
        }
    }

    public static void cadastrarProdutos(Scanner scanner, ArrayList<String> nomes,
            ArrayList<Double> precos, ArrayList<Integer> estoques, int quantidadeCadastro) {
        if (scanner == null || nomes == null || precos == null || estoques == null) {
            throw new IllegalArgumentException("Scanner e listas não podem ser nulos.");
        }
        if (quantidadeCadastro < 0) throw new IllegalArgumentException("Quantidade de cadastro não pode ser negativa.");

        for (int i = 0; i < quantidadeCadastro; i++) {
            System.out.println("\n--- Produto " + (i + 1) + " ---");
            String nome;
            do {
                System.out.print("Nome: ");
                nome = scanner.nextLine().trim();
                if (nome.isEmpty()) System.out.println("Nome não pode ficar em branco.");
            } while (nome.isEmpty());
            double preco = lerDoubleNaoNegativo(scanner, "Preço (R$): ");
            int estoque = lerInteiro(scanner, "Estoque: ", 0, Integer.MAX_VALUE);
            nomes.add(nome);
            precos.add(preco);
            estoques.add(estoque);
        }
    }

    private static int lerInteiro(Scanner scanner, String mensagem, int minimo, int maximo) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo && valor <= maximo) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Digite um número inteiro entre " + minimo + " e " + maximo + ".");
        }
    }

    private static double lerDoubleNaoNegativo(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (Double.isFinite(valor) && valor >= 0) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Digite um preço numérico finito e não negativo.");
        }
    }

    public static void exibirCatalogo(ArrayList<String> nomes, ArrayList<Double> precos, ArrayList<Integer> estoques) {
        if (nomes == null || precos == null || estoques == null
                || nomes.size() != precos.size() || nomes.size() != estoques.size()) {
            throw new IllegalArgumentException("As listas do catálogo devem existir e possuir o mesmo tamanho.");
        }
        System.out.println("\n=== CATÁLOGO COMERCIAL ===");
        if (nomes.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println((i + 1) + ". " + nomes.get(i)
                + " | " + String.format(LOCALE_BR, "R$ %,.2f", precos.get(i))
                + " | Estoque: " + estoques.get(i));
        }
    }
}
