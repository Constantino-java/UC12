public class PainelClassificacaoEstoque {
    private static final int LIMITE_REPOSICAO_URGENTE = 4;
    private static final int LIMITE_ESTOQUE_CRITICO = 9;
    private static final int LIMITE_ESTOQUE_NORMAL = 20;

    public static void main(String[] args) {
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam", "Notebook"};
        int[] estoques = {15, 0, 12, 4, 20, 7};
        validarDados(produtos, estoques);

        int[] totaisPorStatus = new int[4];
        for (int i = 0; i < produtos.length; i++) {
            String status = classificarEstoque(estoques[i]);
            registrarContagem(totaisPorStatus, status);
            exibirProduto(produtos[i], estoques[i], status);
        }
        exibirResumo(produtos.length, totaisPorStatus);
    }

    static void validarDados(String[] produtos, int[] estoques) {
        if (produtos == null || estoques == null || produtos.length != estoques.length) {
            throw new IllegalArgumentException("Produtos e estoques devem existir e ter o mesmo tamanho.");
        }
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i] == null || produtos[i].trim().isEmpty()) {
                throw new IllegalArgumentException("Nome inválido na posição " + i + ".");
            }
            if (estoques[i] < 0 || estoques[i] > LIMITE_ESTOQUE_NORMAL) {
                throw new IllegalArgumentException("Estoque deve estar entre 0 e " + LIMITE_ESTOQUE_NORMAL + " para " + produtos[i] + ".");
            }
        }
    }

    static String classificarEstoque(int quantidade) {
        if (quantidade < 0 || quantidade > LIMITE_ESTOQUE_NORMAL) {
            throw new IllegalArgumentException("Estoque deve estar entre 0 e " + LIMITE_ESTOQUE_NORMAL + ".");
        }
        if (quantidade == 0) return "SEM ESTOQUE";
        if (quantidade <= LIMITE_REPOSICAO_URGENTE) return "REPOSIÇÃO URGENTE";
        if (quantidade <= LIMITE_ESTOQUE_CRITICO) return "ESTOQUE CRÍTICO";
        return "ESTOQUE NORMAL";
    }

    private static void registrarContagem(int[] totais, String status) {
        switch (status) {
            case "SEM ESTOQUE": totais[0]++; break;
            case "REPOSIÇÃO URGENTE": totais[1]++; break;
            case "ESTOQUE CRÍTICO": totais[2]++; break;
            case "ESTOQUE NORMAL": totais[3]++; break;
            default: throw new IllegalArgumentException("Status de estoque desconhecido: " + status);
        }
    }

    private static void exibirProduto(String nome, int quantidade, String status) {
        System.out.println("PRODUTO: " + nome.toUpperCase());
        System.out.println("ESTOQUE: " + quantidade);
        System.out.println("STATUS: " + status + "\n");
    }

    private static void exibirResumo(int total, int[] totais) {
        System.out.println("TOTAL ANALISADOS: " + total);
        System.out.println("TOTAL SEM ESTOQUE: " + totais[0]);
        System.out.println("TOTAL REPOSIÇÃO URGENTE: " + totais[1]);
        System.out.println("TOTAL ESTOQUE CRÍTICO: " + totais[2]);
        System.out.println("TOTAL ESTOQUE NORMAL: " + totais[3]);
    }
}
