import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DesafioAvancado {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            int quantidade = lerInteiro(scanner, "Quantidade de produtos: ", 1);
            for (int i = 0; i < quantidade; i++) {
                System.out.println("\nProduto " + (i + 1));
                String nome;
                do {
                    System.out.print("Nome: ");
                    nome = scanner.nextLine().trim();
                } while (nome.isEmpty());
                double preco = lerPreco(scanner);
                int estoque = lerInteiro(scanner, "Estoque: ", 0);
                produtos.add(new Produto(nome, preco, estoque));
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
            return;
        }
        gerarRelatorio(produtos);
    }

    private static int lerInteiro(Scanner scanner, String mensagem, int minimo) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= minimo) return valor;
            } catch (NumberFormatException ignored) { }
            System.out.println("Informe um inteiro válido.");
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

    public static void gerarRelatorio(List<Produto> produtos) {
        if (produtos == null) throw new IllegalArgumentException("Lista não pode ser nula.");
        int promocoes = 0, normais = 0, premium = 0;
        double soma = 0;
        LinkedList<String> produtosPremium = new LinkedList<>();
        LinkedList<String> produtosEmPromocao = new LinkedList<>();
        System.out.println("\n=== CATÁLOGO COMERCIAL TECHSTORE ===");
        for (Produto produto : produtos) {
            if (produto == null) throw new IllegalArgumentException("Lista não pode conter produto nulo.");
            String categoria;
            if (produto.preco <= 100) {
                categoria = "PROMOÇÃO"; promocoes++; produtosEmPromocao.add(produto.nome);
            } else if (produto.preco <= 500) {
                categoria = "NORMAL"; normais++;
            } else {
                categoria = "PREMIUM"; premium++; produtosPremium.add(produto.nome);
            }
            soma += produto.preco;
            if (!Double.isFinite(soma)) {
                throw new IllegalArgumentException("A soma dos preços excede o limite numérico suportado.");
            }
            System.out.println(produto.nome + " | " + moeda(produto.preco)
                + " | Estoque: " + produto.estoque + " | " + categoria);
        }
        System.out.println("Quantidade cadastrada: " + produtos.size());
        System.out.println("Preço médio: " + (produtos.isEmpty() ? moeda(0) : moeda(soma / produtos.size())));
        System.out.println("Produtos premium: " + premium + " " + produtosPremium);
        System.out.println("Produtos em promoção: " + promocoes + " " + produtosEmPromocao);
        System.out.println("Produtos normais: " + normais);
    }

    private static String moeda(double valor) { return String.format(LOCALE_BR, "R$ %,.2f", valor); }

    private static class Produto {
        private final String nome;
        private final double preco;
        private final int estoque;
        private Produto(String nome, double preco, int estoque) {
            if (nome == null || nome.trim().isEmpty() || !Double.isFinite(preco) || preco < 0 || estoque < 0)
                throw new IllegalArgumentException("Dados do produto inválidos.");
            this.nome = nome.trim(); this.preco = preco; this.estoque = estoque;
        }
    }
}