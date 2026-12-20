public class Atividadepratica01 {
    public static void main(String[] args) {
        String[] produtos = {"Mouse", "Teclado", "Headset RGB", "Webcam HD", "Monitor gamer"};
        System.out.println("=== CATÁLOGO INICIAL ===");
        for (int i = 0; i < produtos.length; i++) System.out.println((i + 1) + " - " + produtos[i]);
        System.out.println("==================");
        System.out.println("Total cadastrado: " + produtos.length + " produtos");
    }
}
