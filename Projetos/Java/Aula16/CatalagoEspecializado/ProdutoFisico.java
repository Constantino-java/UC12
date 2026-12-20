public class ProdutoFisico extends ItemCatalogo {
    private final int estoque;

    public ProdutoFisico(String descricao, double preco, int estoque) {
        super(descricao, preco);
        if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        this.estoque = estoque;
    }

    public int getEstoque() { return estoque; }

    @Override
    public String apresentar() {
        return super.apresentar() + " | Tipo: Produto físico | Estoque: " + estoque + " unidade(s)";
    }
}
