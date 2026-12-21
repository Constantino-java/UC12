import java.io.ByteArrayInputStream;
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
        menusCompletos();
        System.out.println("Todos os " + testes + " testes da Aula 14 passaram.");
    }

    private static void catalogo() {
        TreeSet<String> itens = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        verificar(capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("Teclado\\n"))).contains("sucesso"), "Cadastro válido.");
        verificar(itens.size() == 1, "Produto incluído.");
        capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("teclado\\n")));
        verificar(itens.size() == 1, "Duplicidade ignorando caixa.");
        verificar(capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("  \\n"))).contains("branco"), "Nome vazio recusado.");
        capturar(() -> CatalogoTechStore.cadastrarProduto(itens, new Scanner("Mouse\\n")));
        String lista = capturar(() -> CatalogoTechStore.exibirCatalogo(itens));
        verificar(lista.indexOf("Mouse") < lista.indexOf("Teclado"), "Ordenação alfabética.");
        capturar(() -> CatalogoTechStore.removerProduto(itens, new Scanner("mouse\\n")));
        verificar(!itens.contains("Mouse"), "Remoção sem diferenciar caixa.");
        verificar(capturar(() -> CatalogoTechStore.removerProduto(itens, new Scanner("Monitor\\n"))).contains("não encontrado"), "Produto inexistente.");
    }

    private static void fila() {
        Queue<String> fila = new LinkedList<>();
        verificar(capturar(() -> Filadeatendimentotechstore.atenderCliente(fila)).contains("Não há clientes"), "Fila vazia.");
        capturar(() -> Filadeatendimentotechstore.cadastrarCliente(fila, new Scanner("Ana\\n")));
        capturar(() -> Filadeatendimentotechstore.cadastrarCliente(fila, new Scanner("Bruno\\n")));
        verificar(fila.size() == 2, "Dois clientes cadastrados.");
        String exibicao = capturar(() -> Filadeatendimentotechstore.exibirFila(fila));
        verificar(exibicao.indexOf("Ana") < exibicao.indexOf("Bruno"), "Ordem FIFO exibida.");
        capturar(() -> Filadeatendimentotechstore.atenderCliente(fila));
        verificar("Bruno".equals(fila.peek()), "Primeiro a entrar é o primeiro atendido.");
        capturar(() -> Filadeatendimentotechstore.atenderCliente(fila));
        verificar(fila.isEmpty(), "Fila esvaziada.");
        verificar(capturar(() -> Filadeatendimentotechstore.cadastrarCliente(fila, new Scanner("  \\n"))).contains("branco"), "Nome vazio recusado.");
    }

    private static void historico() {
        Stack<String> pilha = new Stack<>();
        verificar(capturar(() -> HistoricoOperacoesTechStore.exibirTopo(pilha)).contains("Histórico vazio"), "Topo de pilha vazia.");
        verificar(capturar(() -> HistoricoOperacoesTechStore.desfazerOperacao(pilha)).contains("Histórico vazio"), "Pop em pilha vazia.");
        capturar(() -> HistoricoOperacoesTechStore.registrarOperacao(pilha, new Scanner("Acesso administrativo\\n"), "Login", "Usuário"));
        capturar(() -> HistoricoOperacoesTechStore.registrarOperacao(pilha, new Scanner("\\n"), "Cadastro", "Descrição"));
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

    private static void menusCompletos() {
        String catalogo = capturarMenu("abc\\n1\\nMouse\\n1\\nmouse\\n2\\n3\\nMouse\\n0\\n",
                () -> CatalogoTechStore.main(new String[0]));
        verificar(catalogo.contains("Entrada inválida"), "Menu do catálogo trata opção não numérica.");
        verificar(catalogo.contains("já existe"), "Menu do catálogo impede duplicidade.");
        verificar(catalogo.contains("Total de produtos únicos: 1"), "Menu do catálogo lista produtos.");
        verificar(catalogo.contains("removido do catálogo"), "Menu do catálogo remove produto.");

        String fila = capturarMenu("abc\\n3\\n1\\nAna\\n1\\nBruno\\n2\\n3\\n2\\n0\\n",
                () -> Filadeatendimentotechstore.main(new String[0]));
        verificar(fila.contains("Entrada inválida"), "Menu da fila trata opção não numérica.");
        verificar(fila.contains("Não há clientes aguardando"), "Menu da fila trata fila vazia.");
        verificar(fila.contains("Atendendo cliente: Ana"), "Menu da fila atende na ordem FIFO.");
        verificar(fila.contains("Bruno"), "Menu da fila mantém o próximo cliente.");

        String historico = capturarMenu("abc\\n6\\n7\\n1\\nAcesso\\n2\\nCadastro\\n5\\n6\\n7\\n5\\n0\\n",
                () -> HistoricoOperacoesTechStore.main(new String[0]));
        verificar(historico.contains("Entrada inválida"), "Menu do histórico trata opção não numérica.");
        verificar(historico.contains("Histórico vazio"), "Menu do histórico trata pilha vazia.");
        verificar(historico.contains("Cadastro - Cadastro"), "Menu do histórico registra operação.");
        verificar(historico.contains("Operação removida do topo"), "Menu do histórico desfaz operação.");

        String central = capturarMenu("abc\\n2\\n1\\nAna\\n2\\n3\\nAjuste de estoque\\n4\\n5\\n0\\n",
                () -> CentralOperacionalTechStore.main(new String[0]));
        verificar(central.contains("Entrada inválida"), "Central trata opção não numérica.");
        verificar(central.contains("Fila vazia"), "Central trata atendimento sem clientes.");
        verificar(central.contains("Atendimento de Ana"), "Central processa atendimento.");
        verificar(central.contains("Ajuste de estoque"), "Central registra operação no histórico.");
        verificar(central.contains("Produtos únicos e ordenados"), "Central exibe TreeSet.");
        verificar(central.contains("101=Mouse Gamer, 102=Teclado Mecânico, 103=Monitor 24"), "Central exibe TreeMap em ordem de código.");
    }

    private static String capturarMenu(String entrada, Runnable programa) {
        java.io.InputStream entradaOriginal = System.in;
        PrintStream saidaOriginal = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ByteArrayInputStream dados = new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8));
             PrintStream saida = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setIn(dados);
            System.setOut(saida);
            programa.run();
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(saidaOriginal);
        }
        return bytes.toString(StandardCharsets.UTF_8);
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
