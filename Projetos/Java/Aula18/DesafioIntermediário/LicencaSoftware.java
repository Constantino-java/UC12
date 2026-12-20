public class LicencaSoftware extends ItemCatalogo {
    private final int mesesValidade;
    private final int dispositivosPermitidos;

    public LicencaSoftware(String descricao, double preco, int mesesValidade, int dispositivosPermitidos) {
        super(descricao, preco);
        this.mesesValidade = validarInteiroPositivo(mesesValidade, "Validade em meses");
        this.dispositivosPermitidos = validarInteiroPositivo(dispositivosPermitidos, "Quantidade de dispositivos");
    }

    public int getMesesValidade() { return mesesValidade; }
    public int getDispositivosPermitidos() { return dispositivosPermitidos; }

    @Override
    public String apresentar() {
        return super.apresentar() + " | Tipo: Licença de software | Entrega: digital | Validade: "
            + mesesValidade + " mês(es) | Dispositivos: " + dispositivosPermitidos;
    }
}
