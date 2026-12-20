public class DesafiodaAula {
    public static void main(String[] args) {
        int totalNotebooks = 50;
        int tamanhoLote = 10;
        int totalProcessados = 0;
        for (int i = 1; i <= totalNotebooks; i++) {
            System.out.println("Notebook-" + String.format("%03d", i));
            totalProcessados++;
            if (i % tamanhoLote == 0) System.out.println("LOTE " + (i / tamanhoLote) + " FINALIZADO");
        }
        System.out.println("Total de processados: " + totalProcessados + " EQUIPAMENTOS");
        System.out.println("PROCESSAMENTO CONCLUÍDO COM SUCESSO");
    }
}
