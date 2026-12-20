package techstore.model;

public class Cliente {
    private final int codigo;
    private final String nome;
    private final String email;

    public Cliente(int codigo, String nome, String email) {
        if (codigo <= 0) throw new IllegalArgumentException("Código do cliente deve ser positivo.");
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome do cliente obrigatório.");
        if (email == null || email.trim().isEmpty()) throw new IllegalArgumentException("E-mail do cliente obrigatório.");
        this.codigo = codigo;
        this.nome = nome.trim();
        this.email = email.trim();
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}