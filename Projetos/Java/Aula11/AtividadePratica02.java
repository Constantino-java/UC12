public class AtividadePratica02 {
    public static void main(String[] args) {
        String[] produtos = {"Mouse Gamer", "Teclado Mecânico", "Headset RGB", "Webcam Full HD", "Monitor Gamer"};
        int[] estoques = {15, 0, 8, 0, 20};

        if (produtos.length != estoques.length) {
            throw new IllegalStateException("Produtos e estoques devem ter o mesmo tamanho.");
        }

        System.out.println("Produtos disponíveis para a campanha:");
        for (int i = 0; i < produtos.length; i++) {
            if (estoques[i] > 0) {
                System.out.println(produtos[i] + " - " + estoques[i] + " unidade(s)");
            }
        }
    }
}