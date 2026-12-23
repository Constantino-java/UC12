public class ComprovanteTestes {
    public static void main(String[] args) {
        Venda venda = new Venda(1, " Ana ", " Mouse ", 2, 10.0);
        Servico servico = new Servico(2, "Bruno", "Instalação", 30, 50.0);
        Devolucao devolucao = new Devolucao(3, "Carla", "Teclado", "Defeito", 25.0);
        Garantia garantia = new Garantia(4, "Diego", "Monitor", 365);

        verificar(venda.gerarDescricao().contains("Cliente: Ana"), "Venda deve normalizar o nome do cliente.");
        verificar(venda.gerarDescricao().contains("Total: R$ 20,00"), "Venda deve calcular e formatar o total.");
        verificar(servico.gerarDescricao().contains("Duração: 30 min"), "Serviço deve exibir duração.");
        verificar(devolucao.gerarDescricao().contains("Estorno: R$ 25,00"), "Devolução deve exibir estorno.");
        verificar(garantia.gerarDescricao().contains("Cobertura: 365 dia(s)"), "Garantia deve exibir cobertura.");

        verificarExcecao(() -> new Venda(5, "Ana", "Mouse", Integer.MAX_VALUE, Double.MAX_VALUE));
        verificarExcecao(() -> new Venda(5, null, "Mouse", 1, 10.0));
        verificarExcecao(() -> new Servico(6, "Bruno", "Instalação", 10, Double.POSITIVE_INFINITY));
        verificarExcecao(() -> new Devolucao(7, "Carla", "Teclado", "Defeito", -0.01));
        verificarExcecao(() -> new Garantia(8, "Diego", "Monitor", -1));

        try {
            DesafioIntermediarioMain.gerarRelatorio(java.util.Arrays.asList(venda, null));
            throw new AssertionError("Relatório não deve aceitar comprovante nulo.");
        } catch (IllegalArgumentException esperado) {
            // Comprovante nulo deve ser rejeitado.
        }

        System.out.println("Todos os testes de comprovantes passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static void verificarExcecao(Runnable acao) {
        try {
            acao.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError("Era esperada uma IllegalArgumentException.");
    }
}
