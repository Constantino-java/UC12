public class ServicoInstalacao extends ItemCatalogo {
    private static final String[] MODALIDADES = {"Laboratório", "No local", "Remoto"};
    private final int duracaoMinutos;
    private final String modalidade;

    public ServicoInstalacao(String descricao, double preco, int duracaoMinutos, String modalidade) {
        super(descricao, preco);
        if (duracaoMinutos <= 0) throw new IllegalArgumentException("Duração deve ser maior que zero.");
        this.duracaoMinutos = duracaoMinutos;
        this.modalidade = validarModalidade(modalidade);
    }

    private static String validarModalidade(String valor) {
        String limpa = validarTexto(valor, "Modalidade");
        for (String modalidadeValida : MODALIDADES) {
            if (modalidadeValida.equalsIgnoreCase(limpa)) return modalidadeValida;
        }
        throw new IllegalArgumentException("Modalidade inválida. Opções: Laboratório, No local ou Remoto.");
    }

    public int getDuracaoMinutos() { return duracaoMinutos; }
    public String getModalidade() { return modalidade; }

    @Override
    public String apresentar() {
        return super.apresentar() + " | Tipo: Serviço de instalação | Duração: "
            + duracaoMinutos + " min | Modalidade: " + modalidade;
    }
}
