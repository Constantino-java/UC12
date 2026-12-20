public class Cliente {
    private String nome;
    private String email;
    private String telefone;
    private String cpf;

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
    public void setNome(String nome) { this.nome = validarTexto(nome, "Nome"); }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = validarTexto(email, "E-mail"); }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = validarTexto(telefone, "Telefone"); }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = validarTexto(cpf, "CPF"); }

    public void exibirDados() {
        System.out.println("Cliente: " + nome);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("CPF: " + cpf);
    }
}
