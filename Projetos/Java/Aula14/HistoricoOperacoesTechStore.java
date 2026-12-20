import java.util.Scanner;
import java.util.Stack;

public class HistoricoOperacoesTechStore {
    public static void main(String[] args) {
        Stack<String> historico = new Stack<>();
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                exibirMenu();
                if (!scanner.hasNextLine()) {
                    System.out.println("\nEntrada encerrada. Histórico finalizado.");
                    break;
                }
                try { opcao = Integer.parseInt(scanner.nextLine().trim()); }
                catch (NumberFormatException e) { opcao = -1; System.out.println("Entrada inválida. Digite apenas números."); continue; }
                switch (opcao) {
                    case 1: registrarOperacao(historico, scanner, "Login", "Usuário"); break;
                    case 2: registrarOperacao(historico, scanner, "Cadastro", "Descrição do cadastro"); break;
                    case 3: registrarOperacao(historico, scanner, "Exclusão", "Descrição da exclusão"); break;
                    case 4: registrarOperacao(historico, scanner, "Alteração", "Descrição da alteração"); break;
                    case 5: exibirHistorico(historico); break;
                    case 6: exibirTopo(historico); break;
                    case 7: desfazerOperacao(historico); break;
                    case 0: System.out.println("Sistema de histórico de operações TechStore encerrado."); break;
                    default: System.out.println("Opção inválida. Tente novamente.");
                }
            } while (opcao != 0);
        }
    }

    public static void exibirMenu() {
        System.out.println("\n=== HISTÓRICO DE OPERAÇÕES TECHSTORE ===");
        System.out.println("1 - Registrar Login");
        System.out.println("2 - Registrar Cadastro");
        System.out.println("3 - Registrar Exclusão");
        System.out.println("4 - Registrar Alteração");
        System.out.println("5 - Exibir histórico");
        System.out.println("6 - Exibir última operação (topo)");
        System.out.println("7 - Desfazer última operação (pop)");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void registrarOperacao(Stack<String> historico, Scanner scanner, String tipo, String promptDetalhe) {
        if (historico == null || scanner == null) throw new IllegalArgumentException("Histórico e scanner não podem ser nulos.");
        if (tipo == null || tipo.trim().isEmpty()) throw new IllegalArgumentException("Tipo de operação não pode ficar em branco.");
        System.out.print(promptDetalhe + " (opcional, Enter para pular): ");
        if (!scanner.hasNextLine()) { System.out.println("\\nEntrada encerrada; operação não registrada."); return; }
        String detalhe = scanner.nextLine().trim();
        String registro = detalhe.isEmpty() ? tipo.trim() : tipo.trim() + " - " + detalhe;
        historico.push(registro);
        System.out.println("Operação registrada no topo da pilha: " + registro);
    }

    public static void exibirHistorico(Stack<String> historico) {
        if (historico == null) throw new IllegalArgumentException("Histórico não pode ser nulo.");
        System.out.println("\n--- Histórico de Operações (LIFO - Mais recente primeiro) ---");
        if (historico.isEmpty()) { System.out.println("Nenhuma operação registrada no histórico."); return; }
        for (int i = historico.size() - 1; i >= 0; i--) {
            System.out.println((historico.size() - i) + " - " + historico.get(i) + (i == historico.size() - 1 ? " (topo)" : ""));
        }
        System.out.println("Total de operações: " + historico.size());
    }

    public static void exibirTopo(Stack<String> historico) {
        if (historico == null) throw new IllegalArgumentException("Histórico não pode ser nulo.");
        if (historico.isEmpty()) { System.out.println("Histórico vazio: nenhuma operação registrada."); return; }
        System.out.println("Última operação (topo): " + historico.peek());
    }

    public static void desfazerOperacao(Stack<String> historico) {
        if (historico == null) throw new IllegalArgumentException("Histórico não pode ser nulo.");
        if (historico.isEmpty()) { System.out.println("Histórico vazio: não há operação para desfazer."); return; }
        String removida = historico.pop();
        System.out.println("Operação removida do topo: " + removida);
        System.out.println(historico.isEmpty() ? "O histórico agora está vazio." : "Nova operação no topo: " + historico.peek());
    }
}
