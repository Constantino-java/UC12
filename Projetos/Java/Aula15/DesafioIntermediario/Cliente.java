public class Cliente {
    private String nome;
    private String email;
    private String telefone;
    private String cpf;

    public Cliente(String nome, String email, String telefone, String cpf) {
        this.nome = validarTexto(nome, "Não informado");
        this.email = validarTexto(email, "Não informado");
        this.telefone = validarTexto(telefone, "Não informado");
        this.cpf = validarTexto(cpf, "Não informado");
    }

    public Cliente(String nome, String cpf) {
        this(nome, "Não informado", "Não informado", cpf);
    }

    private static String validarTexto(String valor, String padrao) {
        return valor != null && !valor.trim().isEmpty() ? valor.trim() : padrao;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public String getCpf() { return cpf; }

    public void setNome(String nome) { this.nome = validarTextoObrigatorio(nome, "Nome"); }
    public void setEmail(String email) { this.email = validarTextoObrigatorio(email, "E-mail"); }
    public void setTelefone(String telefone) { this.telefone = validarTextoObrigatorio(telefone, "Telefone"); }
    public void setCpf(String cpf) { this.cpf = validarTextoObrigatorio(cpf, "CPF"); }

    private static String validarTextoObrigatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        }
        return valor.trim();
    }

    public void exibirDados() {
        System.out.println("Cliente: " + nome);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("CPF: " + cpf);
    }
}
