public class LicencaSoftware extends ItemCatalogo {
    private final int mesesValidade;
    private final int dispositivosPermitidos;

    public LicencaSoftware(String descricao, double preco, int mesesValidade, int dispositivosPermitidos) {
        super(descricao, preco);
        this.mesesValidade = validarInteiroPositivo(mesesValidade, "Validade");
        this.dispositivosPermitidos = validarInteiroPositivo(dispositivosPermitidos, "Dispositivos permitidos");
    }

    public int getMesesValidade() { return mesesValidade; }
    public int getDispositivosPermitidos() { return dispositivosPermitidos; }

    @Override
    public String apresentar() {
        return super.apresentar() + " | Tipo: Licença de software | Validade: "
            + mesesValidade + " mês(es) | Dispositivos: " + dispositivosPermitidos;
    }
}