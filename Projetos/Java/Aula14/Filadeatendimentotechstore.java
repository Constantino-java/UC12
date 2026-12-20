import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Filadeatendimentotechstore {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao;
            do {
                exibirMenu();
                if (!scanner.hasNextLine()) {
                    System.out.println("\nEntrada encerrada. Fila finalizada.");
                    break;
                }
                try { opcao = Integer.parseInt(scanner.nextLine().trim()); }
                catch (NumberFormatException e) { opcao = -1; System.out.println("Entrada inválida. Digite apenas números."); continue; }
                switch (opcao) {
                    case 1: cadastrarCliente(fila, scanner); break;
                    case 2: exibirFila(fila); break;
                    case 3: atenderCliente(fila); break;
                    case 0: System.out.println("Sistema de atendimento TechStore encerrado."); break;
                    default: System.out.println("Opção inválida. Tente novamente.");
                }
            } while (opcao != 0);
        }
    }

    public static void exibirMenu() {
        System.out.println("\n=== FILA DE ATENDIMENTO TECHSTORE ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Exibir fila");
        System.out.println("3 - Atender cliente");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void cadastrarCliente(Queue<String> fila, Scanner scanner) {
        if (fila == null || scanner == null) throw new IllegalArgumentException("Fila e scanner não podem ser nulos.");
        System.out.print("Nome do cliente: ");
        if (!scanner.hasNextLine()) { System.out.println("\\nEntrada encerrada; cadastro cancelado."); return; }
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) { System.out.println("Cadastro cancelado: o nome não pode ficar em branco."); return; }
        fila.add(nome);
        System.out.println("Cliente \"" + nome + "\" adicionado à fila (posição " + fila.size() + ").");
    }

    public static void exibirFila(Queue<String> fila) {
        if (fila == null) throw new IllegalArgumentException("Fila não pode ser nula.");
        System.out.println("\n--- Fila Atual ---");
        if (fila.isEmpty()) { System.out.println("Nenhum cliente aguardando na fila."); return; }
        int posicao = 1;
        for (String cliente : fila) {
            System.out.println(posicao + "º - " + cliente + (posicao == 1 ? " (próximo)" : ""));
            posicao++;
        }
        System.out.println("Total aguardando: " + fila.size());
    }

    public static void atenderCliente(Queue<String> fila) {
        if (fila == null) throw new IllegalArgumentException("Fila não pode ser nula.");
        if (fila.isEmpty()) { System.out.println("Não há clientes aguardando na fila."); return; }
        String atendido = fila.poll();
        System.out.println("Atendendo cliente: " + atendido);
        System.out.println(fila.isEmpty() ? "Todos os clientes foram atendidos." : "Próximo da fila: " + fila.peek());
    }
}
