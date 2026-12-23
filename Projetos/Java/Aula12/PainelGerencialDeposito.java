import java.util.Locale;

public class PainelGerencialDeposito {
    public static void main(String[] args) {
        char[][] deposito = {
            {'O', 'L', 'O', 'O'},
            {'L', 'O', 'O', 'L'},
            {'O', 'O', 'L', 'O'},
            {'L', 'O', 'L', 'O'}
        };
        exibirDeposito(deposito);
        exibirResumo(deposito);
    }

    public static void exibirDeposito(char[][] deposito) {
        validarMapa(deposito);
        System.out.println("=== MAPA DE OCUPAÇÃO DO DEPÓSITO ===");
        System.out.println("Legenda: [L] Livre | [O] Ocupado\n");
        for (int corredor = 0; corredor < deposito.length; corredor++) {
            System.out.print("Corredor " + (corredor + 1) + ": ");
            for (char posicao : deposito[corredor]) System.out.print("[" + posicao + "] ");
            System.out.println();
        }
        System.out.println();
    }

    public static int contarLivres(char[][] deposito) { return contar(deposito, 'L'); }
    public static int contarOcupadas(char[][] deposito) { return contar(deposito, 'O'); }

    private static int contar(char[][] deposito, char alvo) {
        validarMapa(deposito);
        int total = 0;
        for (char[] corredor : deposito) for (char posicao : corredor) if (posicao == alvo) total++;
        return total;
    }

    public static void exibirResumo(char[][] deposito) {
        int livres = contarLivres(deposito);
        int ocupadas = contarOcupadas(deposito);
        int total = livres + ocupadas;
        double percentual = total == 0 ? 0.0 : ocupadas * 100.0 / total;
        System.out.println("=== PAINEL GERENCIAL DE OCUPAÇÃO ===");
        System.out.println("POSIÇÕES LIVRES: " + livres);
        System.out.println("POSIÇÕES OCUPADAS: " + ocupadas);
        System.out.printf(Locale.US, "OCUPAÇÃO: %.1f%%%n", percentual);
    }

    private static void validarMapa(char[][] deposito) {
        if (deposito == null) throw new IllegalArgumentException("Mapa não pode ser nulo.");
        for (char[] corredor : deposito) {
            if (corredor == null) throw new IllegalArgumentException("Corredor não pode ser nulo.");
            for (char posicao : corredor) if (posicao != 'L' && posicao != 'O') throw new IllegalArgumentException("Use apenas L ou O no mapa.");
        }
    }
}