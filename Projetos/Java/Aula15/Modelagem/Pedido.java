import java.util.Locale;

public class Pedido {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private int numero;
    private Cliente cliente;
    private Produto produto;
    private double valor;

    public Pedido(int numero, Cliente cliente, Produto produto) {
        setNumero(numero);
        setCliente(cliente);
        setProduto(produto);
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) {
        if (numero <= 0) throw new IllegalArgumentException("Número do pedido deve ser maior que zero.");
        this.numero = numero;
    }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) {
        if (cliente == null) throw new IllegalArgumentException("O pedido precisa de um cliente.");
        this.cliente = cliente;
    }
    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) {
        if (produto == null) throw new IllegalArgumentException("O pedido precisa de um produto.");
        this.produto = produto;
        this.valor = produto.getPreco();
    }
    public double getValor() { return valor; }
    public void setValor(double valor) {
        if (!Double.isFinite(valor) || valor < 0) throw new IllegalArgumentException("Valor deve ser finito e não negativo.");
        this.valor = valor;
    }

    public void exibirDados() {
        System.out.println("Pedido #" + numero);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Valor: " + String.format(LOCALE_BR, "R$ %,.2f", valor));
    }
}
