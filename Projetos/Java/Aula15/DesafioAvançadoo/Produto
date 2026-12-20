import java.util.Locale;

public class Produto {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");

    private final int codigo;
    private String nome;
    private double preco;
    private int estoque;
    private String categoria;

    public Produto(int codigo, String nome, double preco, int estoque, String categoria) {
        if (codigo <= 0) throw new IllegalArgumentException("Código deve ser maior que zero.");
        if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        this.codigo = codigo;
        this.nome = validarTexto(nome, "Nome do produto");
        this.preco = validarPreco(preco);
        this.estoque = estoque;
        this.categoria = validarTexto(categoria, "Categoria");
    }

    public Produto(int codigo, String nome, double preco) {
        this(codigo, nome, preco, 0, "Sem categoria");
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        return valor.trim();
    }

    private static double validarPreco(double valor) {
        if (!Double.isFinite(valor) || valor < 0) throw new IllegalArgumentException("Preço inválido.");
        return valor;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = validarTexto(nome, "Nome do produto"); }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = validarPreco(preco); }
    public void alterarPreco(double novoPreco) { setPreco(novoPreco); }
    public int getEstoque() { return estoque; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = validarTexto(categoria, "Categoria"); }

    public boolean temEstoque(int quantidade) {
        return quantidade > 0 && estoque >= quantidade;
    }

    public void vender(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        if (quantidade > estoque) throw new IllegalStateException("Estoque insuficiente para " + nome + ". Disponível: " + estoque + ".");
        estoque -= quantidade;
    }

    public void reporEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade reposta deve ser maior que zero.");
        try {
            estoque = Math.addExact(estoque, quantidade);
        } catch (ArithmeticException e) {
            throw new IllegalStateException("A reposição ultrapassa o limite máximo de estoque.", e);
        }
    }

    public void exibirDados() {
        System.out.println("Produto: [" + codigo + "] " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Preço: " + String.format(LOCALE_BR, "R$ %,.2f", preco));
        System.out.println("Estoque: " + estoque + " unidade(s)");
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + nome + " | " + categoria
            + " | " + String.format(LOCALE_BR, "R$ %,.2f", preco) + " | Estoque: " + estoque;
    }
}