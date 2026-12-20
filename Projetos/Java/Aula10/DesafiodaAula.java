public class DesafiodaAula {
    public static void main(String[] args) {
        int totalProcessado = 0;
        for (int notebook = 1; notebook <= 50; notebook++) {
            System.out.printf("NOTEBOOK-%03d%n", notebook);
            totalProcessado++;
            if (notebook % 10 == 0) {
                System.out.println("LOTE " + (notebook / 10) + " FINALIZADO");
            }
        }
        System.out.println("TOTAL PROCESSADO: " + totalProcessado + " EQUIPAMENTOS");
        System.out.println("PROCESSAMENTO CONCLUÍDO COM SUCESSO");
    }
}