import java.util.Scanner;

public class DesafioDaAula {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double comprasAcumuladas;
            while (true) {
                System.out.print("Valor acumulado de compras (R$): ");
                try {
                    comprasAcumuladas = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    if (Double.isFinite(comprasAcumuladas) && comprasAcumuladas >= 0) break;
                } catch (NumberFormatException ignored) { }
                System.out.println("Informe um valor numérico válido e não negativo.");
            }

            if (comprasAcumuladas > 5000) {
                System.out.println("Categoria: Ouro");
            } else if (comprasAcumuladas > 2000) {
                System.out.println("Categoria: Prata");
            } else {
                System.out.println("Categoria: Bronze");
            }
        }
    }
}