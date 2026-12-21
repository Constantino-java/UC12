import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class TestesSolucaoAula18 {
    private static int testes;

    public static void main(String[] args) {
        ProdutoFisico produto = new ProdutoFisico("Mouse", 199.90, 5);
        ServicoInstalacao servico = new ServicoInstalacao("Instalação", 120.00, 60, "laboratório");
        LicencaSoftware licenca = new LicencaSoftware("Licença", 89.90, 12, 3);

        verificar(produto.apresentar().contains("Estoque: 5"), "Produto físico deve preservar sua apresentação.");
        verificar(servico.getDuracaoMinutos() == 60, "Duração válida deve ser preservada.");
        verificar("Laboratório".equals(servico.getModalidade()), "Modalidade deve ser normalizada.");
        verificar(licenca.getMesesValidade() == 12, "Validade válida deve ser preservada.");
        verificar(licenca.getDispositivosPermitidos() == 3, "Quantidade de dispositivos deve ser preservada.");
        verificar("R$ 1.234,50".equals(ItemCatalogo.formatarMoeda(1234.50)), "Formatação monetária brasileira.");

        esperarIllegalArgument(() -> new ServicoInstalacao("Instalação", 120.00, 0, "Laboratório"));
        esperarIllegalArgument(() -> new LicencaSoftware("Licença", 89.90, 0, 3));
        esperarIllegalArgument(() -> new LicencaSoftware("Licença", 89.90, 12, 0));
        esperarIllegalArgument(() -> new ServicoInstalacao("Instalação", 120.00, 60, "Presencial"));
        esperarIllegalArgument(() -> new ProdutoFisico("Mouse", 199.90, -1));

        String relatorio = capturar(() -> DesafioIntermediarioMain.gerarRelatorio(
            Arrays.asList(produto, servico, licenca)));
        verificar(relatorio.contains("Total de itens: 3"), "Relatório deve contar todos os tipos.");
        verificar(relatorio.contains("Serviço de instalação"), "Relatório deve apresentar o serviço.");
        verificar(relatorio.contains("Licença de software"), "Relatório deve apresentar a licença.");
        verificar(capturar(() -> DesafioIntermediarioMain.gerarRelatorio(null))
            .contains("Nenhum item cadastrado"), "Catálogo nulo deve gerar mensagem controlada.");
        verificar(capturar(() -> DesafioIntermediarioMain.gerarRelatorio(Arrays.asList()))
            .contains("Nenhum item cadastrado"), "Catálogo vazio deve gerar mensagem controlada.");
        esperarIllegalArgument(() -> DesafioIntermediarioMain.gerarRelatorio(Arrays.asList(produto, null)));
        esperarIllegalState(() -> DesafioIntermediarioMain.gerarRelatorio(Arrays.asList(
            new ItemCatalogo("Extremo A", Double.MAX_VALUE),
            new ItemCatalogo("Extremo B", Double.MAX_VALUE))));

        System.out.println("Todos os " + testes + " testes de comportamento da Aula 18 passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        testes++;
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static void esperarIllegalArgument(Runnable acao) {
        testes++;
        try {
            acao.run();
        } catch (IllegalArgumentException esperado) {
            return;
        }
        throw new AssertionError("Era esperada IllegalArgumentException.");
    }

    private static void esperarIllegalState(Runnable acao) {
        testes++;
        try {
            acao.run();
        } catch (IllegalStateException esperado) {
            return;
        }
        throw new AssertionError("Era esperada IllegalStateException.");
    }

    private static String capturar(Runnable acao) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream saida = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(saida);
            acao.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }
}
