package techstore;

import techstore.controller.ProdutoController;
import techstore.model.Produto;
import techstore.view.ProdutoView;

public class Main {
    public static void main(String[] args) {
        ProdutoView view = new ProdutoView();
        try {
            Produto produto = new Produto(101, "Mouse Gamer", 199.90, 10);
            ProdutoController controller = new ProdutoController(produto, view);
            controller.iniciar();
        } catch (IllegalArgumentException e) {
            view.exibirErro(e.getMessage());
        } finally {
            view.fechar();
        }
    }
}