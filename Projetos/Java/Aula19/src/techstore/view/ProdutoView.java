package techstore.view;

import java.util.Locale;
import java.util.Scanner;

public class ProdutoView {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private final Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {
        System.out.println("\n=== MÓDULO DE ESTOQUE TECHSTORE (MVC) ===");
        System.out.println("1 - Consultar estoque");
        System.out.println("2 - Registrar venda");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public Integer lerOpcao() { return lerInteiro(); }

    public Integer lerQuantidadeVenda() {
        System.out.print("Quantidade a vender: ");
        return lerInteiro();
    }

    private Integer lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            exibirErro("Entrada inválida. Digite apenas números inteiros.");
            return null;
        }
    }

    public void exibirEstoque(int codigo, String nome, double preco, int estoque) {
        System.out.println("\n--- Consulta de Estoque ---");
        System.out.println("Produto: [" + codigo + "] " + nome);
        System.out.println("Preço unitário: " + formatarMoeda(preco));
        System.out.println("Estoque disponível: " + estoque + " unidade(s)");
    }

    public void exibirVendaRealizada(String nome, int quantidade, double valorTotal, int estoqueRestante) {
        System.out.println("\nVenda registrada com sucesso!");
        System.out.println("Produto: " + nome);
        System.out.println("Quantidade vendida: " + quantidade + " unidade(s)");
        System.out.println("Valor total: " + formatarMoeda(valorTotal));
        System.out.println("Estoque restante: " + estoqueRestante + " unidade(s)");
    }

    public void exibirVendaRecusada(String motivo) { System.out.println("Venda recusada: " + motivo); }
    public void exibirMensagem(String mensagem) { System.out.println(mensagem); }
    public void exibirErro(String mensagem) { System.out.println("Erro: " + mensagem); }
    public void fechar() { scanner.close(); }

    private String formatarMoeda(double valor) {
        return String.format(LOCALE_BR, "R$ %,.2f", valor);
    }
}