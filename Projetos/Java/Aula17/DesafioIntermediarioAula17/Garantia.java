public class Garantia implements Comprovante {
    private final int numero;
    private final String cliente;
    private final String produto;
    private final int diasCobertura;

    public Garantia(int numero, String cliente, String produto, int diasCobertura) {
        if (numero <= 0) throw new IllegalArgumentException("Número da garantia deve ser positivo.");
        if (diasCobertura <= 0) throw new IllegalArgumentException("Prazo de cobertura deve ser positivo.");
        this.numero = numero;
        this.cliente = validarTexto(cliente, "Cliente");
        this.produto = validarTexto(produto, "Produto");
        this.diasCobertura = diasCobertura;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty())
            throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        return valor.trim();
    }

    @Override
    public String gerarDescricao() {
        return "[GARANTIA #" + numero + "] Cliente: " + cliente + " | Produto: " + produto
            + " | Cobertura: " + diasCobertura + " dia(s)";
    }
}
