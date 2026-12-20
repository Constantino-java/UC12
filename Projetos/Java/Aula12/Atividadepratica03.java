public class Atividadepratica03 {
    public static void main(String[] args) {
        char[][] deposito = {{'O', 'L', 'O'}, {'L', 'L', 'O'}, {'O', 'O', 'L'}};
        exibirDeposito(deposito);
    }

    public static void exibirDeposito(char[][] deposito) {
        validarMapa(deposito);
        System.out.println("=== MAPA DE OCUPAÇÃO DO DEPÓSITO ===");
        System.out.println("Legenda: [L] Livre | [O] Ocupado\n");
        for (int corredor = 0; corredor < deposito.length; corredor++) {
            System.out.print("Corredor " + (corredor + 1) + ": ");
            for (int posicao = 0; posicao < deposito[corredor].length; posicao++) System.out.print("[" + deposito[corredor][posicao] + "] ");
            System.out.println();
        }
    }

    static void validarMapa(char[][] deposito) {
        if (deposito == null) throw new IllegalArgumentException("Mapa não pode ser nulo.");
        for (char[] corredor : deposito) {
            if (corredor == null) throw new IllegalArgumentException("Corredor não pode ser nulo.");
            for (char posicao : corredor) if (posicao != 'L' && posicao != 'O') throw new IllegalArgumentException("Use apenas L ou O no mapa.");
        }
    }
}
