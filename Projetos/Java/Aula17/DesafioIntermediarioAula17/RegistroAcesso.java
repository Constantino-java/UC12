public class RegistroAcesso extends Registro {
    private final String usuario;
    private final String acao;

    public RegistroAcesso(int codigo, String usuario, String acao) {
        super(codigo);
        if (usuario == null || usuario.trim().isEmpty()) throw new IllegalArgumentException("Usuário obrigatório.");
        if (acao == null || acao.trim().isEmpty()) throw new IllegalArgumentException("Ação obrigatória.");
        this.usuario = usuario.trim();
        this.acao = acao.trim();
    }

    @Override
    public String resumir() {
        return "Registro de acesso #" + getCodigo() + " | Usuário: " + usuario + " | Ação: " + acao;
    }
}