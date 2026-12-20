public class Cliente {
    private final String nome;
    private final String email;
    private final String telefone;
    private final String cpf;

    public Cliente(String nome, String email, String telefone, String cpf) {
        this.nome = validarTexto(nome, "Nome");
        this.email = validarTexto(email, "E-mail");
        this.telefone = validarTexto(telefone, "Telefone");
        this.cpf = validarTexto(cpf, "CPF");
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        }
        return valor.trim();
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getCpf() { return cpf; }

    @Override
    public String toString() {
        return nome + " | CPF: " + cpf + " | E-mail: " + email + " | Telefone: " + telefone;
    }
}