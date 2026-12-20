public class PedidoTestes {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Cliente Teste", "teste@example.com", "(51) 99999-0000", "000.000.000-00");
        Produto comum = new Produto(1, "Mouse", 50.0, 10, "Periféricos");
        Pedido pedido = new Pedido(1, cliente);

        pedido.adicionarItem(comum, 2);
        verificar(pedido.getValorTotal() == 100.0, "Total inicial deve ser 100.");
        verificar(pedido.getItens().get(0).getQuantidade() == 2, "Quantidade inicial deve ser 2.");

        esperarExcecao(() -> pedido.adicionarItem(comum, 9), IllegalArgumentException.class);
        verificar(pedido.getValorTotal() == 100.0, "Tentativa acima do estoque não pode alterar o total.");
        verificar(pedido.getItens().get(0).getQuantidade() == 2, "Tentativa inválida não pode alterar a quantidade.");

        Produto extremo = new Produto(2, "Produto extremo", Double.MAX_VALUE, 2, "Teste");
        esperarExcecao(() -> pedido.adicionarItem(extremo, 2), IllegalStateException.class);
        verificar(pedido.getItens().size() == 1, "Falha por overflow não pode adicionar item.");
        verificar(pedido.getValorTotal() == 100.0, "Falha por overflow não pode alterar o total.");

        pedido.adicionarItem(comum, 1);
        verificar(pedido.getItens().get(0).getQuantidade() == 3, "Adição válida deve acumular quantidade.");
        verificar(pedido.getValorTotal() == 150.0, "Total deve ser recalculado após adição válida.");

        // Um segundo objeto com o mesmo código não pode fornecer um estoque
        // artificialmente maior para a linha já existente no pedido.
        Produto produtoLimitado = new Produto(4, "Teclado", 25.0, 10, "Periféricos");
        Pedido pedidoComCodigoRepetido = new Pedido(2, cliente);
        pedidoComCodigoRepetido.adicionarItem(produtoLimitado, 2);
        Produto mesmoCodigoOutroObjeto = new Produto(4, "Teclado alternativo", 1.0, 100, "Teste");
        esperarExcecao(() -> pedidoComCodigoRepetido.adicionarItem(mesmoCodigoOutroObjeto, 9),
            IllegalArgumentException.class);
        verificar(pedidoComCodigoRepetido.getItens().get(0).getQuantidade() == 2,
            "Código repetido não pode contornar o estoque da instância original.");
        verificar(pedidoComCodigoRepetido.getValorTotal() == 50.0,
            "Tentativa com código repetido não pode alterar o total.");

        pedido.finalizar();
        verificar(pedido.getStatus() == Pedido.StatusPedido.FINALIZADO, "Pedido deve ser finalizado.");
        verificar(comum.getEstoque() == 7, "Finalização deve baixar estoque.");
        esperarExcecao(pedido::finalizar, IllegalStateException.class);
        verificar(comum.getEstoque() == 7, "Tentar finalizar novamente não pode baixar estoque outra vez.");
        pedido.cancelar();
        verificar(comum.getEstoque() == 10, "Cancelamento deve estornar estoque.");
        verificar(pedido.getStatus() == Pedido.StatusPedido.CANCELADO, "Status deve ser cancelado.");
        esperarExcecao(pedido::cancelar, IllegalStateException.class);
        esperarExcecao(pedido::finalizar, IllegalStateException.class);
        esperarExcecao(() -> pedido.adicionarItem(comum, 1), IllegalStateException.class);
        verificar(comum.getEstoque() == 10, "Operações repetidas após cancelamento não podem alterar estoque.");

        Produto produtoSemMovimento = new Produto(5, "Webcam", 120.0, 4, "Periféricos");
        Pedido pedidoAberto = new Pedido(3, cliente);
        pedidoAberto.adicionarItem(produtoSemMovimento, 2);
        pedidoAberto.cancelar();
        verificar(produtoSemMovimento.getEstoque() == 4,
            "Cancelar pedido ainda aberto não pode movimentar o estoque.");
        verificar(pedidoAberto.getStatus() == Pedido.StatusPedido.CANCELADO,
            "Pedido aberto cancelado deve assumir status CANCELADO.");

        System.out.println("Todos os testes do pedido passaram.");
    }

    private static void verificar(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }

    private static void esperarExcecao(Runnable acao, Class<? extends RuntimeException> tipo) {
        try {
            acao.run();
        } catch (RuntimeException e) {
            if (tipo.isInstance(e)) return;
            throw new AssertionError("Exceção inesperada: " + e.getClass().getSimpleName(), e);
        }
        throw new AssertionError("Era esperada a exceção " + tipo.getSimpleName() + ".");
    }
}
