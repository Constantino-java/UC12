import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DesafioAvancadoTechStore {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    public static void main(String[] args) {
        Produto mouse = new Produto(101, "Mouse Gamer", 199.90, 10, "Periféricos");
        Produto teclado = new Produto(102, "Teclado Mecânico", 349.90, 5, "Periféricos");
        Produto monitor = new Produto(103, "Monitor 24\"", 899.00, 3, "Monitores");

        Cliente joao = new Cliente("João Silva", "joao.silva@email.com", "(11) 99999-0000", "123.456.789-00");
        Cliente maria = new Cliente("Maria Oliveira", "maria.oliveira@email.com", "(11) 98888-2222", "111.222.333-44");

        List<Pedido> pedidos = new ArrayList<>();

        Pedido pedido1 = new Pedido(1001, joao);
        pedido1.adicionarItem(mouse, 2);
        pedido1.adicionarItem(teclado, 1);
        pedido1.adicionarItem(mouse, 1);
        pedido1.finalizar();
        pedidos.add(pedido1);
        pedido1.exibirDados();

        System.out.println("\n=== ALTERAÇÃO DE PREÇO NO CATÁLOGO ===");
        mouse.alterarPreco(229.90);
        System.out.println("Novo preço do Mouse Gamer: " + formatarMoeda(mouse.getPreco()));
        System.out.println("Total preservado no Pedido #1001: " + formatarMoeda(pedido1.getValorTotal()));

        Pedido pedido2 = new Pedido(1002, joao);
        pedido2.adicionarItem(monitor, 1);
        pedido2.adicionarItem(mouse, 1);
        pedido2.finalizar();
        pedidos.add(pedido2);
        pedido2.exibirDados();

        Pedido pedido3 = new Pedido(1003, maria);
        pedido3.adicionarItem(monitor, 2);
        pedido3.finalizar();
        pedido3.cancelar();
        pedidos.add(pedido3);

        try {
            pedido1.adicionarItem(mouse, 1);
        } catch (IllegalStateException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }

        try {
            Pedido invalido = new Pedido(1004, maria);
            invalido.adicionarItem(monitor, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Bloqueado: " + e.getMessage());
        }

        try {
            pedido1.getItens().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Lista de itens protegida contra alteração externa.");
        }

        double totalGastoJoao = 0.0;
        for (Pedido pedido : pedidos) {
            if (pedido.getCliente().getCpf().equals(joao.getCpf())
                    && pedido.getStatus() == Pedido.StatusPedido.FINALIZADO) {
                totalGastoJoao += pedido.getValorTotal();
            }
        }
        System.out.println("Total em pedidos finalizados de João: " + formatarMoeda(totalGastoJoao));
        System.out.println("\n=== ESTOQUE FINAL ===");
        System.out.println(mouse);
        System.out.println(teclado);
        System.out.println(monitor);
    }

    private static String formatarMoeda(double valor) {
        return String.format(LOCALE_BR, "R$ %,.2f", valor);
    }
}