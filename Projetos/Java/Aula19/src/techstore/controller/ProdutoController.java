package techstore.controller;

import techstore.model.Produto;
import techstore.view.ProdutoView;

public class ProdutoController {
    private final Produto produto;
    private final ProdutoView view;

    public ProdutoController(Produto produto, ProdutoView view) {
        if (produto == null) throw new IllegalArgumentException("O produto (Model) não pode ser nulo.");
        if (view == null) throw new IllegalArgumentException("A view não pode ser nula.");
        this.produto = produto;
        this.view = view;
    }

    public void iniciar() {
        int opcao = -1;
        do {
            view.exibirMenu();
            Integer opcaoLida = view.lerOpcao();
            if (opcaoLida == null) continue;
            opcao = opcaoLida;
            switch (opcao) {
                case 1: consultarEstoque(); break;
                case 2: registrarVenda(); break;
                case 0: view.exibirMensagem("Módulo de estoque TechStore encerrado."); break;
                default: view.exibirErro("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    public void consultarEstoque() {
        view.exibirEstoque(produto.getCodigo(), produto.getNome(), produto.getPreco(), produto.getEstoque());
    }

    public void registrarVenda() {
        Integer quantidade = view.lerQuantidadeVenda();
        if (quantidade == null) return;
        try {
            double valorTotal = produto.vender(quantidade);
            view.exibirVendaRealizada(produto.getNome(), quantidade, valorTotal, produto.getEstoque());
        } catch (IllegalArgumentException | IllegalStateException e) {
            view.exibirVendaRecusada(e.getMessage());
        }
    }
}