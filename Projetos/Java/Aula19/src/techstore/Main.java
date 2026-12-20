package techstore;

import techstore.controller.ProdutoController;
import techstore.dao.ProdutoDAO;
import techstore.dao.ProdutoEmMemoriaDAO;
import techstore.model.Produto;
import techstore.view.ProdutoView;

public class Main {
    public static void main(String[] args) {
        ProdutoView view = new ProdutoView();
        try {
            ProdutoDAO produtoDAO = new ProdutoEmMemoriaDAO();
            produtoDAO.salvar(new Produto(101, "Mouse Gamer", 199.90, 10));
            produtoDAO.salvar(new Produto(102, "Teclado Mecânico", 349.90, 5));
            produtoDAO.salvar(new Produto(103, "Monitor 24", 899.00, 3));

            ProdutoController controller = new ProdutoController(produtoDAO, view);
            controller.iniciar();
        } catch (IllegalArgumentException e) {
            view.exibirErro(e.getMessage());
        } finally {
            view.fechar();
        }
    }
}