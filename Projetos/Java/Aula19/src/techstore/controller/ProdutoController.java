package techstore.controller;

import java.util.Optional;
import techstore.dao.ProdutoDAO;
import techstore.model.Produto;
import techstore.view.ProdutoView;

public class ProdutoController {
    private final ProdutoDAO produtoDAO;
    private final ProdutoView view;

    public ProdutoController(ProdutoDAO produtoDAO, ProdutoView view) {
        if (produtoDAO == null) throw new IllegalArgumentException("O DAO não pode ser nulo.");
        if (view == null) throw new IllegalArgumentException("A view não pode ser nula.");
        this.produtoDAO = produtoDAO;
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
                case 1: listarProdutos(); break;
                case 2: registrarVenda(); break;
                case 0: view.exibirMensagem("Módulo de estoque TechStore encerrado."); break;
                default: view.exibirErro("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    public void listarProdutos() {
        view.exibirProdutos(produtoDAO.listarTodos());
    }

    public void registrarVenda() {
        Integer codigo = view.lerCodigoProduto();
        if (codigo == null) return;
        Optional<Produto> encontrado = produtoDAO.buscarPorCodigo(codigo);
        if (!encontrado.isPresent()) {
            view.exibirErro("Produto não encontrado.");
            return;
        }
        Produto produto = encontrado.get();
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