package techstore.view;

import java.util.List;
import java.util.Scanner;
import techstore.model.Produto;
import techstore.util.FormatadorUtil;

public class ProdutoView {
    private final Scanner scanner = new Scanner(System.in);

    public void exibirMenu() {
        System.out.println("\n=== MÓDULO DE ESTOQUE TECHSTORE (MVC) ===");
        System.out.println("1 - Consultar catálogo e estoque");
        System.out.println("2 - Registrar venda");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public Integer lerOpcao() { return lerInteiro(); }

    public Integer lerCodigoProduto() {
        System.out.print("Código do produto: ");
        return lerInteiro();
    }

    public Integer lerQuantidadeVenda() {
        System.out.print("Quantidade a vender: ");
        return lerInteiro();
    }

    private Integer lerInteiro() {
        if (!scanner.hasNextLine()) return 0; // EOF encerra o menu sem repetir indefinidamente.
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            exibirErro("Entrada inválida. Digite apenas números inteiros.");
            return null;
        }
    }

    public void exibirProdutos(List<Produto> produtos) {
        System.out.println("\n--- Catálogo e Estoque ---");
        if (produtos == null || produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto produto : produtos) {
            System.out.println("[" + produto.getCodigo() + "] " + produto.getNome()
                + " | " + FormatadorUtil.moeda(produto.getPreco())
                + " | Estoque: " + produto.getEstoque());
        }
    }

    public void exibirVendaRealizada(String nome, int quantidade, double valorTotal, int estoqueRestante) {
        System.out.println("\nVenda registrada com sucesso!");
        System.out.println("Produto: " + nome);
        System.out.println("Quantidade vendida: " + quantidade + " unidade(s)");
        System.out.println("Valor total: " + FormatadorUtil.moeda(valorTotal));
        System.out.println("Estoque restante: " + estoqueRestante + " unidade(s)");
    }

    public void exibirVendaRecusada(String motivo) { System.out.println("Venda recusada: " + motivo); }
    public void exibirMensagem(String mensagem) { System.out.println(mensagem); }
    public void exibirErro(String mensagem) { System.out.println("Erro: " + mensagem); }
    public void fechar() { scanner.close(); }
}