import java.util.Locale;

public class ItemCatalogo {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private final String descricao;
    private final double preco;

    public ItemCatalogo(String descricao, double preco) {
        this.descricao = validarTexto(descricao, "Descrição");
        if (!Double.isFinite(preco) || preco <= 0) {
            throw new IllegalArgumentException("Preço deve ser finito e maior que zero.");
        }
        this.preco = preco;
    }

    protected static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        }
        return valor.trim();
    }

    protected static int validarInteiroPositivo(int valor, String campo) {
        if (valor <= 0) throw new IllegalArgumentException(campo + " deve ser maior que zero.");
        return valor;
    }

    public static String formatarMoeda(double valor) {
        if (!Double.isFinite(valor)) throw new IllegalArgumentException("Valor monetário inválido.");
        return String.format(LOCALE_BR, "R$ %,.2f", valor);
    }

    public String getDescricao() { return descricao; }
    public double getPreco() { return preco; }
    protected String formatarPreco() { return formatarMoeda(preco); }

    public String apresentar() {
        return descricao + " - " + formatarPreco();
    }
}
