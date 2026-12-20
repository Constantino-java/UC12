public class AtividadePratica02 {
    public static void main(String[] args) {
        int[] estoque = {15, 0, 8, 0, 20};
        System.out.println("Produtos disponíveis para a campanha:");
        for (int i = 0; i < estoque.length; i++) {
            if (estoque[i] > 0) System.out.println("Produto " + (i + 1) + " (índice " + i + ") - Quantidade: " + estoque[i] + " unidades");
        }
    }
}
