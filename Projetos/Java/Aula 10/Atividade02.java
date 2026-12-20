public class Atividade02 {
    public static void main(String[] args) {
        int totalMonitores = 25;
        int tamanhoLote = 5;
        for (int i = 1; i <= totalMonitores; i++) {
            System.out.println("Monitor " + i);
            if (i % tamanhoLote == 0) System.out.println("LOTE CONCLUÍDO");
        }
    }
}
