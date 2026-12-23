package techstore;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import techstore.controller.ProdutoController;
import techstore.dao.ProdutoDAO;
import techstore.dao.ProdutoEmMemoriaDAO;
import techstore.model.Produto;
import techstore.view.ProdutoView;

public class ProdutoControllerTestes {
    private static int testes;

    public static void main(String[] args) {
        testarConsultaEVendaValida();
        testarVendaAcimaDoEstoque();
        testarProdutoInexistente();
        testarOpcaoNaoNumerica();
<<<<<<< HEAD
<<<<<<< HEAD
=======
        testarQuantidadeInvalida();
        testarCatalogoVazio();
        testarDependenciasNulas();
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
        testarQuantidadeInvalida();
        testarCatalogoVazio();
        testarDependenciasNulas();
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
        System.out.println("Todos os " + testes + " testes do Controller e da View passaram.");
    }

    private static void testarConsultaEVendaValida() {
        ProdutoDAO dao = new ProdutoEmMemoriaDAO();
        Produto produto = new Produto(301, "Mouse", 50.00, 5);
        dao.salvar(produto);

        String saida = executarController(dao, "1\n2\n301\n2\n0\n");
        verificar(saida.contains("Mouse"), "Consulta deve exibir o produto.");
        verificar(saida.contains("Venda registrada com sucesso"), "Venda válida deve ser confirmada.");
        verificar(saida.contains("Estoque restante: 3"), "View deve exibir o estoque atualizado.");
        verificar(produto.getEstoque() == 3, "Controller deve preservar a regra de venda do domínio.");
    }

    private static void testarVendaAcimaDoEstoque() {
        ProdutoDAO dao = new ProdutoEmMemoriaDAO();
        Produto produto = new Produto(302, "Teclado", 100.00, 1);
        dao.salvar(produto);

        String saida = executarController(dao, "2\n302\n2\n0\n");
        verificar(saida.contains("Venda recusada"), "Venda acima do estoque deve ser recusada.");
        verificar(produto.getEstoque() == 1, "Venda recusada não pode alterar o estoque.");
    }

    private static void testarProdutoInexistente() {
        ProdutoDAO dao = new ProdutoEmMemoriaDAO();
        String saida = executarController(dao, "2\n999\n0\n");
        verificar(saida.contains("Produto não encontrado"), "Código inexistente deve gerar mensagem clara.");
    }

    private static void testarOpcaoNaoNumerica() {
        ProdutoDAO dao = new ProdutoEmMemoriaDAO();
        String saida = executarController(dao, "abc\n0\n");
        verificar(saida.contains("Entrada inválida"), "Menu deve tratar opção não numérica.");
    }

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
    private static void testarQuantidadeInvalida() {
        ProdutoDAO dao = new ProdutoEmMemoriaDAO();
        Produto produto = new Produto(303, "Monitor", 700.00, 4);
        dao.salvar(produto);

        String saida = executarController(dao, "2\n303\n0\n2\n303\n-1\n0\n");
        verificar(saida.contains("Venda recusada"), "Quantidade zero ou negativa deve ser recusada.");
        verificar(produto.getEstoque() == 4, "Quantidade inválida não pode alterar o estoque.");
    }

    private static void testarCatalogoVazio() {
        String saida = executarController(new ProdutoEmMemoriaDAO(), "1\n0\n");
        verificar(saida.contains("Nenhum produto cadastrado"), "Catálogo vazio deve ser informado.");
    }

    private static void testarDependenciasNulas() {
        ProdutoView view = new ProdutoView();
        try {
            verificarExcecao(() -> new ProdutoController(null, view),
                "Controller deve rejeitar DAO nulo.");
            verificarExcecao(() -> new ProdutoController(new ProdutoEmMemoriaDAO(), null),
                "Controller deve rejeitar View nula.");
        } finally {
            view.fechar();
        }
    }

<<<<<<< HEAD
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
    private static String executarController(ProdutoDAO dao, String entrada) {
        InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        ProdutoView view = null;

        try (PrintStream captura = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captura);
            view = new ProdutoView();
            new ProdutoController(dao, view).iniciar();
        } finally {
            if (view != null) view.fechar();
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }

<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
    private static void verificarExcecao(Runnable acao, String mensagem) {
        testes++;
        try {
            acao.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError(mensagem);
    }

<<<<<<< HEAD
>>>>>>> afc20435b1eaa42d1927ddc529cbb5e9c9f26e52
=======
>>>>>>> d73896332f09aece592e8dbdef39c02036405722
    private static void verificar(boolean condicao, String mensagem) {
        testes++;
        if (!condicao) throw new AssertionError(mensagem);
    }
}
