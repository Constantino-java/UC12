public class Atividadepratica02 {
    public static void main(String[] args) {
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam"};
        int[] estoques = {15, 0, 8, 0, 20};
        analisarProdutos(produtos, estoques);
    }

    public static void analisarProdutos(String[] produtos, int[] estoques) {
        if (produtos == null || estoques == null || produtos.length != estoques.length) {
            throw new IllegalArgumentException("As listas de produtos e estoques devem existir e ter o mesmo tamanho.");
        }
        System.out.println("Produtos disponíveis para a campanha promocional:");
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i] == null || produtos[i].trim().isEmpty()) throw new IllegalArgumentException("Nome de produto inválido no índice " + i + ".");
            if (estoques[i] < 0) throw new IllegalArgumentException("Estoque negativo para " + produtos[i] + ".");
            if (estoques[i] > 0) System.out.println("- " + produtos[i] + ": " + estoques[i] + " unidades");
        }
    }
}
