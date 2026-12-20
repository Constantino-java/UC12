import java.util.Locale;

public class Produto {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    private String nome;
    private double preco;
    private int estoque;
    private String categoria;

    public Produto(String nome, double preco, int estoque, String categoria) {
        this.nome = validarTexto(nome, "Sem nome");
        this.preco = validarPreco(preco);
        if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        this.estoque = estoque;
        this.categoria = validarTexto(categoria, "Sem categoria");
    }

    public Produto(String nome, double preco) {
        this(nome, preco, 0, "Sem categoria");
    }

    private static String validarTexto(String valor, String padrao) {
        return valor != null && !valor.trim().isEmpty() ? valor.trim() : padrao;
    }

    private static double validarPreco(double valor) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException("Preço deve ser um número finito e não negativo.");
        }
        return valor;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = validarTextoObrigatorio(nome, "Nome"); }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = validarPreco(preco); }
    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) {
        if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        this.estoque = estoque;
    }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = validarTextoObrigatorio(categoria, "Categoria"); }

    private static String validarTextoObrigatorio(String valor, String campo) {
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
        try {
            estoque = Math.addExact(estoque, quantidade);
        } catch (ArithmeticException e) {
            throw new IllegalStateException("A reposição excede o limite do estoque.", e);
        }
    }

    public void alterarPreco(double novoPreco) { setPreco(novoPreco); }

    public void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: " + String.format(LOCALE_BR, "R$ %,.2f", preco));
        System.out.println("Estoque: " + estoque + " unidade(s)");
    }
}
