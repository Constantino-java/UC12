import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Pedido {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    public enum StatusPedido { ABERTO, FINALIZADO, CANCELADO }

    public static class ItemPedido {
        private final Produto produto;
        private int quantidade;
        private final double precoUnitario;

        private ItemPedido(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = produto.getPreco();
        }

        private void adicionarQuantidade(int adicional) {
            this.quantidade = Math.addExact(this.quantidade, adicional);
        }

        public Produto getProduto() { return produto; }
        public int getQuantidade() { return quantidade; }
        public double getPrecoUnitario() { return precoUnitario; }
        public double getSubtotal() { return precoUnitario * quantidade; }
    }

    private final int numero;
    private final Cliente cliente;
    private final List<ItemPedido> itens = new ArrayList<>();
    private double valorTotal;
    private StatusPedido status = StatusPedido.ABERTO;

    public Pedido(int numero, Cliente cliente) {
        if (numero <= 0) throw new IllegalArgumentException("Número do pedido deve ser maior que zero.");
        if (cliente == null) throw new IllegalArgumentException("O pedido precisa estar vinculado a um cliente.");
        this.numero = numero;
        this.cliente = cliente;
    }

    public int getNumero() { return numero; }
    public Cliente getCliente() { return cliente; }
    public List<ItemPedido> getItens() { return Collections.unmodifiableList(itens); }
    public double getValorTotal() { return valorTotal; }
    public StatusPedido getStatus() { return status; }

    public void adicionarItem(Produto produto, int quantidade) {
        validarPedidoAberto();
        if (produto == null) throw new IllegalArgumentException("Produto não pode ser nulo.");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero.");

        ItemPedido existente = buscarItemPorCodigo(produto.getCodigo());
        // O código identifica o produto dentro do pedido. Se já houver uma linha,
        // usa-se a mesma instância cadastrada nela, evitando validar estoque em
        // outro objeto que apenas reutilize o código.
        Produto produtoDoPedido = existente == null ? produto : existente.getProduto();
        final int novaQuantidade;
        try {
            novaQuantidade = Math.addExact(existente == null ? 0 : existente.getQuantidade(), quantidade);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Quantidade total do item excede o limite permitido.", e);
        }
        if (!produtoDoPedido.temEstoque(novaQuantidade)) {
            throw new IllegalArgumentException("Estoque insuficiente para " + produtoDoPedido.getNome() + ". Disponível: " + produtoDoPedido.getEstoque() + ".");
        }

        // Calcula o total candidato antes de alterar a lista: uma falha numérica
        // não pode deixar o pedido parcialmente modificado.
        double novoTotal = 0.0;
        for (ItemPedido item : itens) {
            int qtd = item == existente ? novaQuantidade : item.getQuantidade();
            novoTotal += item.getPrecoUnitario() * qtd;
            if (!Double.isFinite(novoTotal)) {
                throw new IllegalStateException("O valor total do pedido excede o limite numérico.");
            }
        }
        if (existente == null) {
            novoTotal += produto.getPreco() * quantidade;
            if (!Double.isFinite(novoTotal)) {
                throw new IllegalStateException("O valor total do pedido excede o limite numérico.");
            }
            itens.add(new ItemPedido(produto, quantidade));
        } else {
            existente.adicionarQuantidade(quantidade);
        }
        valorTotal = novoTotal;
    }

    public boolean removerItem(int codigoProduto) {
        validarPedidoAberto();
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getProduto().getCodigo() == codigoProduto) {
                itens.remove(i);
                recalcularTotal();
                return true;
            }
        }
        return false;
    }

    public void finalizar() {
        validarPedidoAberto();
        if (itens.isEmpty()) throw new IllegalStateException("Não é possível finalizar um pedido sem itens.");
        for (ItemPedido item : itens) {
            if (!item.getProduto().temEstoque(item.getQuantidade())) {
                throw new IllegalStateException("Estoque insuficiente para finalizar: " + item.getProduto().getNome() + ".");
            }
        }
        for (ItemPedido item : itens) item.getProduto().vender(item.getQuantidade());
        status = StatusPedido.FINALIZADO;
    }

    public void cancelar() {
        if (status == StatusPedido.CANCELADO) throw new IllegalStateException("O pedido já está cancelado.");
        if (status == StatusPedido.FINALIZADO) {
            // Pré-valida todas as reposições para não estornar parcialmente o pedido.
            for (ItemPedido item : itens) {
                if (item.getQuantidade() > Integer.MAX_VALUE - item.getProduto().getEstoque()) {
                    throw new IllegalStateException("Não foi possível estornar o estoque de " + item.getProduto().getNome() + ": limite excedido.");
                }
            }
            for (ItemPedido item : itens) item.getProduto().reporEstoque(item.getQuantidade());
        }
        status = StatusPedido.CANCELADO;
    }

    private void validarPedidoAberto() {
        if (status != StatusPedido.ABERTO) throw new IllegalStateException("Não é possível alterar pedido com status " + status + ".");
    }

    private ItemPedido buscarItemPorCodigo(int codigo) {
        for (ItemPedido item : itens) if (item.getProduto().getCodigo() == codigo) return item;
        return null;
    }

    private void recalcularTotal() {
        double soma = 0.0;
        for (ItemPedido item : itens) {
            soma += item.getSubtotal();
            if (!Double.isFinite(soma)) throw new IllegalStateException("O valor total do pedido excede o limite numérico.");
        }
        valorTotal = soma;
    }

    public void exibirDados() {
        System.out.println("Pedido #" + numero + " | Status: " + status);
        System.out.println("Cliente: " + cliente);
        System.out.println("Itens:");
        if (itens.isEmpty()) System.out.println("  (nenhum item)");
        for (ItemPedido item : itens) {
            Produto p = item.getProduto();
            System.out.println("  - [" + p.getCodigo() + "] " + p.getNome()
                + " | Qtd: " + item.getQuantidade()
                + " | Unit.: " + String.format(LOCALE_BR, "R$ %,.2f", item.getPrecoUnitario())
                + " | Subtotal: " + String.format(LOCALE_BR, "R$ %,.2f", item.getSubtotal()));
        }
        System.out.println("Valor total: " + String.format(LOCALE_BR, "R$ %,.2f", valorTotal));
    }
}