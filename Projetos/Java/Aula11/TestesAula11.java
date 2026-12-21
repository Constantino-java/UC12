public class TestesAula11 {
    private static int testes;

    public static void main(String[] args) {
        verificar("SEM ESTOQUE".equals(PainelClassificacaoEstoque.classificarEstoque(0)), "Limite inferior sem estoque.");
        verificar("REPOSIÇÃO URGENTE".equals(PainelClassificacaoEstoque.classificarEstoque(1)), "Início da reposição urgente.");
        verificar("REPOSIÇÃO URGENTE".equals(PainelClassificacaoEstoque.classificarEstoque(4)), "Fim da reposição urgente.");
        verificar("ESTOQUE CRÍTICO".equals(PainelClassificacaoEstoque.classificarEstoque(5)), "Início do estoque crítico.");
        verificar("ESTOQUE CRÍTICO".equals(PainelClassificacaoEstoque.classificarEstoque(9)), "Fim do estoque crítico.");
        verificar("ESTOQUE NORMAL".equals(PainelClassificacaoEstoque.classificarEstoque(10)), "Início do estoque normal.");
        verificar("ESTOQUE NORMAL".equals(PainelClassificacaoEstoque.classificarEstoque(20)), "Limite superior do estoque normal.");

        PainelClassificacaoEstoque.validarDados(new String[]{"Mouse"}, new int[]{20});
        excecao(() -> PainelClassificacaoEstoque.classificarEstoque(-1), "Estoque negativo.");
        excecao(() -> PainelClassificacaoEstoque.classificarEstoque(21), "Estoque acima do limite definido no material.");
        excecao(() -> PainelClassificacaoEstoque.validarDados(new String[]{"Mouse"}, new int[]{21}), "Validação rejeita estoque acima de 20.");
        excecao(() -> PainelClassificacaoEstoque.validarDados(new String[]{"Mouse"}, new int[]{-1}), "Validação rejeita estoque negativo.");
        excecao(() -> PainelClassificacaoEstoque.validarDados(new String[]{"Mouse"}, new int[]{1, 2}), "Vetores com tamanhos diferentes.");

        System.out.println("Todos os " + testes + " testes da Aula 11 passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        testes++;
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static void excecao(Runnable acao, String mensagem) {
        testes++;
        try {
            acao.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError(mensagem);
    }
}
