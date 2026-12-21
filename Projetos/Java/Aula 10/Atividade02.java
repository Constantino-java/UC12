public class Atividade02 {
    public static void main(String[] args) {
        int totalMonitores = 25;
        int tamanhoLote = 5;
        for (int numero = 1; numero <= totalMonitores; numero++) {
            System.out.printf("MONITOR-%03d%n", numero);
            if (numero % tamanhoLote == 0) {
                System.out.println("LOTE CONCLUÍDO");
            }
        }
    }
}