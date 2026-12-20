public class ExemplosRepeticao {
    public static void main(String[] args) {
        System.out.println("WHILE:");
        int contadorWhile = 1;
        while (contadorWhile <= 5) {
            System.out.println(contadorWhile);
            contadorWhile++;
        }

        System.out.println("DO-WHILE:");
        int contadorDoWhile = 1;
        do {
            System.out.println(contadorDoWhile);
            contadorDoWhile++;
        } while (contadorDoWhile <= 5);
    }
}