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

    private static void verificar(boolean condicao, String mensagem) {
        testes++;
        if (!condicao) throw new AssertionError(mensagem);
    }
}
