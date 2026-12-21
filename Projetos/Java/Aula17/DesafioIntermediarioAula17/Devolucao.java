import java.util.Locale;

public class Devolucao implements Comprovante {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private final int numero;
    private final String cliente;
    private final String produto;
    private final String motivo;
    private final double valorEstornado;

    public Devolucao(int numero, String cliente, String produto, String motivo, double valorEstornado) {
        if (numero <= 0) throw new IllegalArgumentException("Número da devolução deve ser positivo.");
        if (!Double.isFinite(valorEstornado) || valorEstornado < 0)
            throw new IllegalArgumentException("Valor estornado deve ser finito e não negativo.");
        this.numero = numero;
        this.cliente = validarTexto(cliente, "Cliente");
        this.produto = validarTexto(produto, "Produto");
        this.motivo = validarTexto(motivo, "Motivo");
        this.valorEstornado = valorEstornado;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty())
            throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        return valor.trim();
    }

    @Override
    public String gerarDescricao() {
        return "[DEVOLUÇÃO #" + numero + "] Cliente: " + cliente + " | Produto: " + produto
            + " | Motivo: " + motivo + " | Estorno: "
            + String.format(LOCALE_BR, "R$ %,.2f", valorEstornado);
    }
}
