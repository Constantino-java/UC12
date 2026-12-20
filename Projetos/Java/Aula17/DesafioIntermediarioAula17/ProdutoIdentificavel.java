public class ProdutoIdentificavel implements Identificavel {
    private final int codigo;
    private final String nome;

    public ProdutoIdentificavel(int codigo, String nome) {
        if (codigo <= 0) throw new IllegalArgumentException("Código deve ser positivo.");
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome obrigatório.");
        this.codigo = codigo;
        this.nome = nome.trim();
    }

    @Override
    public String identificar() { return "Produto #" + codigo + ": " + nome; }
}