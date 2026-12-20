public class DesafiodaAula {
    public static void main(String[] args) {
        final int totalNotebooks = 50;
        final int tamanhoLote = 10;
        int totalProcessados = 0;

        for (int numero = 1; numero <= totalNotebooks; numero++) {
            System.out.printf("NOTEBOOK-%03d%n", numero);
            totalProcessados++;
            if (numero % tamanhoLote == 0) {
                System.out.println("LOTE " + (numero / tamanhoLote) + " FINALIZADO");
            }
        }

        System.out.println("TOTAL PROCESSADO: " + totalProcessados + " EQUIPAMENTOS");
        System.out.println("PROCESSAMENTO CONCLUÍDO COM SUCESSO");
    }
}