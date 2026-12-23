public class RegistroServico extends Registro {
    private final String servico;
    private final int duracaoMinutos;

    public RegistroServico(int codigo, String servico, int duracaoMinutos) {
        super(codigo);
        if (servico == null || servico.trim().isEmpty()) throw new IllegalArgumentException("Serviço obrigatório.");
        if (duracaoMinutos <= 0) throw new IllegalArgumentException("Duração deve ser positiva.");
        this.servico = servico.trim();
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public String resumir() {
        return "Registro de serviço #" + getCodigo() + " | " + servico + " | " + duracaoMinutos + " min";
    }
}