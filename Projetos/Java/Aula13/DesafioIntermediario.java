import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DesafioIntermediario {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        List<Double> precos = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            int quantidade = lerInteiro(scanner, "Quantidade de produtos: ", 1);
            for (int i = 0; i < quantidade; i++) {
                System.out.println("\nProduto " + (i + 1));
                System.out.print("Nome: ");
                String nome = scanner.nextLine().trim();
                while (nome.isEmpty()) {
                    System.out.print("Nome não pode ficar vazio. Digite novamente: ");
                    nome = scanner.nextLine().trim();
                }
                nomes.add(nome);
                precos.add(lerPreco(scanner));
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
            return;
        }
        exibirResumo(nomes, precos);
    }

    private static int lerInteiro(Scanner scanner, String mensagem, int minimo) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Informe um inteiro maior ou igual a " + minimo + ".");
        }
    }

    private static double lerPreco(Scanner scanner) {
        while (true) {
            System.out.print("Preço (R$): ");
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                if (Double.isFinite(valor) && valor >= 0) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Informe um preço válido e não negativo.");
        }
    }

    public static void exibirResumo(List<String> nomes, List<Double> precos) {
        if (nomes == null || precos == null || nomes.isEmpty() || nomes.size() != precos.size()) {
            throw new IllegalArgumentException("As listas devem conter produtos e preços correspondentes.");
        }
        double maior = Double.NEGATIVE_INFINITY;
        double menor = Double.POSITIVE_INFINITY;
        double soma = 0;
        for (int i = 0; i < precos.size(); i++) {
            Double preco = precos.get(i);
            if (preco == null || !Double.isFinite(preco) || preco < 0) throw new IllegalArgumentException("Preço inválido.");
            maior = Math.max(maior, preco);
            menor = Math.min(menor, preco);
            soma += preco;
            if (!Double.isFinite(soma)) throw new IllegalStateException("Soma dos preços excedeu o limite numérico.");
        }
        System.out.println("\n=== RESUMO DO CADASTRO ===");
        System.out.println("Total de produtos: " + nomes.size());
        System.out.println("Maior preço: " + moeda(maior));
        System.out.println("Menor preço: " + moeda(menor));
        System.out.println("Preço médio: " + moeda(soma / precos.size()));
    }

    private static String moeda(double valor) { return String.format(LOCALE_BR, "R$ %,.2f", valor); }
}