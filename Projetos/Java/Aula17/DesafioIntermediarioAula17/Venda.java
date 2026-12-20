import java.util.Locale;

public class Venda implements Comprovante {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private final int numero;
    private final String cliente;
    private final String produto;
    private final int quantidade;
    private final double precoUnitario;

    public Venda(int numero, String cliente, String produto, int quantidade, double precoUnitario) {
        if (numero <= 0) throw new IllegalArgumentException("Número da venda deve ser maior que zero.");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade vendida deve ser maior que zero.");
        if (!Double.isFinite(precoUnitario) || precoUnitario <= 0) {
            throw new IllegalArgumentException("Preço unitário deve ser finito e maior que zero.");
        }
        double total = quantidade * precoUnitario;
        if (!Double.isFinite(total)) throw new IllegalArgumentException("O total da venda excede o limite numérico.");
        this.numero = numero;
        this.cliente = validarTexto(cliente, "Cliente");
        this.produto = validarTexto(produto, "Produto");
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        return valor.trim();
    }

    public int getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public String getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public double calcularTotal() { return quantidade * precoUnitario; }

    @Override
    public String gerarDescricao() {
        return "[VENDA #" + numero + "] Cliente: " + cliente
            + " | Produto: " + produto + " | Qtd: " + quantidade
            + " | Unit.: " + String.format(LOCALE_BR, "R$ %,.2f", precoUnitario)
            + " | Total: " + String.format(LOCALE_BR, "R$ %,.2f", calcularTotal());
    }
}
