public class Atividade02 {
    public static void main(String[] args) {
        for (int monitor = 1; monitor <= 25; monitor++) {
            System.out.printf("MONITOR-%03d%n", monitor);
            if (monitor % 5 == 0) {
                System.out.println("LOTE CONCLUÍDO");
            }
        }
    }
}