package techstore.model;

public class Produto {
    private final int codigo;
    private final String nome;
    private final double preco;
    private int estoque;

    public Produto(int codigo, String nome, double preco, int estoque) {
        if (codigo <= 0) throw new IllegalArgumentException("Código do produto deve ser maior que zero.");
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome do produto não pode ficar em branco.");
        if (!Double.isFinite(preco) || preco <= 0) throw new IllegalArgumentException("Preço do produto deve ser maior que zero e finito.");
        if (estoque < 0) throw new IllegalArgumentException("Estoque inicial não pode ser negativo.");
        this.codigo = codigo;
        this.nome = nome.trim();
        this.preco = preco;
        this.estoque = estoque;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public double vender(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("A quantidade vendida deve ser maior que zero.");
        if (quantidade > estoque) {
            throw new IllegalStateException("Estoque insuficiente para \"" + nome + "\". Disponível: " + estoque + " unidade(s).");
        }
        double total = preco * quantidade;
        if (!Double.isFinite(total)) {
            throw new IllegalStateException("O valor total da venda excede o limite numérico suportado.");
        }
        estoque -= quantidade;
        return total;
    }
}