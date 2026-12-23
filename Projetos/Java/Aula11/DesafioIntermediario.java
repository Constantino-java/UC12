public class DesafioIntermediario {
    public static void main(String[] args) {
        String[] produtos = {"mouse", "teclado", "monitor", "headset", "webcam", "notebook"};
        int[] estoques = {15, 8, 12, 4, 20, 7};
        int estoqueMinimo = 10;
        if (produtos.length != estoques.length) throw new IllegalStateException("Produtos e estoques devem ter o mesmo tamanho.");
        int totalAprovados = 0;
        System.out.println("Produtos aprovados para a campanha nacional:");
        for (int i = 0; i < produtos.length; i++) {
            if (estoques[i] < 0) throw new IllegalArgumentException("Estoque negativo para " + produtos[i] + ".");
            if (estoques[i] >= estoqueMinimo) {
                System.out.println("- " + produtos[i] + " (" + estoques[i] + " unidades)");
                totalAprovados++;
            }
        }
        System.out.println("Total de produtos aprovados: " + totalAprovados);
    }
}
