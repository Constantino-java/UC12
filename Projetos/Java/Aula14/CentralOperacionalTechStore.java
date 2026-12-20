import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;

public class CentralOperacionalTechStore {
    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        Stack<String> historico = new Stack<>();
        TreeSet<String> produtos = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        TreeMap<Integer, String> catalogoPorCodigo = new TreeMap<>();
        produtos.add("Mouse Gamer");
        produtos.add("Teclado Mecânico");
        produtos.add("Monitor 24");
        catalogoPorCodigo.put(101, "Mouse Gamer");
        catalogoPorCodigo.put(102, "Teclado Mecânico");
        catalogoPorCodigo.put(103, "Monitor 24");

        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = -1;
            while (opcao != 0) {
                exibirMenu();
                if (!scanner.hasNextLine()) {
                    System.out.println("\nEntrada encerrada. Central finalizada.");
                    break;
                }
                try {
                    opcao = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida: informe um número.");
                    continue;
                }
                switch (opcao) {
                    case 1: adicionarCliente(fila, scanner); break;
                    case 2: atenderCliente(fila, historico); break;
                    case 3: registrarOperacao(historico, scanner); break;
                    case 4: exibirHistorico(historico); break;
                    case 5: exibirProdutos(produtos, catalogoPorCodigo); break;
                    case 0: System.out.println("Central encerrada."); break;
                    default: System.out.println("Opção inválida.");
                }
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== CENTRAL OPERACIONAL TECHSTORE ===");
        System.out.println("1 - Adicionar Cliente");
        System.out.println("2 - Atender Cliente");
        System.out.println("3 - Registrar Operação");
        System.out.println("4 - Mostrar Histórico");
        System.out.println("5 - Mostrar Produtos");
        System.out.println("0 - Sair");
        System.out.print("Opção: ");
    }

    private static void adicionarCliente(Queue<String> fila, Scanner scanner) {
        System.out.print("Nome do cliente: ");
        if (!scanner.hasNextLine()) { System.out.println("\\nEntrada encerrada; cadastro cancelado."); return; }
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) { System.out.println("Nome obrigatório."); return; }
        fila.offer(nome);
        System.out.println("Cliente adicionado. Posição: " + fila.size());
    }

    private static void atenderCliente(Queue<String> fila, Stack<String> historico) {
        String cliente = fila.poll();
        if (cliente == null) { System.out.println("Fila vazia: nenhum cliente para atender."); return; }
        String registro = "Atendimento de " + cliente;
        historico.push(registro);
        System.out.println(registro);
    }

    private static void registrarOperacao(Stack<String> historico, Scanner scanner) {
        System.out.print("Descrição da operação: ");
        if (!scanner.hasNextLine()) { System.out.println("\\nEntrada encerrada; operação não registrada."); return; }
        String descricao = scanner.nextLine().trim();
        if (descricao.isEmpty()) { System.out.println("Descrição obrigatória."); return; }
        historico.push(descricao);
        System.out.println("Operação registrada no histórico.");
    }

    private static void exibirHistorico(Stack<String> historico) {
        if (historico.empty()) { System.out.println("Histórico vazio."); return; }
        System.out.println("Histórico (mais recente primeiro):");
        for (int i = historico.size() - 1; i >= 0; i--) System.out.println("- " + historico.get(i));
    }

    private static void exibirProdutos(TreeSet<String> produtos, TreeMap<Integer, String> catalogo) {
        System.out.println("Produtos únicos e ordenados: " + produtos);
        System.out.println("Catálogo ordenado por código: " + catalogo);
    }
}