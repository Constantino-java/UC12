public class MapaOcupacaoCentroDistribuicao {
    public static void main(String[] args) {
        char[][] deposito = {{'O', 'L', 'O', 'L'}, {'L', 'L', 'O', 'O'}, {'O', 'O', 'L', 'L'}, {'L', 'O', 'L', 'O'}};
        exibirMapaDeposito(deposito);
    }

    public static void exibirMapaDeposito(char[][] deposito) {
        validarMapa(deposito);
        System.out.println("=== MAPA DE OCUPAÇÃO DO CENTRO DE DISTRIBUIÇÃO ===");
        System.out.println("Legenda: [L] Livre | [O] Ocupada\n");
        for (int corredor = 0; corredor < deposito.length; corredor++) {
            System.out.print("Corredor " + (corredor + 1) + ": ");
            for (char posicao : deposito[corredor]) System.out.print("[" + posicao + "] ");
            System.out.println();
        }
    }

    private static void validarMapa(char[][] deposito) {
        if (deposito == null) throw new IllegalArgumentException("Mapa não pode ser nulo.");
        for (char[] corredor : deposito) {
            if (corredor == null) throw new IllegalArgumentException("Corredor não pode ser nulo.");
            for (char posicao : corredor) if (posicao != 'L' && posicao != 'O') throw new IllegalArgumentException("Use apenas L ou O no mapa.");
        }
    }
}
