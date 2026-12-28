import java.util.NoSuchElementException;
import java.util.Scanner;

public class DesafioDaAula {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double comprasAcumuladas;
            while (true) {
                System.out.print("Valor acumulado de compras (R$): ");
                try {
                    comprasAcumuladas = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                    if (Double.isFinite(comprasAcumuladas) && comprasAcumuladas >= 0) {
                        break;
                    }
                } catch (NumberFormatException ignored) {
                    // Solicita novamente quando a entrada não for numérica.
                }
                System.out.println("Informe um valor numérico válido e não negativo.");
            }

            String categoria;
            if (comprasAcumuladas > 5000.00) {
                categoria = "Ouro";
            } else if (comprasAcumuladas > 2000.00) {
                categoria = "Prata";
            } else {
                categoria = "Bronze";
            }

            System.out.printf("Compras acumuladas: R$ %.2f%n", comprasAcumuladas);
            System.out.println("Categoria do cliente: " + categoria);
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Programa finalizado.");
        }
    }
}
