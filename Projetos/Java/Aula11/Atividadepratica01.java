public class Atividadepratica01 {
    public static void main(String[] args) {
        String[] produtos = {"Mouse Gamer", "Teclado Mecânico", "Headset RGB", "Webcam Full HD", "Monitor Gamer"};
        System.out.println("=== CATÁLOGO INICIAL TECHSTORE ===");
        for (int i = 0; i < produtos.length; i++) {
            System.out.println((i + 1) + " - " + produtos[i]);
        }
        System.out.println("Total cadastrado: " + produtos.length + " produtos");
    }
}