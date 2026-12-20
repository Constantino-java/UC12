import java.util.Locale;

public class Servico implements Comprovante {
    private static final Locale LOCALE_BR = Locale.forLanguageTag("pt-BR");
    private final int numeroOs;
    private final String cliente;
    private final String descricaoServico;
    private final int duracaoMinutos;
    private final double valor;

    public Servico(int numeroOs, String cliente, String descricaoServico, int duracaoMinutos, double valor) {
        if (numeroOs <= 0) throw new IllegalArgumentException("Número da OS deve ser maior que zero.");
        if (duracaoMinutos <= 0) throw new IllegalArgumentException("Duração deve ser maior que zero.");
        if (!Double.isFinite(valor) || valor <= 0) throw new IllegalArgumentException("Valor do serviço deve ser finito e maior que zero.");
        this.numeroOs = numeroOs;
        this.cliente = validarTexto(cliente, "Cliente");
        this.descricaoServico = validarTexto(descricaoServico, "Descrição do serviço");
        this.duracaoMinutos = duracaoMinutos;
        this.valor = valor;
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) throw new IllegalArgumentException(campo + " não pode ficar em branco.");
        return valor.trim();
    }

    public int getNumeroOs() { return numeroOs; }
    public String getCliente() { return cliente; }
    public String getDescricaoServico() { return descricaoServico; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public double getValor() { return valor; }

    @Override
    public String gerarDescricao() {
        return "[SERVIÇO #" + numeroOs + "] Cliente: " + cliente
            + " | Serviço: " + descricaoServico + " | Duração: " + duracaoMinutos
            + " min | Valor: " + String.format(LOCALE_BR, "R$ %,.2f", valor);
    }
}
