public class PainelClassificacaoEstoque {
    public static void main(String[] args) {
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam", "Notebook"};
        int[] estoques = {15, 0, 12, 4, 20, 7};
        if (produtos.length != estoques.length) throw new IllegalStateException("Produtos e estoques devem ter o mesmo tamanho.");

        int semEstoque = 0, reposicaoUrgente = 0, estoqueCritico = 0, estoqueNormal = 0;
        for (int i = 0; i < produtos.length; i++) {
            int qtd = estoques[i];
            if (qtd < 0) throw new IllegalArgumentException("Estoque negativo para " + produtos[i] + ".");
            String status;
            if (qtd == 0) { status = "SEM ESTOQUE"; semEstoque++; }
            else if (qtd <= 4) { status = "REPOSIÇÃO URGENTE"; reposicaoUrgente++; }
            else if (qtd <= 9) { status = "ESTOQUE CRÍTICO"; estoqueCritico++; }
            else { status = "ESTOQUE NORMAL"; estoqueNormal++; }
            System.out.println("PRODUTO: " + produtos[i].toUpperCase());
            System.out.println("ESTOQUE: " + qtd);
            System.out.println("STATUS: " + status + "\n");
        }
        System.out.println("TOTAL ANALISADOS: " + produtos.length);
        System.out.println("TOTAL SEM ESTOQUE: " + semEstoque);
        System.out.println("TOTAL REPOSIÇÃO URGENTE: " + reposicaoUrgente);
        System.out.println("TOTAL ESTOQUE CRÍTICO: " + estoqueCritico);
        System.out.println("TOTAL ESTOQUE NORMAL: " + estoqueNormal);
    }
}
