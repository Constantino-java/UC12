import java.util.Arrays;
import java.util.List;

public class ModuloEstoqueTestes {
    public static void main(String[] args) {
        ModuloEstoque modulo = new ModuloEstoque();

        verificar("SEM ESTOQUE", modulo.classificarEstoque(0));
        verificar("REPOSIÇÃO URGENTE", modulo.classificarEstoque(1));
        verificar("REPOSIÇÃO URGENTE", modulo.classificarEstoque(4));
        verificar("ESTOQUE CRÍTICO", modulo.classificarEstoque(5));
        verificar("ESTOQUE CRÍTICO", modulo.classificarEstoque(9));
        verificar("ESTOQUE NORMAL", modulo.classificarEstoque(10));
        verificar("ESTOQUE NORMAL", modulo.classificarEstoque(20));
        verificarExcecao(() -> modulo.classificarEstoque(21));

        List<ModuloEstoque.Produto> produtos = Arrays.asList(
            new ModuloEstoque.Produto("Mouse", 15),
            new ModuloEstoque.Produto("Teclado", 0)
        );
        List<String> relatorio = modulo.gerarRelatorio(produtos);
        verificar(2, relatorio.size());
        verificar("Mouse | estoque: 15 | status: ESTOQUE NORMAL", relatorio.get(0));

        verificarExcecao(() -> modulo.classificarEstoque(-1));
        verificarExcecao(() -> new ModuloEstoque.Produto(" ", 5));
        verificarExcecao(() -> new ModuloEstoque.Produto("Mouse", -1));
        verificarExcecao(() -> modulo.gerarRelatorio(null));
        verificarExcecao(() -> modulo.gerarRelatorio(Arrays.asList((ModuloEstoque.Produto) null)));
        verificarImutabilidade(relatorio);

        System.out.println("Todos os testes da refatoração passaram.");
    }

    private static void verificar(String esperado, String obtido) {
        if (!esperado.equals(obtido)) {
            throw new AssertionError("Esperado: " + esperado + " | obtido: " + obtido);
        }
    }

    private static void verificar(int esperado, int obtido) {
        if (esperado != obtido) throw new AssertionError("Esperado: " + esperado + " | obtido: " + obtido);
    }

    private static void verificarImutabilidade(List<String> relatorio) {
        try {
            relatorio.add("linha indevida");
            throw new AssertionError("O relatório deveria ser imutável.");
        } catch (UnsupportedOperationException esperado) {
            // Resultado esperado: a lista do relatório não pode ser alterada.
        }
    }

    private static void verificarExcecao(Runnable acao) {
        try {
            acao.run();
            throw new AssertionError("Era esperada uma IllegalArgumentException.");
        } catch (IllegalArgumentException esperado) {
            // Resultado esperado para entrada inválida.
        }
    }
}