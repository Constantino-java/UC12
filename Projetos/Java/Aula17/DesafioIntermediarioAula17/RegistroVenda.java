public class RegistroVenda extends Registro {
    private final String produto;
    private final double valor;

    public RegistroVenda(int codigo, String produto, double valor) {
        super(codigo);
        if (produto == null || produto.trim().isEmpty()) throw new IllegalArgumentException("Produto obrigatório.");
        if (!Double.isFinite(valor) || valor <= 0) throw new IllegalArgumentException("Valor deve ser positivo.");
        this.produto = produto.trim();
        this.valor = valor;
    }

    @Override
    public String resumir() {
        return "Registro de venda #" + getCodigo() + " | " + produto + " | R$ " + String.format(java.util.Locale.forLanguageTag("pt-BR"), "%,.2f", valor);
    }
}