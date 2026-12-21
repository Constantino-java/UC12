package techstore;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import techstore.controller.ClienteController;
import techstore.model.Cliente;
import techstore.view.ClienteView;

public class ClienteTestes {
    private static int testes;

    public static void main(String[] args) {
        testarCadastroValido();
        testarDadosObrigatorios();
        testarCodigoInvalido();
        testarConsultaNaView();
        testarClienteNaoEncontrado();
        System.out.println("Todos os " + testes + " testes de Cliente passaram.");
    }

    private static void testarCadastroValido() {
        Cliente cliente = new Cliente(1, "  Ana Souza  ", "  ana@example.com  ");
        verificar(cliente.getCodigo() == 1, "Código deve ser preservado.");
        verificar("Ana Souza".equals(cliente.getNome()), "Nome deve ser normalizado.");
        verificar("ana@example.com".equals(cliente.getEmail()), "E-mail deve ser normalizado.");
    }

    private static void testarDadosObrigatorios() {
        verificarExcecao(() -> new Cliente(1, null, "ana@example.com"));
        verificarExcecao(() -> new Cliente(1, "   ", "ana@example.com"));
        verificarExcecao(() -> new Cliente(1, "Ana", null));
        verificarExcecao(() -> new Cliente(1, "Ana", "   "));
    }

    private static void testarCodigoInvalido() {
        verificarExcecao(() -> new Cliente(0, "Ana", "ana@example.com"));
        verificarExcecao(() -> new Cliente(-1, "Ana", "ana@example.com"));
    }

    private static void testarConsultaNaView() {
        String saida = capturarSaida(() ->
            new ClienteController(new ClienteView()).consultarCliente(
                new Cliente(2, "Bruno Lima", "bruno@example.com")));
        verificar(saida.contains("Cliente #2"), "View deve exibir o código.");
        verificar(saida.contains("Nome: Bruno Lima"), "View deve exibir o nome.");
        verificar(saida.contains("E-mail: bruno@example.com"), "View deve exibir o e-mail.");
    }

    private static void testarClienteNaoEncontrado() {
        String saida = capturarSaida(() ->
            new ClienteController(new ClienteView()).consultarCliente(null));
        verificar(saida.contains("Cliente não encontrado."),
            "View deve informar quando o cliente não existe.");
    }

    private static String capturarSaida(Runnable acao) {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream captura = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(captura);
            acao.run();
        } finally {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }

    private static void verificarExcecao(Runnable acao) {
        testes++;
        try {
            acao.run();
        } catch (IllegalArgumentException esperada) {
            return;
        }
        throw new AssertionError("Era esperada uma IllegalArgumentException.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        testes++;
        if (!condicao) throw new AssertionError(mensagem);
    }
}
