import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;
import java.util.TreeSet;

public class TestesAula14 {
    private static int testes;

    public static void main(String[] args) {
        catalogo();
        fila();
        historico();
        validacoes();
        System.out.println("Todos os " + testes + " testes da Aula 14 passaram.");
    }

    private static void catalogo() {
        TreeSet<String> itens = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        verificar(capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("Teclado\n"))).contains("sucesso"), "Cadastro válido.");
        verificar(itens.size() == 1, "Produto incluído.");
        capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("teclado\n")));
        verificar(itens.size() == 1, "Duplicidade ignorando caixa.");
        verificar(capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("  \n"))).contains("branco"), "Nome vazio recusado.");
        capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("Mouse\n")));
        String lista = capturar(() -> CatalogoTechStore.exibirCatalogo(itens));
        verificar(lista.indexOf("Mouse") < lista.indexOf("Teclado"), "Ordenação alfabética.");
        capturar(() -> CatalogoTechStore.removerProduto(itens, new Scanner("mouse\n")));
        verificar(!itens.contains("Mouse"), "Remoção sem diferenciar caixa.");
        verificar(capturar(() -> CatalogoTechStore.removerProduto(itens, new Scanner("Monitor\n"))).contains("não encontrado"), "Produto inexistente.");
    }

    private static void fila() {
        Queue<String> fila = new LinkedList<>();
        verificar(capturar(() -> Filadeatendimentotechstore.atenderCliente(fila)).contains("Não há clientes"), "Fila vazia.");
        capturar(() -> Filadeatendimentotechstore.cadastrarCliente(fila, new Scanner("Ana\n")));
        capturar(() -> Filadeatendimentotechstore.cadastrarCliente(fila, new Scanner("Bruno\n")));
        verificar(fila.size() == 2, "Dois clientes cadastrados.");
        String exibicao = capturar(() -> Filadeatendimentotechstore.exibirFila(fila));
        verificar(exibicao.indexOf("Ana") < exibicao.indexOf("Bruno"), "Ordem FIFO exibida.");
        capturar(() -> Filadeatendimentotechstore.atenderCliente(fila));
        verificar("Bruno".equals(fila.peek()), "Primeiro a entrar é o primeiro atendido.");
        capturar(() -> Filadeatendimentotechstore.atenderCliente(fila));
        verificar(fila.isEmpty(), "Fila esvaziada.");
        verificar(capturar(() -> Filadeatendimentotechstore.cadastrarCliente(fila, new Scanner("  \n"))).contains("branco"), "Nome vazio recusado.");
    }

    private static void historico() {
        Stack<String> pilha = new Stack<>();
        verificar(capturar(() -> HistoricoOperacoesTechStore.exibirTopo(pilha)).contains("Histórico vazio"), "Topo de pilha vazia.");
        verificar(capturar(() -> HistoricoOperacoesTechStore.desfazerOperacao(pilha)).contains("Histórico vazio"), "Pop em pilha vazia.");
        capturar(() -> HistoricoOperacoesTechStore.registrarOperacao(pilha, new Scanner("Acesso administrativo\n"), "Login", "Usuário"));
        capturar(() -> HistoricoOperacoesTechStore.registrarOperacao(pilha, new Scanner("\n"), "Cadastro", "Descrição"));
        verificar(pilha.size() == 2, "Operações registradas.");
        verificar("Cadastro".equals(pilha.peek()), "Última operação no topo.");
        verificar(capturar(() -> HistoricoOperacoesTechStore.exibirTopo(pilha)).contains("Cadastro"), "Consulta do topo.");
        capturar(() -> HistoricoOperacoesTechStore.desfazerOperacao(pilha));
        verificar("Login - Acesso administrativo".equals(pilha.peek()), "Desfazer remove somente o topo.");
    }

    private static void validacoes() {
        excecao(() -> CatalogoTechStore.exibirCatalogo(null));
        excecao(() -> Filadeatendimentotechstore.exibirFila(null));
        excecao(() -> HistoricoOperacoesTechStore.exibirHistorico(null));
        excecao(() -> HistoricoOperacoesTechStore.registrarOperacao(new Stack<>(), new Scanner(""), " ", "Detalhe"));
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

    private static void verificar(boolean ok, String mensagem) {
        testes++;
        if (!ok) throw new AssertionError(mensagem);
    }

    private static void excecao(Runnable acao) {
        testes++;
        try { acao.run(); }
        catch (IllegalArgumentException esperado) { return; }
        throw new AssertionError("Era esperada IllegalArgumentException.");
    }
}
