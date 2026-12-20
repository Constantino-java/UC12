public class LicencaSoftware extends ItemCatalogo {
    private final int mesesValidade;
    private final int dispositivosPermitidos;

    public LicencaSoftware(String descricao, double preco, int mesesValidade, int dispositivosPermitidos) {
        super(descricao, preco);
        if (mesesValidade <= 0) throw new IllegalArgumentException("Validade deve ser maior que zero.");
        if (dispositivosPermitidos <= 0) throw new IllegalArgumentException("Dispositivos permitidos deve ser maior que zero.");
        this.mesesValidade = mesesValidade;
        this.dispositivosPermitidos = dispositivosPermitidos;
    }

    public int getMesesValidade() { return mesesValidade; }
    public int getDispositivosPermitidos() { return dispositivosPermitidos; }

    @Override
    public String apresentar() {
        return super.apresentar() + " | Tipo: Licença de software | Validade: "
            + mesesValidade + " mês(es) | Dispositivos: " + dispositivosPermitidos;
    }
}