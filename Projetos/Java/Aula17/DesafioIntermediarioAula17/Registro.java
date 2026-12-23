public abstract class Registro {
    private final int codigo;

    protected Registro(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("Código do registro deve ser positivo.");
        this.codigo = codigo;
    }

    public int getCodigo() { return codigo; }
    public abstract String resumir();
}