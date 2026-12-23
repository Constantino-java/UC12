import java.util.Locale;

public class Produto {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private String nome;
    private double preco;
    private int estoque;
    private String categoria;

    public Produto(String nome, double preco, int estoque, String categoria) {
        setNome(nome);
        setPreco(preco);
        setEstoque(estoque);
        setCategoria(categoria);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = validarTexto(nome, "Nome"); }
    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        if (!Double.isFinite(preco) || preco < 0) throw new IllegalArgumentException("Preço deve ser finito e não negativo.");
        this.preco = preco;
    }
    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) {
        if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        this.estoque = estoque;
    }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = validarTexto(categoria, "Categoria"); }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        return valor.trim();
    }

    public boolean vender(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        if (quantidade > estoque) return false;
        estoque -= quantidade;
        return true;
    }

    public void reporEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Reposição deve ser maior que zero.");
        try { estoque = Math.addExact(estoque, quantidade); }
        catch (ArithmeticException e) { throw new IllegalStateException("Reposição excede o limite do estoque.", e); }
    }

    public void alterarPreco(double novoPreco) { setPreco(novoPreco); }

    public void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: " + String.format(LOCALE_BR, "R$ %,.2f", preco));
        System.out.println("Estoque: " + estoque + " unidade(s)");
    }
}
